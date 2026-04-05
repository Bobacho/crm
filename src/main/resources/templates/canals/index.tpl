layout 'layout.tpl',
    pageTitle: 'Lista de Canals',
    contentBody: {
        h1('Listado de Canals')
        a(href: '/canals/add', class: 'btn', 'Nuevo Canal')
        table {
            thead {
                tr {
                    th('Id')
                    th('Nombre')
                    th('Link')
                    th('Categoria')
                    th('Acciones')
                }
            }
            tbody {
                items.each { item ->
                    tr {
                        td(item.id)
                        td(item.nombre)
                        td(item.link)
                        td(item.categoria)
                        td {
                            a(href: "/canals/${item.id}", 'Ver')
                            span(' | ')
                            a(href: "/canals/edit/${item.id}", 'Editar')
                            span(' | ')
                            form(action: "/canals/delete/${item.id}", method: 'POST', style: 'display:inline') {
                                button(type: 'submit', onclick: "return confirm('¿Seguro?')", 'Eliminar')
                            }
                        }
                    }
                }
            }
        }
    
}