class Carro:
    def __init__(self, modelo, placa, precoDiaria):
        self.modelo = modelo
        self.placa = placa
        self.precoDiaria = precoDiaria

    def __str__(self):
        return f"Carro: {self.modelo}, Placa: {self.placa}, Preço Diário: {self.precoDiaria}"