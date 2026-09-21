arquivos = ["m0_i15.txt" , "m0_i30.txt" , "m1_i15.txt" , "m1_i30.txt" , "m2_i15.txt" , "m2_i30.txt" , "m3_i15.txt" , "m3_i30.txt" , "m4_i15.txt" , "m4_i30.txt" , "m5_i15.txt" , "m5_i30.txt" , "m6_i15.txt" , "m6_i30.txt" , "m7_i15.txt" , "m7_i30.txt"
,"m0_i1.txt" , "m0_i35.txt" , "m1_i1.txt" , "m1_i35.txt" , "m2_i1.txt" , "m2_i35.txt" , "m3_i1.txt" , "m3_i35.txt" , "m4_i1.txt" , "m4_i35.txt" , "m5_i1.txt" , "m5_i35.txt" , "m6_i1.txt" , "m6_i35.txt" , "m7_i1.txt" , "m7_i35.txt"
,"m0_i20.txt" , "m0_i40.txt" , "m1_i20.txt" , "m1_i40.txt" , "m2_i20.txt" , "m2_i40.txt" , "m3_i20.txt" , "m3_i40.txt" , "m4_i20.txt" , "m4_i40.txt" , "m5_i20.txt" , "m5_i40.txt" , "m6_i20.txt" , "m6_i40.txt" , "m7_i20.txt" , "m7_i40.txt"
,"m0_i25.txt" , "m0_i5.txt" , "m1_i25.txt" , "m1_i5.txt" , "m2_i25.txt" , "m2_i5.txt" , "m3_i25.txt" , "m3_i5.txt" , "m4_i25.txt" , "m4_i5.txt" , "m5_i25.txt" , "m5_i5.txt" , "m6_i25.txt" , "m6_i5.txt" , "m7_i25.txt" , "m7_i5.txt"]


seeds = [141592, 653589, 793238, 462643, 383279,
         502884, 197169, 399375, 105820, 974944, 
         592307, 816406, 286208, 998628, 34825, 
         342117, 67982, 148086, 513282, 306647, 
         93844, 609550, 582231, 725359, 408128,
         481117, 450284, 102701, 938521, 105559]

for a in range(1, 5):
     with open(f"scriptAlg_{a}.txt", "w") as f:
        for i in arquivos:
            for s in seeds:
                linha = f"java cutting_problem.Start {a} {s} a/{i}\n"
                f.write(linha)