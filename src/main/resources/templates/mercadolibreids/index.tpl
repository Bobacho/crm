layout 'layout.tpl',
    pageTitle: 'Lista de MercadoLibreIds',
    contentBody: {
        h1('Listado de MercadoLibreIds')
        a(href: '/mercadolibreids/add', class: 'btn', 'Nuevo MercadoLibreId')
        table {
            thead {
                tr {
                    th('Id')
                    th('IdProducto')
                    th('Acciones')
                }
            }
            tbody {
                items.each { item ->
                    tr {
                        td(item.id)
                        td(item.idProducto)
                        td {
                            a(href: "/mercadolibreids/${item.id}", 'Ver')
                            span(' | ')
                            a(href: "/mercadolibreids/edit/${item.id}", 'Editar')
                            span(' | ')
                            form(action: "/mercadolibreids/delete/${item.id}", method: 'POST', style: 'display:inline') {
                                button(type: 'submit', onclick: "return confirm('¿Seguro?')", 'Eliminar')
                            }
                        }
                    }
                }
            }
        }
    
}