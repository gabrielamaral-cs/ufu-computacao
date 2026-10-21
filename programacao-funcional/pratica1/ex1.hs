valorcomdesconto :: Float -> Float -> Float
valorcomdesconto valor desconto = valor - (valor * desconto / 100)

areadoretangulo :: Float -> Float -> Float
areadoretangulo altura base = base * altura

novoSalario :: Float -> Float -> Float
novoSalario base aumento = base + (base * aumento/100)