layout 'layout.tpl',
    pageTitle: 'Lista de Graficas',
    contentBody: {
        h1('Listado de Graficas')
        a(href: '/graficas/add', class: 'btn', 'Nuevo Grafica')
        table {
            thead {
                tr {
                    th('Id')
                    th('Nombre')
                    th('Permisos')
                    th('FechaCreacion')
                    th('HtmlUrl')
                    th('Acciones')
                }
            }
            tbody {
                items.each { item ->
                    tr {
                        td(item.id)
                        td(item.nombre)
                        td(item.permisos)
                        td(item.fechaCreacion)
                        td(item.htmlUrl)
                        td {
                            a(href: "/graficas/${item.id}", 'Ver')
                            span(' | ')
                            a(href: "/graficas/edit/${item.id}", 'Editar')
                            span(' | ')
                            form(action: "/graficas/delete/${item.id}", method: 'POST', style: 'display:inline') {
                                button(type: 'submit', onclick: "return confirm('¿Seguro?')", 'Eliminar')
                            }
                        }
                    }
                }
            }
        }
    
}