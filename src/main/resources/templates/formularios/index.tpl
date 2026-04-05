layout 'layout.tpl',
    pageTitle: 'Lista de Formularios',
    contentBody: {
        h1('Listado de Formularios')
        a(href: '/formularios/add', class: 'btn', 'Nuevo Formulario')
        table {
            thead {
                tr {
                    th('Id')
                    th('Nombre')
                    th('Permisos')
                    th('HtmlUrl')
                    th('FechaCreacion')
                    th('Acciones')
                }
            }
            tbody {
                items.each { item ->
                    tr {
                        td(item.id)
                        td(item.nombre)
                        td(item.permisos)
                        td(item.htmlUrl)
                        td(item.fechaCreacion)
                        td {
                            a(href: "/formularios/${item.id}", 'Ver')
                            span(' | ')
                            a(href: "/formularios/edit/${item.id}", 'Editar')
                            span(' | ')
                            form(action: "/formularios/delete/${item.id}", method: 'POST', style: 'display:inline') {
                                button(type: 'submit', onclick: "return confirm('¿Seguro?')", 'Eliminar')
                            }
                        }
                    }
                }
            }
        }
    
}