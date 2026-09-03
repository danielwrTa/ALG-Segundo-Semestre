export class dugongo {
    constructor(nome, peso, habitat) {
        this.nome = nome;
        this.peso = peso;
        this.habitat = habitat;
    }
    nadar() {
        console.log(`&{this.nome} está nadando`);
    }
    pastar() {
        console.log(`&{this.nome} está pastando no fundo do mar.`);
    }
}
export class Hutia {
    
    constructor(nome, peso, habitat) {
        this.nome = nome;
        this.peso = peso;
        this.habitat = habitat;
    }
    correr(nome) {
        console.log(`&{nome} está correndo`);
    }
    escalar(nome) {
        console.log(`&{nome} está escalando`);
    }
}
