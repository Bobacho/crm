 layout 'layout.tpl',
        pageTitle: 'Insertar Grafica',
        contentBody: {
        h1('Agregar Grafica')
        form(action: '/graficas/add', method: 'POST') {
            p {
                label(for: 'nombre', 'Nombre : ')
                input(type: 'text', name: 'nombre', id: 'nombre')
            }
            p {
                label(for: 'permisos', 'Permisos : ')
                input(type: 'text', name: 'permisos', id: 'permisos')
            }
            p {
                label(for: 'fechaCreacion', 'FechaCreacion : ')
                input(type: 'text', name: 'fechaCreacion', id: 'fechaCreacion')
            }
            p {
                label(for: 'htmlUrl', 'HtmlUrl : ')
                input(type: 'text', name: 'htmlUrl', id: 'htmlUrl')
            }
            button(type: 'submit', 'Guardar')
            a(href: '/graficas', 'Cancelar')
    }
}