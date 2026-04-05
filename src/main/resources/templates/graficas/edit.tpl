 layout 'layout.tpl',
  pageTitle: 'Edit Grafica ',
  contentBody: {
  h1('Editar Grafica')
        form(action: "/graficas/edit/${item.id}", method: 'POST') {
            p {
                label(for: 'nombre', 'Nombre : ')
                input(type: 'text', name: 'nombre', value: item.nombre, id: 'nombre')
            }
            p {
                label(for: 'permisos', 'Permisos : ')
                input(type: 'text', name: 'permisos', value: item.permisos, id: 'permisos')
            }
            p {
                label(for: 'fechaCreacion', 'FechaCreacion : ')
                input(type: 'text', name: 'fechaCreacion', value: item.fechaCreacion, id: 'fechaCreacion')
            }
            p {
                label(for: 'htmlUrl', 'HtmlUrl : ')
                input(type: 'text', name: 'htmlUrl', value: item.htmlUrl, id: 'htmlUrl')
            }
            button(type: 'submit', 'Actualizar')
            a(href: '/graficas', 'Cancelar')
    }
}