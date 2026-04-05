layout 'layout.tpl',
    pageTitle: 'Lista de MercadoLibreCuentas',
    contentBody: {
        h1('Listado de MercadoLibreCuentas')
        a(href: '/mercadolibrecuentas/add', class: 'btn', 'Nuevo MercadoLibreCuenta')
        table {
            thead {
                tr {
                    th('Id')
                    th('Link')
                    th('Token')
                    th('Acciones')
                }
            }
            tbody {
                items.each { item ->
                    tr {
                        td(item.id)
                        td(item.link)
                        td(item.token)
                        td {
                            a(href: "/mercadolibrecuentas/${item.id}", 'Ver')
                            span(' | ')
                            a(href: "/mercadolibrecuentas/edit/${item.id}", 'Editar')
                            span(' | ')
                            form(action: "/mercadolibrecuentas/delete/${item.id}", method: 'POST', style: 'display:inline') {
                                button(type: 'submit', onclick: "return confirm('¿Seguro?')", 'Eliminar')
                            }
                        }
                    }
                }
            }
        }
    
}