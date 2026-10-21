soma :: Num a =>[a]->a
soma lista = somaAux lista 0
    where
        somaAux [] acum = acum
        somaAux (x:xs) acum = somaAux xs (x + acum)

