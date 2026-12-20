package com.stockfacil.controller;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.stockfacil.dao.MovimientoDAO;
import com.stockfacil.dao.ProductoDAO;
import com.stockfacil.model.Movimiento;
import com.stockfacil.model.Producto;
import com.stockfacil.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.time.LocalDate;

@WebServlet("/pdf")
public class PdfServlet extends HttpServlet {

    private static final String NOMBRE_NEGOCIO = "StockFácil";
    private static final String RUTA_LOGO = "/imagenes/logo.png"; // ajusta a tu archivo real

    private final ProductoDAO productoDAO = new ProductoDAO();
    private final MovimientoDAO movimientoDAO = new MovimientoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // 1. Solo ADMIN; si no, 403
        HttpSession sesion = req.getSession(false);
        Usuario usuario = (sesion == null) ? null : (Usuario) sesion.getAttribute("usuario");
        if (usuario == null || !"ADMIN".equals(usuario.getRol())) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String reporte = req.getParameter("reporte");
        LocalDate hoy = LocalDate.now();

        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            Document doc = new Document(PageSize.A4.rotate(), 24, 24, 24, 24);
            PdfWriter.getInstance(doc, baos);
            doc.open();

            String tituloReporte;
            String subtitulo = "Generado el: " + hoy;
            String nombreArchivo;
            PdfPTable tabla;

            if ("movimientos".equals(reporte)) {
                LocalDate desde = ReporteServlet.leerFecha(req.getParameter("desde"), hoy.withDayOfMonth(1));
                LocalDate hasta = ReporteServlet.leerFecha(req.getParameter("hasta"), hoy);
                if (hasta.isBefore(desde)) {
                    hasta = desde;
                }

                tituloReporte = "Reporte de movimientos";
                subtitulo = "Rango: " + desde + " a " + hasta + "  |  Generado el: " + hoy;
                nombreArchivo = "movimientos_" + desde + "_a_" + hasta + ".pdf";

                tabla = crearTabla("Fecha", "Producto", "Tipo", "Cantidad", "Usuario", "Nota");
                for (Movimiento m : movimientoDAO.listarPorFecha(desde, hasta)) {
                    agregarFila(
                            tabla,
                            m.getFechaTexto(),
                            m.getNombreProducto(),
                            m.getTipo(),
                            String.valueOf(m.getCantidad()),
                            m.getNombreUsuario(),
                            m.getNota() == null ? "" : m.getNota()
                    );
                }
            } else {
                tituloReporte = "Reporte de stock bajo";
                nombreArchivo = "stock_bajo_" + hoy + ".pdf";

                tabla = crearTabla("Código", "Producto", "Categoría", "Stock", "Stock mínimo");
                for (Producto p : productoDAO.listarStockBajo()) {
                    agregarFila(
                            tabla,
                            p.getCodigo(),
                            p.getNombre(),
                            p.getNombreCategoria(),
                            String.valueOf(p.getStock()),
                            String.valueOf(p.getStockMinimo())
                    );
                }
            }

            agregarEncabezado(doc, tituloReporte, subtitulo);
            doc.add(tabla);
            doc.close();

            resp.setContentType("application/pdf");
            resp.setContentLength(baos.size());
            resp.setHeader("Content-Disposition", "attachment; filename=\"" + nombreArchivo + "\"");
            baos.writeTo(resp.getOutputStream());
        } catch (SQLException | DocumentException e) {
            throw new ServletException(e);
        }
    }

    private void agregarEncabezado(Document doc, String tituloReporte, String subtitulo) throws DocumentException {
        PdfPTable cabecera = new PdfPTable(new float[]{1f, 5f});
        cabecera.setWidthPercentage(100);
        cabecera.setSpacingAfter(14f);

        PdfPCell celdaLogo = new PdfPCell();
        celdaLogo.setBorder(PdfPCell.NO_BORDER);
        celdaLogo.setVerticalAlignment(Element.ALIGN_MIDDLE);
        try (InputStream is = getServletContext().getResourceAsStream(RUTA_LOGO)) {
            if (is != null) {
                byte[] bytes = is.readAllBytes();
                Image img = Image.getInstance(bytes);
                img.scaleToFit(70, 50);
                celdaLogo.addElement(img);
            }
        } catch (IOException ignored) {
            // Si no existe el logo en esa ruta, no rompe la descarga
        }
        cabecera.addCell(celdaLogo);

        Font fNegocio = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
        Font fTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
        Font fSub = FontFactory.getFont(FontFactory.HELVETICA, 9);

        PdfPCell celdaTexto = new PdfPCell();
        celdaTexto.setBorder(PdfPCell.NO_BORDER);
        celdaTexto.addElement(new Paragraph(NOMBRE_NEGOCIO, fNegocio));
        celdaTexto.addElement(new Paragraph(tituloReporte, fTitulo));
        celdaTexto.addElement(new Paragraph(subtitulo, fSub));
        cabecera.addCell(celdaTexto);

        doc.add(cabecera);
    }

    private PdfPTable crearTabla(String... columnas) throws DocumentException {
        PdfPTable tabla = new PdfPTable(columnas.length);
        tabla.setWidthPercentage(100);
        Font fHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10);

        for (String col : columnas) {
            PdfPCell cell = new PdfPCell(new Phrase(col, fHeader));
            cell.setPadding(6f);
            tabla.addCell(cell);
        }
        tabla.setHeaderRows(1);
        return tabla;
    }

    private void agregarFila(PdfPTable tabla, String... valores) {
        Font fBody = FontFactory.getFont(FontFactory.HELVETICA, 9);
        for (String val : valores) {
            PdfPCell cell = new PdfPCell(new Phrase(val == null ? "" : val, fBody));
            cell.setPadding(5f);
            tabla.addCell(cell);
        }
    }
}
