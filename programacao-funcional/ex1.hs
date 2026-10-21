multiplica :: [Int] -> Int
multiplica [] = 1
multiplica (c:r) = c * multiplica r


dobro :: [Int] -> [Int]
dobro [] = []
dobro (c:r) = 2 * c : dobro r

somentepares :: [Int] -> [Int]
somentepares [] = []
somentepares (c:r) 
    | even c = c : somentepares r
    | otherwise = somentepares r


maioresque5 :: [Int] -> [Int]
maioresque5 [] = []
maioresque5 (c:r)
    | c> 5 = c : maioresque5 r
    | otherwise = maioresque5 r

somentepares :: [Int] -> [Int]
somentepares lista = [x | x<-lista, even x]

somenteimpares :: [Int] -> [Int]
somenteimpares n = [3 * x | x<-n, odd x]

todosPositivos :: [Int] -> Bool
todosPositivos [] = True
todosPositivos (c:r) 
    |c>0 = todosPositivos r
    |otherwise = False

somaTuplas :: [(Int, Int)] -> [Int]
somaTuplas c = [x+y |(x,y) <-c]

processapares::[Int]->[Int]
processapares lista = [x*3|x<-lista, even x]

classificatemperatura:: Double -> String
classificatemperatura c
    |c=<15.0 = "Frio"
    |c<=25.0 = "Agradavel"
    |otherwise = "Quente"


contagemRegressiva :: Int -> [Int]
contagemRegressiva n =
    if n<0 then contagemRegressiva 0
    else n : contagemRegressiva (n-1)

fatorial :: Int -> Int
fatorial 0 = 1
fatorial n
    |n>=0 = n * fatorial (n-1)
    |otherwise = -1

produtoescalar :: [Int] -> [Int] -> Int
produtoescalar n1 n2 = sum[x*y|(x,y)<- zip n1 n2]

ajusta :: Double -> Int -> Double
ajusta salario faltas
    |faltas == 0 = salario *1.10
    |faltas <= 3 = salario
    |otherwise = salario * 0.85

calculasalario :: [(String, Double, Int)]-> [(String, Double)]
calculasalario lista = [(nome, ajusta salario faltas)| (nome, salario, faltas)<- lista]