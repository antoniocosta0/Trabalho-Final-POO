**README**

Autores: Antônio Lobato Costa, Carlos Magno Azeredo Pessanha Barbosa, Vinicius Pires, Eduardo Hoffmann

Professor: Daniel Callegari

Disciplina: Programação Orientada à Objetos

Sistema de Exames Laboratoriais

1. Descrição do Projeto:  
   	Este projeto implementa um Sistema de Exames Laboratoriais em Java, utilizando conteúdos vistos na disciplina. A aplicação permite cadastrar pacientes, registrar exames de sangue e urina, buscar exames por CPF, listar todos os exames cadastrados e gerar estatísticas específicas por paciente. Foram aplicados conceitos como encapsulamento, herança, polimorfismo, classes abstratas, interfaces funcionais, expressões lambda, coleções com Stream API e programação orientada a eventos por meio do Java Swing. A interface gráfica foi construída apenas com componentes apresentados em aula (JFrame, JPanel, JButton, JTextField, JTextArea, JScrollPane, JComboBox), conforme as restrições do trabalho. Pacientes possuem informações como nome, CPF, telefone, sexo e data de nascimento, sendo o CPF a chave para evitar duplicidade. Os exames são estruturados em uma hierarquia com a classe abstrata Exame e suas subclasses ExameSangue e ExameUrina, representando especializações distintas. O sistema calcula, para cada paciente, o número de exames por tipo e a média dos valores principais (glicose ou proteínas) utilizando uma interface funcional, permitindo flexibilidade no cálculo por meio de expressões lambda. O projeto está organizado em pacotes (model, service, util, view, app), seguindo boas práticas de modularização e clareza estrutural.

2. Autoavaliação  
    10,0

3. Justificativa da Autoavaliação:  
   	Consideramos a nota 10,0 adequada porque o trabalho atende completamente ao enunciado e demonstra domínio dos conceitos essenciais da disciplina. A hierarquia de classes foi corretamente implementada, o uso de herança e polimorfismo está de acordo com o que foi ensinado e a interface funcional foi aplicada da maneira esperada, utilizando expressões lambda em conjunto com streams. O sistema está organizado, evita duplicidade de pacientes por meio do CPF, calcula estatisticas de forma correta e mantém boa separação entre lógica de negócios e interface. O código é legível, coerente e demonstra compreensão dos princípios fundamentais de POO e da programação funcional introduzida no curso. Por esses motivos, acreditamos ter alcançado todos os objetivos propostos, justificando a nota máxima.

