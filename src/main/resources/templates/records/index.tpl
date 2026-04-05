layout 'layout.tpl',
    pageTitle: 'Lista de Records',
    contentBody: {
        h1('Listado de Records')
        a(href: "/records/add?metadatosId=${metadatosId}", class: 'btn', 'Nuevo Record')
        table {
            thead {
                tr {
                    th('Id')
                    th('Valor')
                    th('FechaCreacion')
                    th('Acciones')
                }
            }
            tbody {
                items.each { item ->
                    tr {
                        td(item.id)
												td{
													item.valor.propertyNames.each { property -> 
														label{
															yield "${property} : "
														}
														item.valor.get(property).
													}
												}
                        td {
                            a(href: "/records/${item.id}", 'Ver')
                            span(' | ')
                            a(href: "/records/edit/${item.id}", 'Editar')
                            span(' | ')
                            form(action: "/records/delete/${item.id}", method: 'POST', style: 'display:inline') {
                                button(type: 'submit', onclick: "return confirm('¿Seguro?')", 'Eliminar')
                            }
                        }
                    }
                }
            }
        }
    
}
