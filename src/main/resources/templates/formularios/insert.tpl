 layout 'layout.tpl',
        pageTitle: 'Insertar Formulario',
        contentBody: {
        h1('Agregar Formulario')
        form(action: '/formularios/add', method: 'POST') {
            p {
                label(for: 'nombre', 'Nombre : ')
                input(type: 'text', name: 'nombre', id: 'nombre')
            }
            p {
                label(for: 'permisos', 'Permisos : ')
                input(type: 'text', name: 'permisos', id: 'permisos')
            }
            p {
                label(for: 'htmlUrl', 'HtmlUrl : ')
                input(type: 'text', name: 'htmlUrl', id: 'htmlUrl')
            }
            p {
                label(for: 'fechaCreacion', 'FechaCreacion : ')
                input(type: 'text', name: 'fechaCreacion', id: 'fechaCreacion')
            }
            button(type: 'submit', 'Guardar')
            a(href: '/formularios', 'Cancelar')
    }
}