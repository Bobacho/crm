 layout 'layout.tpl',
  pageTitle: 'Edit MercadoLibreId ',
  contentBody: {
  h1('Editar MercadoLibreId')
        form(action: "/mercadolibreids/edit/${item.id}", method: 'POST') {
            p {
                label(for: 'idProducto', 'IdProducto : ')
                input(type: 'text', name: 'idProducto', value: item.idProducto, id: 'idProducto')
            }
            button(type: 'submit', 'Actualizar')
            a(href: '/mercadolibreids', 'Cancelar')
    }
}