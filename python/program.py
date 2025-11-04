import timeit
import subprocess
import os

java_dir = os.path.abspath("../java")

# Ejercicio 4 original
codigo_ej4 = f"""
import subprocess
subprocess.run(["java", "-cp", "{java_dir}", "Ejercicio4"], input="3\\n-2\\n7\\n4\\n-5\\nn\\n", text=True)
"""

# Ejercicio 4 optimizado
codigo_opej4 = f"""
import subprocess
subprocess.run(["java", "-cp", "{java_dir}", "OpEjercicio4"], input="3\\n-2\\n7\\n4\\n-5\\nn\\n", text=True)
"""

# Ejercicio 5 original
codigo_ej5 = f"""
import subprocess
subprocess.run(["java", "-cp", "{java_dir}", "Ejercicio5"], input="Juan\\n30\\n8000\\n", text=True)
"""

# Ejercicio 5 optimizado
codigo_opej5 = f"""
import subprocess
subprocess.run(["java", "-cp", "{java_dir}", "OpEjercicio5"], input="Juan\\n30\\n8000\\n", text=True)
"""

# Medir tiempos (10 repeticiones cada uno)
tiempo_ej4 = timeit.timeit(stmt=codigo_ej4, number=10)
tiempo_opej4 = timeit.timeit(stmt=codigo_opej4, number=10)
tiempo_ej5 = timeit.timeit(stmt=codigo_ej5, number=10)
tiempo_opej5 = timeit.timeit(stmt=codigo_opej5, number=10)

# Resultados promedio
print("===== RESULTADOS DE MEDICIÓN =====")
print(f"Ejercicio 4 original:     {tiempo_ej4/10:.6f} segundos")
print(f"Ejercicio 4 optimizado:   {tiempo_opej4/10:.6f} segundos")
print(f"Ejercicio 5 original:     {tiempo_ej5/10:.6f} segundos")
print(f"Ejercicio 5 optimizado:   {tiempo_opej5/10:.6f} segundos")
print("==================================")
