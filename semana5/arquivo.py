class Livro:
    def __init__(self, titulo ='teste'):
        self.issn = ''
        self.titulo = titulo
        self.anoPubli = 0
        self.autor = ''
        self.numPaginas = 0
        self.__genero =''

    def __str__(self):
        return 'ISSN: {}, Título: {}, Ano: {}, Autor: {}, Páginas: {}, Genero:'.format(self.issn, self.titulo, self.anoPubli, self.autor, self.NumPaginas)
    def setGenero(self, genero):
        self.__genero = genero
    def getGenero(self)->str:
        return self.__genero


livro = Livro(titulo = 'Livro de Java')
livro.issn = '1234-5678'
livro.titulo = 'Aprendendo POO'
livro.anoPubli = 2020
livro.autor = 'João Silva'
livro.NumPaginas = 300

print(livro)