class ConvertidorInfija {
    constructor() {
        this.operadores = ['+', '-', '*', '/', '^'];
    }

    prioridad(c) {
        switch (c) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
            default:
                return 0;
        }
    }

    esOperador(c) {
        return this.operadores.includes(c);
    }

    esOperando(c) {
        return /^-?\d+$/.test(c) || /^[a-zA-Z]+$/.test(c); // acepta números negativos y letras
    }

    // 
    tokenizar(expresion) {
        const tokens = [];
        let buffer = '';

        for (let i = 0; i < expresion.length; i++) {
            const actual = expresion[i];
            const anterior = i > 0 ? expresion[i - 1] : '';
            const siguiente = i + 1 < expresion.length ? expresion[i + 1] : '';

            if (/\d/.test(actual)) {
                buffer += actual;
            } else if (actual === '-' && anterior === '(' && /\d/.test(siguiente)) {
                buffer = '-' + siguiente;
                i++; // saltamos el número ya agrupado
            } else {
                if (buffer) {
                    tokens.push(buffer);
                    buffer = '';
                }
                tokens.push(actual);
            }
        }

        if (buffer) {
            tokens.push(buffer);
        }

        return tokens;
    }

    aPostfija(expresion) {
        const pila = [];
        let resultado = '';
        const tokens = this.tokenizar(expresion);

        for (let simbolo of tokens) {
            if (simbolo === '(') {
                pila.push(simbolo);
            } else if (simbolo === ')') {
                while (pila.length && pila[pila.length - 1] !== '(') {
                    resultado += pila.pop();
                }
                pila.pop(); // Quita '('
            } else if (this.esOperando(simbolo)) {
                resultado += simbolo;
            } else if (this.esOperador(simbolo)) {
                while (
                    pila.length &&
                    this.esOperador(pila[pila.length - 1]) &&
                    this.prioridad(pila[pila.length - 1]) >= this.prioridad(simbolo)
                ) {
                    resultado += pila.pop();
                }
                pila.push(simbolo);
            }
        }

        while (pila.length) {
            resultado += pila.pop();
        }

        return resultado;
    }

    aPrefija(expresion) {
        const operadores = [];
        const operandos = [];
        const tokens = this.tokenizar(expresion).reverse();

        for (let simbolo of tokens) {
            if (simbolo === ')') {
                operadores.push(simbolo);
            } else if (simbolo === '(') {
                while (operadores.length && operadores[operadores.length - 1] !== ')') {
                    const op = operadores.pop();
                    const a = operandos.pop();
                    const b = operandos.pop();
                    operandos.push(op + a + b);
                }
                operadores.pop(); // Quita ')'
            } else if (this.esOperando(simbolo)) {
                operandos.push(simbolo);
            } else if (this.esOperador(simbolo)) {
                while (
                    operadores.length &&
                    this.esOperador(operadores[operadores.length - 1]) &&
                    this.prioridad(operadores[operadores.length - 1]) > this.prioridad(simbolo)
                ) {
                    const op = operadores.pop();
                    const a = operandos.pop();
                    const b = operandos.pop();
                    operandos.push(op + a + b);
                }
                operadores.push(simbolo);
            }
        }

        while (operadores.length) {
            const op = operadores.pop();
            const a = operandos.pop();
            const b = operandos.pop();
            operandos.push(op + a + b);
        }

        return operandos.pop();
    }

    convertir(expresion) {
        return {
            infija: expresion,
            postfija: this.aPostfija(expresion),
            prefija: this.aPrefija(expresion)
        };
    }
}

function convertir() {
    const expresion = document.getElementById('expresion').value;
    const convertidor = new ConvertidorInfija();
    const resultado = convertidor.convertir(expresion);

    document.getElementById('infija').textContent = resultado.infija;
    document.getElementById('postfija').textContent = resultado.postfija;
    document.getElementById('prefija').textContent = resultado.prefija;
}

