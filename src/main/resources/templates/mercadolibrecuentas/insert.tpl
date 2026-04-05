 layout 'layout.tpl',
        pageTitle: 'Insertar MercadoLibreCuenta',
        contentBody: {
        h1('Agregar MercadoLibreCuenta')
        form(action: '/mercadolibrecuentas/add', method: 'POST') {
            p {
                label(for: 'link', 'Link : ')
                input(type: 'text', name: 'link', id: 'link')
            }
            p {
                label(for: 'token', 'Token : ')
                input(type: 'text', name: 'token', id: 'token')
            }
            button(type: 'submit', 'Guardar')
            a(href: '/mercadolibrecuentas', 'Cancelar')
    }
}