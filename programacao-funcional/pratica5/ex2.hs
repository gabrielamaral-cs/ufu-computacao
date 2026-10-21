meuReverso :: [a]->[a]
meuReverso lista = reversoAux lista []
    where
        reversoAux [] acum = acum
        reversoAux(x:xs) acum = reversoAux xs (x:acum)