layout 'layout.tpl',
    pageTitle: 'Lista de Columnas',
    contentBody: {
        h1('Listado de Columnas')
        if(metadatosId != null){
          a(href: "/columnas/add?metadatosId=${metadatosId}", class: 'btn', 'Nueva Columna')
        }
        else{
          a(href: '/columnas/add', class: 'btn', 'Nueva columna')
        }
        table {
            thead {
                tr {
                    th('Id')
                    th('Nombre')
                    th('Tipo')
                    th('Permisos')
                    th('FechaCreacion')
                    th('Acciones')
                }
            }
            tbody {
                items.each { item ->
                    tr {
                        td(item.id)
                        td(item.nombre)
                        td(item.tipo)
                        td(item.permisos)
                        td(item.fechaCreacion)
                        td {
                            a(href: "/columnas/${item.id}", 'Ver')
                            span(' | ')
                            a(href: "/columnas/edit/${item.id}", 'Editar')
                            span(' | ')
                            form(action: "/columnas/delete/${item.id}", method: 'POST', style: 'display:inline') {
                                button(type: 'submit', onclick: "return confirm('¿Seguro?')", 'Eliminar')
                            }
                        }
                    }
                }
            }
        }
    
}
