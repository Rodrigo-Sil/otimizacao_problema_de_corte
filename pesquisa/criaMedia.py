arquivos = ["m0_i15.txt" , "m0_i30.txt" , "m1_i15.txt" , "m1_i30.txt" , "m2_i15.txt" , "m2_i30.txt" , "m3_i15.txt" , "m3_i30.txt" , "m4_i15.txt" , "m4_i30.txt" , "m5_i15.txt" , "m5_i30.txt" , "m6_i15.txt" , "m6_i30.txt" , "m7_i15.txt" , "m7_i30.txt"
,"m0_i1.txt" , "m0_i35.txt" , "m1_i1.txt" , "m1_i35.txt" , "m2_i1.txt" , "m2_i35.txt" , "m3_i1.txt" , "m3_i35.txt" , "m4_i1.txt" , "m4_i35.txt" , "m5_i1.txt" , "m5_i35.txt" , "m6_i1.txt" , "m6_i35.txt" , "m7_i1.txt" , "m7_i35.txt"
,"m0_i20.txt" , "m0_i40.txt" , "m1_i20.txt" , "m1_i40.txt" , "m2_i20.txt" , "m2_i40.txt" , "m3_i20.txt" , "m3_i40.txt" , "m4_i20.txt" , "m4_i40.txt" , "m5_i20.txt" , "m5_i40.txt" , "m6_i20.txt" , "m6_i40.txt" , "m7_i20.txt" , "m7_i40.txt"
,"m0_i25.txt" , "m0_i5.txt" , "m1_i25.txt" , "m1_i5.txt" , "m2_i25.txt" , "m2_i5.txt" , "m3_i25.txt" , "m3_i5.txt" , "m4_i25.txt" , "m4_i5.txt" , "m5_i25.txt" , "m5_i5.txt" , "m6_i25.txt" , "m6_i5.txt" , "m7_i25.txt" , "m7_i5.txt"]


for i in range(1, 5):
    indice = 0
    valorTotal = 0
    tempoTotal = 0
    contador = 0
    mediaValor = 0
    mediaTempo = 0
    arquivoSaida = f"./saidas/50Its/saidaAlg{i}.txt" 
    with open(f"MediaAlg_{i}.txt", "w") as f:
        with open(arquivoSaida, "r") as arq:
            for linha in arq:
                partes = linha.strip().split(";")
                if ("a/" + arquivos[indice]) == partes[2]:
                    valorTotal += int(partes[3])
                    tempoTotal += int(partes[4]) 
                    contador += 1
                else:
                    mediaValor = valorTotal / contador
                    mediaTempo = tempoTotal / contador
                    mediaTempoSegundos = mediaTempo / 1000
                    formatacao = f"0{mediaTempoSegundos:.2f}".replace(".", ":")
                    linhaMedia = f"{i};{arquivos[indice].replace("m", "M").split(".")[0]};{mediaValor:.0f};{formatacao}\n"
                    f.write(linhaMedia)
                    valorTotal = int(partes[3])
                    tempoTotal = int(partes[4]) 
                    contador = 1
                    indice += 1
                    if indice > len(arquivos):
                        break;
            mediaValor = valorTotal / contador
            mediaTempo = (float)(tempoTotal) / contador
            mediaTempoSegundos = mediaTempo / 1000
            formatacao = f"0{mediaTempoSegundos:.2f}".replace(".", ":")
            linhaMedia = f"{i};{arquivos[indice].replace("m", "M").split(".")[0]};{mediaValor:.0f};{formatacao}\n"
            f.write(linhaMedia)
