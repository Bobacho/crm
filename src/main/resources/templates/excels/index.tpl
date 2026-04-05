layout 'layout.tpl',
    pageTitle: 'Lista de Excels',
    contentBody: {
        h1('Listado de Excels')
        a(href: '/excels/add', class: 'btn', 'Nuevo Excel')
        table {
            thead {
                tr {
                    th('Id')
                    th('Nombre')
                    th('Link')
                    th('Acciones')
                }
            }
            tbody {
                items.each { item ->
                    tr {
                        td(item.id)
                        td(item.nombre)
                        td(item.link)
                        td {
                            a(href: "/excels/${item.id}", 'Ver')
                            span(' | ')
                            a(href: "/excels/edit/${item.id}", 'Editar')
                            span(' | ')
                            form(action: "/excels/delete/${item.id}", method: 'POST', style: 'display:inline') {
                                button(type: 'submit', onclick: "return confirm('¿Seguro?')", 'Eliminar')
                            }
                        }
                    }
                }
            }
        }
    
}