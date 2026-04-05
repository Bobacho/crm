 layout 'layout.tpl',
        pageTitle: 'Insertar Organizacion',
        contentBody: {
        h1('Agregar Organizacion')
        form(action: '/organizacions/add', method: 'POST') {
            p {
                label(for: 'nombre', 'Nombre : ')
                input(type: 'text', name: 'nombre', id: 'nombre')
            }
            button(type: 'submit', 'Guardar')
            a(href: '/organizacions', 'Cancelar')
    }
}