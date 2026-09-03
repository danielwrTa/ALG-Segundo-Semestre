export class dugongo{
    nome : string;
    peso : number;
    habitat : string;
    
    constructor(nome : string, peso : number , habitat : string){
        this.nome= nome;
        this.peso = peso;
        this.habitat = habitat;
    }

    nadar(): void{
        console.log(`&{this.nome} está nadando`);
    }

    pastar(): void{
        console.log(`&{this.nome} está pastando no fundo do mar.`);
    }
}

export class Hutia{
    nome : string;
    peso : number;
    habitat : string;
    
    constructor(nome : string, peso : number , habitat : string){
        this.nome= nome;
        this.peso = peso;
        this.habitat = habitat;
    }

    correr(): void{
        console.log(`&{this.nome} está correndo`);
    }

    escalar(): void{
        console.log(`&{this.nome} está escalando`);
    }
}