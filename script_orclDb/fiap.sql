SELECT * FROM java_categoria;

CREATE TABLE java_categoria(
    id_categoria NUMBER,
    categoria VARCHAR2(50),
    PRIMARY KEY (id_categoria)
);

CREATE TABLE java_despesa(
    id_despesa NUMBER,
    descricao VARCHAR2(100),
    valor NUMBER(10,2),
    data DATE,
    id_categoria NUMBER,
    PRIMARY KEY (id_despesa),
    FOREIGN KEY (id_categoria) REFERENCES java_categoria(id_categoria)
    ON DELETE CASCADE
);

SELECT * FROM java_despesa;

INSERT INTO java_despesa VALUES(100, 'Viagem de uber para a fiap', 50, TO_DATE('21/08/2025', 'dd/MM/yyyy'), 1);
INSERT INTO java_despesa VALUES(101, 'Festa da fiap', 500, TO_DATE('21/08/2025', 'dd/MM/yyyy'), 4);