layout 'layout.tpl',
    pageTitle: 'Lista de Apis',
    contentBody: {
        h1('Listado de Apis')
        a(href: '/apis/add', class: 'btn', 'Nuevo Api')
        table {
            thead {
                tr {
                    th('Id')
                    th('Nombre')
                    th('Link')
                    th('Body')
                    th('Authentication')
                    th('Acciones')
                }
            }
            tbody {
                items.each { item ->
                    tr {
                        td(item.id)
                        td(item.nombre)
                        td(item.link)
                        td(item.body)
                        td(item.authentication)
                        td {
                            a(href: "/apis/${item.id}", 'Ver')
                            span(' | ')
                            a(href: "/apis/edit/${item.id}", 'Editar')
                            span(' | ')
                            form(action: "/apis/delete/${item.id}", method: 'POST', style: 'display:inline') {
                                button(type: 'submit', onclick: "return confirm('¿Seguro?')", 'Eliminar')
                            }
                        }
                    }
                }
            }
        }
    
}