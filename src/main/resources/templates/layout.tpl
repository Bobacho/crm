yieldUnescaped('<!DOCTYPE  html>')
html{
  head{
    link(rel: 'stylesheet', href: 'https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css', integrity: 'sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB'
     ,crossorigin: 'anonymous')
    link(rel: 'stylesheet', href: 'https://cdnjs.cloudflare.com/ajax/libs/font-awesome/7.0.1/css/all.min.css')
    link(rel: 'stylesheet', href: '/css/style.css')
    yieldUnescaped('<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>')
    yieldUnescaped('<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" integrity="sha384-tViUnnbYAV00FLIhhi3v/dWt3Jxw4gZQcNoSCxCIFNJVCx7/D55/wXsrNIRANwdD" crossorigin="anonymous">')
  }
  body{
    nav(class: 'w-100 navbar navbar-expand-lg navbar-dark bg-dark shadow-sm') {
      div(class: 'container-fluid') {
          // Brand/Logo
          a(class: 'navbar-brand fw-bold', href: '/', 'AdminApp')

          // Mobile Toggle Button
          button(class: 'navbar-toggler', type: 'button', 'data-bs-toggle': 'collapse', 'data-bs-target': '#navbarNav') {
              span(class: 'navbar-toggler-icon')
          }

          // Collapsible Menu
          div(class: 'collapse navbar-collapse', id: 'navbarNav') {
              div(class: 'navbar-nav ms-auto') { // ms-auto pushes links to the right
                  /*a(class: 'nav-link', href: '/usuarios') {
                      i(class: 'bi bi-people me-1') // Optional: Bootstrap Icons
                      yield 'Usuarios'
                  }*/
                  a(class: 'btn nav-link', href: '/organizacions'){
                    i(class: 'bi bi-hammer me-1'){
										}
                    yield 'Organizaciones'
                  }
                  a(class: 'btn nav-link', href: '/configuracion') {
                      i(class: 'bi bi-gear me-1'){}
                      yield 'Configuración'
                  }
              }
          }
      }
    }
    
    div(class: 'container') {
        // Aquí se inyecta el contenido de cada página específica
        contentBody() 
    }
  }
}
