<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="WEB-INF/jsp/comun/encabezado.jsp" %>

<style>
    .grid {
        display: grid;
        grid-template-columns: repeat(4, minmax(120px, 1fr));
        gap: 0;
        min-height: 360px;
        border: 2px solid #1f2933;
        border-radius: 10px;
        overflow: hidden;
    }

    @media (max-width: 768px) {
        .grid {
            grid-template-columns: repeat(2, minmax(120px, 1fr));
            min-height: auto;
        }
    }

    .grid img {
        width: 95px;
        height: 95px;
        object-fit: contain;
        display: block;
        mix-blend-mode: multiply;
    }

    .item {
        display: flex;
        flex-direction: column;
        justify-content: space-between;
        align-items: center;
        text-align: center;
        padding: 1.5rem 1rem;
        background-color: #ffffff;
        color: #1f2933;
        border-right: 1px solid #1f2933;
        border-bottom: 1px solid #1f2933;
        transition: background-color 0.15s ease, color 0.15s ease;
    }

    .item:last-child {
        border-right: none;
    }

    .item:hover {
        background-color: #4f772d;
        color: #ffffff;
    }

    .item .desc {
        font-size: 0.9rem;
        color: #52606d;
        margin: 0.5rem 0 0;
    }

    .item:hover .desc {
        color: rgba(255, 255, 255, 0.92);
    }

    .item .btn-modulo {
        width: 100%;
        background-color: #1f2933;
        color: #ecbf00;
        border: none;
        font-weight: 700;
        padding: 0.7rem 0.5rem;
        border-radius: 6px;
        text-decoration: none;
    }

    .item:hover .btn-modulo {
        background-color: #ecbf00;
        color: #1f2933;
    }
</style>

<div class="mb-4">
    <h1 class="h3 mb-1">Bienvenido, <c:out value="${sessionScope.usuario.nombre}"/></h1>
    <p class="text-muted mb-0">Elija una opción del menú o uno de estos módulos.</p>
</div>

<div class="grid mb-4">
    <c:if test="${sessionScope.usuario.rol == 'ADMIN' || sessionScope.usuario.rol == 'OPERADOR' || empty sessionScope.usuario}">
        <div class="item">
            <img src="${pageContext.request.contextPath}/imagenes/categorias.jpeg" alt="Categorías">
            <div>
                <div class="fw-bold fs-5">Categorías</div>
                <p class="desc">Clasifica los artículos del almacén para facilitar su control.</p>
            </div>
            <a class="btn-modulo" href="${pageContext.request.contextPath}/categorias">Ir a categorías</a>
        </div>

        <div class="item">
            <img src="${pageContext.request.contextPath}/imagenes/proveedores.jpeg" alt="Proveedores">
            <div>
                <div class="fw-bold fs-5">Proveedores</div>
                <p class="desc">Administra quienes abastecen y surten el inventario.</p>
            </div>
            <a class="btn-modulo" href="${pageContext.request.contextPath}/proveedores">Ir a proveedores</a>
        </div>

        <div class="item">
            <img src="${pageContext.request.contextPath}/imagenes/productos.jpeg" alt="Productos">
            <div>
                <div class="fw-bold fs-5">Productos</div>
                <p class="desc">Consulta existencias, precios y registro de artículos.</p>
            </div>
            <a class="btn-modulo" href="${pageContext.request.contextPath}/productos">Ir a productos</a>
        </div>

        <div class="item">
            <img src="${pageContext.request.contextPath}/imagenes/movimientos.jpeg" alt="Movimientos">
            <div>
                <div class="fw-bold fs-5">Movimientos</div>
                <p class="desc">Registra entradas, salidas y ajustes de stock.</p>
            </div>
            <a class="btn-modulo" href="${pageContext.request.contextPath}/movimientos">Ir a movimientos</a>
        </div>
    </c:if>
</div>

<%@ include file="WEB-INF/jsp/comun/pie.jsp" %>