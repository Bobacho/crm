layout 'layout.tpl',
    pageTitle:'Detalle de Excel',
    contentBody: {
        h1('Detalle de Excel')
        ul {
            li { b('Id: '); yield item.id }
            li { b('Nombre: '); yield item.nombre }
            li { b('Link: '); yield item.link }
        }
        a(href: '/excels', 'Volver')
}