 layout 'layout.tpl',
        pageTitle: 'Insertar MercadoLibreId',
        contentBody: {
        h1('Agregar MercadoLibreId')
        form(action: '/mercadolibreids/add', method: 'POST') {
            p {
                label(for: 'idProducto', 'IdProducto : ')
                input(type: 'text', name: 'idProducto', id: 'idProducto')
            }
            button(type: 'submit', 'Guardar')
            a(href: '/mercadolibreids', 'Cancelar')
    }
}