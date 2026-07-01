package application;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import DAO.AlunoCursoDAO;
import DAO.AlunoDAO;
import DAO.AlunoResponsavelDAO;
import DAO.CursoDAO;
import DAO.EnderecoDAO;
import DAO.InstituicaoDAO;
import DAO.NotasDAO;
import DAO.ProfessorCursoDAO;
import DAO.ProfessorDAO;
import DAO.ResponsavelDAO;
import entities.Aluno;
import entities.AlunoCurso;
import entities.AlunoResponsavel;
import entities.Curso;
import entities.Endereco;
import entities.Instituicao;
import entities.Notas;
import entities.Professor;
import entities.ProfessorCurso;
import entities.Responsavel;
import ui.MenuAluno;
import ui.MenuCurso;
import ui.MenuEndereco;
import ui.MenuInstituicao;
import ui.MenuPrincipal;
import ui.MenuProfessor;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		AlunoDAO alunoDAO = new AlunoDAO();
		CursoDAO cursoDAO = new CursoDAO();
		EnderecoDAO enderecoDAO = new EnderecoDAO();
		InstituicaoDAO instituicaoDAO = new InstituicaoDAO();
		NotasDAO notasDAO = new NotasDAO();
		ProfessorDAO professorDAO = new ProfessorDAO();
		ResponsavelDAO responsavelDAO = new ResponsavelDAO();
		ProfessorCursoDAO professorCursoDAO = new ProfessorCursoDAO();
		AlunoCursoDAO alunoCursoDAO = new AlunoCursoDAO();
		AlunoResponsavelDAO alunoResponsavelDAO = new AlunoResponsavelDAO();

		int opcaoPrincipal = -1;

		while (opcaoPrincipal != 0) {
			MenuPrincipal.menu();
			int resposta = sc.nextInt();
			sc.nextLine();

			switch (resposta) {

			// ------ MENU INSTITUIÇÃO ------
			case 1:
				int opcaoInstituicao = -1;

				while (opcaoInstituicao != 0) {
					MenuInstituicao.menu();
					opcaoInstituicao = sc.nextInt();
					sc.nextLine();

					switch (opcaoInstituicao) {

					case 1:

						System.out.println("Digite o nome para a Instituição: ");
						String nomeInstituicao = sc.nextLine();
						System.out.println("ID do endereço: ");
						int Endereco_idEndereco = sc.nextInt();

						Instituicao novaInstituicao = new Instituicao(nomeInstituicao, Endereco_idEndereco);
						instituicaoDAO.cadastrarInstituicao(novaInstituicao);

						break;

					case 2:

						System.out.println("Digite o nome do novo Curso:");
						String nomeCurso = sc.nextLine();
						System.out.println("Digite a Carga Horária do Curso: ");
						double cargaHoraria = sc.nextDouble();
						System.out.println("Digite o ID da Instituição: ");
						int idInstituicao = sc.nextInt();

						Curso novoCurso = new Curso(nomeCurso, cargaHoraria, idInstituicao);
						cursoDAO.cadastrarCurso(novoCurso);

						break;

					case 3:

						System.out.println("Digite o ID do curso para ser removido: ");
						int idCursoRemover = sc.nextInt();

						cursoDAO.excluirCurso(idCursoRemover);

						break;

					case 4:

						System.out.println("Digite o ID do curso a ser atualizado: ");
						int idCursoAtualiazar = sc.nextInt();

						System.out.println("Digite o novo nome do Curso: ");
						String nomeNovoCurso = sc.next();
						System.out.println("Digite a nova carga horária: ");
						Double novaCargaHoraria = sc.nextDouble();
						System.out.println("Digite o novo ID para a Instituição: ");
						int novoIDInstituicao = sc.nextInt();

						Curso cursoAtualuizado = new Curso();

						cursoAtualuizado.setNomeCurso(nomeNovoCurso);
						cursoAtualuizado.setCargaHoraria(novaCargaHoraria);
						cursoAtualuizado.setInstituicao_idInstituicao(novoIDInstituicao);
						cursoAtualuizado.setIdCurso(idCursoAtualiazar);

						cursoDAO.atualizarCurso(cursoAtualuizado);

						break;

					case 5:

						System.out.println("Lista das Instituições");

						List<Instituicao> ins = instituicaoDAO.listarTodos();
						for (Instituicao i : ins) {
							System.out.println("Instituição: " + i.getNome());
						}

						break;

					case 6:

						System.out.println("Digite o ID da Instituição a ser atualizada: ");
						int idInstituicaoAtualizar = sc.nextInt();

						System.out.println("Digite o novo nome para a Instituição: ");
						String novoNomeInstituicao = sc.next();

						System.out.println("Digite o ID do novo endereço: ");
						int novoEnderecoInstituicao = sc.nextInt();

						Instituicao instituicaoAtualizar = new Instituicao();

						instituicaoAtualizar.setNome(novoNomeInstituicao);
						instituicaoAtualizar.setEndereco_idEndereco(novoEnderecoInstituicao);
						instituicaoAtualizar.setIdInstituicao(idInstituicaoAtualizar);

						instituicaoDAO.atualizarInstituicao(instituicaoAtualizar);

						break;

					}

				}

				break;

			// ------ MENU CURSO ------
			case 2:

				int opcaoCurso = -1;

				while (opcaoCurso != 0) {
					MenuCurso.menu();
					opcaoCurso = sc.nextInt();
					sc.nextLine();

					switch (opcaoCurso) {

					case 1:

						System.out.println("Lista de Cursos: ");
						List<Curso> listaCurso = cursoDAO.listarTodos();

						for (Curso c : listaCurso) {
							System.out.println(c.getNomeCurso());
						}

						break;

					case 2:

						System.out.println("Digite o ID do Aluno: ");
						int idAlunoListaCursos = sc.nextInt();

						AlunoCursoDAO acAluno = new AlunoCursoDAO();

						List<AlunoCurso> listaACAluno = acAluno.listaAluno(idAlunoListaCursos);

						System.out.println("------- Lista de Cursos do Aluno -------");

						if (!listaACAluno.isEmpty()) {

							System.out.println("Nome Aluno: " + listaACAluno.get(0).getNomeAluno());

							for (AlunoCurso acaluno : listaACAluno) {
								System.out.println("Nome Curso: " + acaluno.getNomeCurso());
							}

						} else {
							System.out.println("Aluno não possui cursos.");
						}

						System.out.println("--------------------------------");

						break;

					case 3:

						System.out.print("Digite o ID do Curso: ");
						int idCurso = sc.nextInt();

						ProfessorCursoDAO dao = new ProfessorCursoDAO();

						List<ProfessorCurso> lista = dao.listarProfessoresCurso(idCurso);

						System.out.println("------- Lista de Professores -------");

						if (!lista.isEmpty()) {

							System.out.println("Nome Curso: " + lista.get(0).getNomeCurso());

							for (ProfessorCurso pc : lista) {
								System.out.println("Nome Professor: " + pc.getNomeProfessor());
							}

						} else {
							System.out.println("Nenhum professor vinculado a este curso.");
						}

						System.out.println("------------------------------------");

						break;

					case 4:
						System.out.print("Digite o ID do Curso: ");
						int idCursoAluno = sc.nextInt();

						AlunoCursoDAO acCurso = new AlunoCursoDAO();

						List<AlunoCurso> listaACCurso = acCurso.listaCurso(idCursoAluno);

						System.out.println("------- Lista da Turma -------");

						if (!listaACCurso.isEmpty()) {

							System.out.println("Nome Curso: " + listaACCurso.get(0).getNomeCurso());

							for (AlunoCurso accurso : listaACCurso) {
								System.out.println("Nome Aluno: " + accurso.getNomeAluno());
							}

						} else {
							System.out.println("Nenhum Aluno Vinculado a este Curso!");
						}

						System.out.println("------------------------------------");

						break;

					case 5:

						System.out.println("Digite ID do Aluno: ");
						int idAlunoAtualizarCurso = sc.nextInt();
						System.out.println("Digite o ID do curso para adicionar ao Aluno: ");
						int idCursoAtualizarCurso = sc.nextInt();

						alunoCursoDAO.addVinculoAlunoCurso(idAlunoAtualizarCurso, idCursoAtualizarCurso);

						break;

					case 6:

						System.out.println("Digite ID do Aluno: ");
						int idAlunoRemoverCurso = sc.nextInt();
						System.out.println("Digite o ID do curso para adicionar ao Aluno: ");
						int idCursoRemoverAluno = sc.nextInt();

						alunoCursoDAO.removerAlunoDoCurso(idAlunoRemoverCurso, idCursoRemoverAluno);

						break;

					}

				}

				break;

			// ------ MENU PROFESSOR ------
			case 3:

				int opcaoProfessor = -1;

				while (opcaoProfessor != 0) {
					MenuProfessor.menu();
					opcaoProfessor = sc.nextInt();
					sc.nextLine();

					switch (opcaoProfessor) {

					case 1:

						System.out.println("Digite nome do Professor: ");
						String nomeProfessor = sc.nextLine();
						System.out.println("Digite a data de nascimento: ");
						String dataNascimentoProfessor = sc.nextLine();
						System.out.println("Digite o CPF: ");
						String cpfProfessor = sc.nextLine();
						System.out.println("Digite o telefone: ");
						String telefoneProfessor = sc.nextLine();
						System.out.println("Digite o grau Acadêmico: ");
						String grauAcademicoProfessor = sc.nextLine();
						System.out.println("Digite o ID do Endereço: ");
						int idEnderecoProfessor = sc.nextInt();

						Professor novoProfessor = new Professor(nomeProfessor, dataNascimentoProfessor, cpfProfessor,
								telefoneProfessor, grauAcademicoProfessor, idEnderecoProfessor);

						professorDAO.cadastrarProfessor(novoProfessor);

						break;

					case 2:

						System.out.println("Digite o ID do professor para consulta: ");
						int idProfessorConsulta = sc.nextInt();

						System.out.println("------- Informações do Professor -------");

						professorDAO.consultarProfessor(idProfessorConsulta);

						System.out.println("--------------------------------");

						break;

					case 3:

						System.out.println("Digite o ID do Professor para atualizar os dados: ");
						int idProfessorAtualizar = sc.nextInt();

						System.out.println("Digite o nome: ");
						String novoNomeProfessor = sc.next();
						System.out.println("Digite a data de nascimento: ");
						String novaDataNascimentoProfessor = sc.next();
						System.out.println("Digite o CPF: ");
						String novoCpfProfessor = sc.next();
						System.out.println("Digite o telefone: ");
						String novoTelefoneProfessor = sc.next();
						System.out.println("Digite o grau acadêmico: ");
						String novoGrauAcademicoProfessor = sc.next();
						System.out.println("Digite o novo ID do Endereço: ");
						int novoEnderecoProfessor = sc.nextInt();

						Professor professorAtualizar = new Professor();

						professorAtualizar.setNome(novoNomeProfessor);
						professorAtualizar.setDataNascimento(novaDataNascimentoProfessor);
						professorAtualizar.setCpf(novoCpfProfessor);
						professorAtualizar.addTelefone(novoTelefoneProfessor);
						professorAtualizar.setGrauAcademico(novoGrauAcademicoProfessor);
						professorAtualizar.setEndereco_idEndereco(novoEnderecoProfessor);
						professorAtualizar.setIdProfessor(idProfessorAtualizar);

						professorDAO.atualizarProfessor(professorAtualizar);

						break;

					case 4:

						System.out.println("Digite o ID do Professor: ");
						int idProfessorVincularCursoConsulta = sc.nextInt();

						ProfessorCursoDAO professorCurso = new ProfessorCursoDAO();

						List<ProfessorCurso> lista = professorCurso.listarTudo(idProfessorVincularCursoConsulta);

						System.out.println("------- Lista de Cursos do Professor -------");

						if (!lista.isEmpty()) {

							System.out.println("Nome Professor: " + lista.get(0).getNomeProfessor());

							for (ProfessorCurso pc : lista) {
								System.out.println("Nome Curso: " + pc.getNomeCurso());
							}

						} else {
							System.out.println("Professor não possui cursos.");
						}

						System.out.println("--------------------------------");

						break;

					case 5:

						System.out.println("Digite o ID do Aluno para adicionar a Nota: ");
						int idAlunoNovaNota = sc.nextInt();
						System.out.println("Digite o ID do Professor que vai adicionar a nota: ");
						int idProfessorNovaNota = sc.nextInt();
						System.out.println("Digite o ID do Curso para a nota: ");
						int idCursoNovaNota = sc.nextInt();
						System.out.println("Digite a nota: ");
						double novaNota = sc.nextDouble();

						Notas notaNovaAluno = new Notas(idAlunoNovaNota, idProfessorNovaNota, idCursoNovaNota,
								novaNota);
						notasDAO.cadastrarNota(notaNovaAluno);

						break;

					case 6:

						System.out.println("Digite o ID da nota a ser atualizada: ");
						int idNotaAtualizar = sc.nextInt();
						System.out.println("Digite a nova nota: ");
						double notaAtualizarAluno = sc.nextDouble();

						Notas notasAtualizar = new Notas(notaAtualizarAluno, idNotaAtualizar);
						notasDAO.atualizarNota(notasAtualizar);

						break;

					case 7:

						System.out.println("Digite o ID da nota a ser excluida: ");
						int idNotaExcluir = sc.nextInt();

						notasDAO.excluirNota(idNotaExcluir);

						break;

					case 8:

						System.out.println("Digite o ID do Professor: ");
						int idProfessorVincularCurso = sc.nextInt();
						System.out.println("Digite o ID do Curso: ");
						int idCursoVincularProfessor = sc.nextInt();

						professorCursoDAO.vincularProfessorCurso(idProfessorVincularCurso, idCursoVincularProfessor);

						break;

					case 9:

						System.out.println("Digite o ID do Professor: ");
						int idProfessorVincularCursoRemover = sc.nextInt();
						System.out.println("Digite o ID do Curso: ");
						int idCursoVincularProfessorRemover = sc.nextInt();

						professorCursoDAO.removerVinculoProfessorCurso(idProfessorVincularCursoRemover,
								idCursoVincularProfessorRemover);

						break;

					}

				}

				break;

			// ------ MENU ALUNO ------
			case 4:

				int opcaoAluno = -1;

				while (opcaoAluno != 0) {
					MenuAluno.menu();
					opcaoAluno = sc.nextInt();
					sc.nextLine();

					switch (opcaoAluno) {

					case 1:

						System.out.println("Digite nome do Aluno: ");
						String nomeAluno = sc.nextLine();

						String dataNascimento = lerDataValida(sc);

						System.out.println("Digite o CPF: ");
						String cpfAluno = sc.nextLine();
						System.out.println("Digite o telefone: ");
						String telefoneAluno = sc.nextLine();
						System.out.println("Número de matricula: ");
						int numeroMatriculaAluno = sc.nextInt();
						System.out.println("Digite o ID do Endereço: ");
						int idEnderecoAluno = sc.nextInt();
						sc.nextLine();

						Aluno novoAluno = new Aluno(nomeAluno, dataNascimento, cpfAluno, telefoneAluno,
								numeroMatriculaAluno, idEnderecoAluno);

						int idNovoAluno = alunoDAO.cadastrarAluno(novoAluno);

						int idadeNum = calcularIdade(dataNascimento);

						if (idadeNum < 18) {

							System.out.println("------- Aluno Menor de Idade -------");
							System.out.println("------- Cadastro do Responsável");

							System.out.println("Digite nome do Responsável: ");
							String nomeResponsável = sc.nextLine();
							System.out.println("Digite a data de nascimento: ");
							String dataNascimentoResponsável = sc.nextLine();
							System.out.println("Digite o CPF: ");
							String cpfResponsável = sc.nextLine();
							System.out.println("Digite o telefone: ");
							String telefoneResponsável = sc.nextLine();
							System.out.println("Digite o parentesco: ");
							String parentesco = sc.next();

							Responsavel responsavel = new Responsavel(nomeResponsável, dataNascimentoResponsável,
									cpfResponsável, telefoneResponsável);

							int idResponsavel = responsavelDAO.cadastrarResponsavel(responsavel);

							alunoResponsavelDAO.cadastrarResponsave(idNovoAluno, idResponsavel, parentesco);

						}

						break;

					case 2:

						System.out.println("Digite o ID do Aluno: ");
						int idAluno = sc.nextInt();

						System.out.println("------- Informações do Aluno -------");

						alunoDAO.consultarAluno(idAluno);

						System.out.println("--------------------------------");

						break;

					case 3:

						System.out.println("Digite o ID do Aluno: ");
						int idAlunoConsultaNotas = sc.nextInt();

						notasDAO.listarTodos(idAlunoConsultaNotas);

						break;

					case 4:

						System.out.println("Digite o ID do aluno: ");
						int idAlunoMedia = sc.nextInt();
						System.out.println("Digite o ID do Curso: ");
						int idCursoMedia = sc.nextInt();

						double mediaFinal = notasDAO.mediaFinal(idAlunoMedia, idCursoMedia);

						System.out.println("Média Final = " + mediaFinal);

						break;

					case 5:

						System.out.println("Digite o ID do aluno: ");
						int idAlunoAlterarEndereco = sc.nextInt();
						System.out.println("Digite o novo ID do Endereco: ");
						int idEnderecoAlterar = sc.nextInt();

						Aluno alunoAlterarEndereco = new Aluno();

						alunoAlterarEndereco.setEndereco_idEndereco(idEnderecoAlterar);
						alunoAlterarEndereco.setIdAluno(idAlunoAlterarEndereco);

						alunoDAO.alterarEndereco(alunoAlterarEndereco);

						break;

					case 6:

						System.out.println("Digite o ID do aluno: ");
						int idAlunoRemoverEndereco = sc.nextInt();

						Aluno alunoRemoverEndereco = new Aluno();

						alunoRemoverEndereco.setIdAluno(idAlunoRemoverEndereco);

						alunoDAO.removerEndereco(alunoRemoverEndereco);

						break;

					case 7:

						System.out.println("Digite nome do Responsável: ");
						String nomeResponsável = sc.nextLine();
						System.out.println("Digite a data de nascimento: ");
						String dataNascimentoResponsável = sc.nextLine();
						System.out.println("Digite o CPF: ");
						String cpfResponsável = sc.nextLine();
						System.out.println("Digite o telefone: ");
						String telefoneResponsável = sc.nextLine();
						System.out.println("Digite o parentesco: ");
						String parentesco = sc.next();

						Responsavel responsavel = new Responsavel(nomeResponsável, dataNascimentoResponsável,
								cpfResponsável, telefoneResponsável);

						int idResponsavel = responsavelDAO.cadastrarResponsavel(responsavel);

						System.out.println("Digite o ID do Aluno: ");
						int idAlunoResponsavel = sc.nextInt();

						alunoResponsavelDAO.cadastrarResponsave(idResponsavel, idAlunoResponsavel, parentesco);

						break;

					case 8:

						System.out.println("Digite o ID do Aluno: ");
						int idAlunoResponsavelAlunoRemover = sc.nextInt();
						System.out.println("Digite o ID do Responsável: ");
						int idAlunoResponsavelResponsavelRemover = sc.nextInt();

						alunoResponsavelDAO.deletarAlunoResponsavel(idAlunoResponsavelAlunoRemover,
								idAlunoResponsavelResponsavelRemover);

						break;

					case 9:

						System.out.println("Lista de Todos os Alunos");
						List<Aluno> listaAlunos = alunoDAO.listarTodos();
						for (Aluno a : listaAlunos) {
							a.exibirInformacoes();
							System.out.println("--------------------------------");
						}

						break;

					case 10:

						System.out.println("Digite o ID do Aluno para atualizar: ");
						int idAlunoAtualizar = sc.nextInt();

						System.out.println("Digite novo nome do Aluno: ");
						String novoNomeAluno = sc.next();
						System.out.println("Digite a data de nascimento: ");
						String novadataNascimentoAluno = sc.next();
						System.out.println("Digite o CPF: ");
						String novoCpfAluno = sc.next();
						System.out.println("Digite o telefone: ");
						String novoTelefoneAluno = sc.next();

						Aluno alunoAtualizar = new Aluno(novoNomeAluno, novadataNascimentoAluno, novoCpfAluno,
								novoTelefoneAluno, idAlunoAtualizar);

						alunoDAO.atualizarAluno(alunoAtualizar);

						break;

					case 11:

						System.out.println("Digite o ID do Aluno: ");
						int idAlunoListaResponsavel = sc.nextInt();

						AlunoResponsavelDAO ac = new AlunoResponsavelDAO();
						List<AlunoResponsavel> listaAC = ac.lista(idAlunoListaResponsavel);

						System.out.println("------- Lista de Responsáveis do Aluno -------");

						if (!listaAC.isEmpty()) {

							System.out.println("Nome Aluno: " + listaAC.get(0).getNomeAluno());

							for (AlunoResponsavel aaa : listaAC) {
								System.out.println("Nome Responsável: " + aaa.getNomeResponsavel());
							}

						} else {
							System.out.println("Aluno não possui responsáveis.");
						}

						break;

					}

				}

				break;

			// ------ MENU ENDEREÇO ------
			case 5:

				int opcaoEndereco = -1;

				while (opcaoEndereco != 0) {
					MenuEndereco.menu();
					opcaoEndereco = sc.nextInt();
					sc.nextLine();

					switch (opcaoEndereco) {

					case 1:

						System.out.println("Digite o cep: ");
						String cepEnderecoNovo = sc.next();
						System.out.println("Digite a UF: ");
						String ufEnderecoNovo = sc.next();
						System.out.println("Digite a Cidade: ");
						String cidadeEnderecoNovo = sc.next();
						System.out.println("Digite o Bairro: ");
						String bairroEnderecoNovo = sc.next();
						System.out.println("Digite a Rua: ");
						String ruaEnderecoNovo = sc.next();
						sc.nextLine();
						System.out.println("Digite o Número: ");
						int numeroEnderecoNovo = sc.nextInt();
						System.out.println("Digite o Complemento: ");
						String complementoEnderecoNovo = sc.next();

						Endereco novoEndereco = new Endereco(cepEnderecoNovo, ufEnderecoNovo, cidadeEnderecoNovo,
								bairroEnderecoNovo, ruaEnderecoNovo, numeroEnderecoNovo, complementoEnderecoNovo);

						enderecoDAO.cadastrarEndereco(novoEndereco);

						break;

					case 2:

						System.out.println("Digite o ID do Endereço para ser Atualizado: ");
						int idEnderecoAtualizar = sc.nextInt();

						System.out.println("Digite o cep: ");
						String cepEnderecoAtualizar = sc.next();
						System.out.println("Digite a UF: ");
						String ufEnderecoAtualizar = sc.next();
						System.out.println("Digite a Cidade: ");
						String cidadeEnderecoAtualizar = sc.next();
						System.out.println("Digite o Bairro: ");
						String bairroEnderecoAtualizar = sc.next();
						System.out.println("Digite a Rua: ");
						String ruaEnderecoAtualizar = sc.next();
						System.out.println("Digite o Número: ");
						int numeroEnderecoAtualizar = sc.nextInt();
						System.out.println("Digite o Complemento: ");
						String complementoEnderecoAtualizar = sc.next();

						Endereco enderecoAtualizado = new Endereco();

						enderecoAtualizado.setCep(cepEnderecoAtualizar);
						enderecoAtualizado.setUf(ufEnderecoAtualizar);
						enderecoAtualizado.setCidade(cidadeEnderecoAtualizar);
						enderecoAtualizado.setBairro(bairroEnderecoAtualizar);
						enderecoAtualizado.setRua(ruaEnderecoAtualizar);
						enderecoAtualizado.setNumero(numeroEnderecoAtualizar);
						enderecoAtualizado.setComplemento(complementoEnderecoAtualizar);
						enderecoAtualizado.setIdEndereco(idEnderecoAtualizar);

						enderecoDAO.atualizarEndereco(enderecoAtualizado);

						break;

					case 3:

						System.out.println("Digite o ID do endereço para ser excluido: ");
						int idEnderecoExcluir = sc.nextInt();

						enderecoDAO.excluirEndereco(idEnderecoExcluir);

						break;

					case 4:

						System.out.println("Digite o ID do Endereço: ");
						int idEnderecoConsulta = sc.nextInt();

						System.out.println("------- Informações do Endereço -------");

						enderecoDAO.listarEndereco(idEnderecoConsulta);

						break;

					case 5:

						System.out.println("Lista de Todos os Endereços");

						List<Endereco> listarTodosEnderecos = enderecoDAO.listarTodos();
						for (Endereco e : listarTodosEnderecos) {

							e.exibirEndereco();

							System.out.println("--------------------------------");

						}

						break;

					}

				}

				break;

			}

		}

		sc.close();

	}

	public static String lerDataValida(Scanner sc) {

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("dd-MM-yyyy");

		while (true) {

			System.out.println("Digite a data de nascimento (dd/MM/yyyy ou dd-MM-yyyy): ");
			String data = sc.nextLine();

			try {
				// valida tentativa de parse
				LocalDate.parse(data, formatter);
				return data;

			} catch (DateTimeParseException e1) {
				try {
					LocalDate.parse(data, formatter2);
					return data;

				} catch (DateTimeParseException e2) {
					System.out.println("❌ Formato inválido! Tente novamente.");
				}
			}
		}
	}

	public static int calcularIdade(String dataNascimento) {

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("dd-MM-yyyy");

		LocalDate nascimento;

		try {
			nascimento = LocalDate.parse(dataNascimento, formatter);
		} catch (DateTimeParseException e1) {
			nascimento = LocalDate.parse(dataNascimento, formatter2);
		}

		return Period.between(nascimento, LocalDate.now()).getYears();
	}

}
