import { Hutia, dugongo } from "./classesJS.js";

const Dugongo = new dugongo("Robertão", 100, "mar");
const hutia = new Hutia("Marquin", 1, "Florestas densas");

console.log(`Animal Criado: ${Dugongo.nome}`);

console.log(`Animal Criado: ${hutia.nome}`);

Dugongo.pastar();
Dugongo.nadar();
hutia.correr();
hutia.escalar();
