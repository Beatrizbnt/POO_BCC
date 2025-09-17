from Aluguel import Aluguel
from Carro import Carro

carro1 = Carro("Fusca", "ABC-1234", 100)
carro2 = Carro("Civic", "XYZ-5678", 200)

aluguel1 = Aluguel(carro1, "12/01/2023", "15/01/2023")
aluguel2 = Aluguel(carro2, "28/07/2023", "03/08/2023")


print(aluguel1)
print(aluguel2)
print(carro1)
print(carro2)