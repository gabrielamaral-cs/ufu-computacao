
import Data.Array
import System.CPUTime
import Text.Printf (printf)

petr4Vetor :: Array Int Double
petr4Vetor = array (1,5) [(1,38.20), (2,38.80), (3,37.90), (4,39.10), (5,39.60)]

retornosDiarioVetor :: Array Int Double -> Array Int Double
retornosDiarioVetor valor =
    array (1,n-1) [(i-1, (valor ! i - valor ! (i-1)) / valor ! (i-1)) | i <- [2..n]]
    where n = snd (bounds valor)

mediaRetornoVetor :: Array Int Double -> Double
mediaRetornoVetor r = sum (elems r) / fromIntegral (length (elems r))

pesosVetor :: Array Int Double
pesosVetor = array (1,3) [(1,0.40), (2,0.35), (3,0.25)]

retornosMediosVetor :: Array Int Double
retornosMediosVetor = array (1,3) [(1,0.0092), (2,0.0068), (3,0.0086)]

produtoEscalarVetor :: Array Int Double -> Array Int Double -> Double
produtoEscalarVetor peso r =
    sum [(peso ! i) * (r ! i) | i <- range (bounds peso)]

petr4Lista :: [Double]
petr4Lista = [38.20, 38.80, 37.90, 39.10, 39.60]

retornosDiarioLista :: [Double] -> [Double]
retornosDiarioLista valorL =
    zipWith (\atual ant -> (atual - ant) / ant) (drop 1 valorL) valorL

mediaRetornoLista :: [Double] -> Double
mediaRetornoLista r = sum r / fromIntegral (length r)

pesosLista :: [Double]
pesosLista = [0.40, 0.35, 0.25]

retornosMediosLista :: [Double]
retornosMediosLista = [0.0092, 0.0068, 0.0086]

produtoEscalarLista :: [Double] -> [Double] -> Double
produtoEscalarLista peso r = sum (zipWith (*) peso r)

type Semente = Int

lcg :: Semente -> (Double, Semente)
lcg s =
    let s' = (1664525 * s + 1013904223) `mod` (2^32)
        v = fromIntegral s' / fromIntegral (2^32 :: Int)
    in (v, s')

randomList :: Semente -> Double -> Double -> Int -> [Double]
randomList _ _ _ 0 = []
randomList s lo hi n =
    let (v, s') = lcg s
        x = lo + v * (hi - lo)
    in x : randomList s' lo hi (n - 1)

compararDesempenho :: IO ()
compararDesempenho = do
    let n = 1000000
        precos = randomList 42 35.0 42.0 n
        precosVetor = listArray (1,n) precos

    sum precos `seq` return ()
    sum (elems precosVetor) `seq` return ()

    inicioLista <- getCPUTime
    let resultadoLista = mediaRetornoLista (retornosDiarioLista precos)
    fimLista <- resultadoLista `seq` getCPUTime

    inicioVetor <- getCPUTime
    let resultadoVetor = mediaRetornoVetor (retornosDiarioVetor precosVetor)
    fimVetor <- resultadoVetor `seq` getCPUTime

    let tempoLista = fromIntegral (fimLista - inicioLista) / 1e12 :: Double
        tempoVetor = fromIntegral (fimVetor - inicioVetor) / 1e12 :: Double

    printf "\nCenario 1 - Serie Temporal\n"
    printf "Media lista: %.6f\n" resultadoLista
    printf "Tempo lista: %.6f segundos\n" tempoLista
    printf "Media vetor: %.6f\n" resultadoVetor
    printf "Tempo vetor: %.6f segundos\n" tempoVetor

    let pesos = randomList 123 0.0 1.0 n
        retornos = randomList 456 0.0 0.02 n
        somaPesos = sum pesos
        pesosNormalizados = map (/ somaPesos) pesos
        pesosVetor = listArray (1,n) pesosNormalizados
        retornosVetor = listArray (1,n) retornos

    sum pesosNormalizados `seq` return ()
    sum retornos `seq` return ()
    sum (elems pesosVetor) `seq` return ()
    sum (elems retornosVetor) `seq` return ()

    inicioProdutoLista <- getCPUTime
    let resultadoProdutoLista = produtoEscalarLista pesosNormalizados retornos
    fimProdutoLista <- resultadoProdutoLista `seq` getCPUTime

    inicioProdutoVetor <- getCPUTime
    let resultadoProdutoVetor = produtoEscalarVetor pesosVetor retornosVetor
    fimProdutoVetor <- resultadoProdutoVetor `seq` getCPUTime

    let tempoProdutoLista = fromIntegral (fimProdutoLista - inicioProdutoLista) / 1e12 :: Double
        tempoProdutoVetor = fromIntegral (fimProdutoVetor - inicioProdutoVetor) / 1e12 :: Double

    printf "\nCenario 2 - Carteira Massiva\n"
    printf "Produto lista: %.6f\n" resultadoProdutoLista
    printf "Tempo lista: %.6f segundos\n" tempoProdutoLista
    printf "Produto vetor: %.6f\n" resultadoProdutoVetor
    printf "Tempo vetor: %.6f segundos\n" tempoProdutoVetor

    -- Arrays permitem acesso indexado O(1), enquanto listas
    -- possuem acesso sequencial. A avaliacao preguicosa e
    -- o modo como os dados sao percorridos influenciam
    -- o desempenho de cada estrutura.

main :: IO ()
main = compararDesempenho
