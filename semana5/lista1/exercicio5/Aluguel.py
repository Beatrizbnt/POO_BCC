class Aluguel:
    def __init__(self, carro, dataInicio, dataFim):
        self.carro = carro
        self.dataInicio = dataInicio
        self.dataFim = dataFim

    def __str__(self):
        return f"Aluguel: {self.carro}, Data de Início: {self.dataInicio}, Data de Fim: {self.dataFim}"