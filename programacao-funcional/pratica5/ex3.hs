comprimento :: [a]->Int
comprimento lista = comprimentoAux 0
    where
        comprimento [] acum = acum
        comprimento (x:xs) acum = comprimentoAux xs (acum + 1)