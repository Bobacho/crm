 layout 'layout.tpl',
  pageTitle: 'Edit MercadoLibreCuenta ',
  contentBody: {
  h1('Editar MercadoLibreCuenta')
        form(action: "/mercadolibrecuentas/edit/${item.id}", method: 'POST') {
            p {
                label(for: 'link', 'Link : ')
                input(type: 'text', name: 'link', value: item.link, id: 'link')
            }
            p {
                label(for: 'token', 'Token : ')
                input(type: 'text', name: 'token', value: item.token, id: 'token')
            }
            button(type: 'submit', 'Actualizar')
            a(href: '/mercadolibrecuentas', 'Cancelar')
    }
}