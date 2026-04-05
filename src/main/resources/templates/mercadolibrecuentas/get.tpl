layout 'layout.tpl',
    pageTitle:'Detalle de MercadoLibreCuenta',
    contentBody: {
        h1('Detalle de MercadoLibreCuenta')
        ul {
            li { b('Id: '); yield item.id }
            li { b('Link: '); yield item.link }
            li { b('Token: '); yield item.token }
        }
        a(href: '/mercadolibrecuentas', 'Volver')
}