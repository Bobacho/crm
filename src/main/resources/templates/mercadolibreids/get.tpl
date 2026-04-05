layout 'layout.tpl',
    pageTitle:'Detalle de MercadoLibreId',
    contentBody: {
        h1('Detalle de MercadoLibreId')
        ul {
            li { b('Id: '); yield item.id }
            li { b('IdProducto: '); yield item.idProducto }
        }
        a(href: '/mercadolibreids', 'Volver')
}