
package filter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Filtro responsável pela proteção contra
 * requisições CSRF no catálogo de mídias.
 */
@WebFilter("/midias")
public class CsrfFilter implements Filter {

    private static final String TOKEN_NAME = "csrfToken";

    private static final SecureRandom RANDOM =
            new SecureRandom();

    @Override
    public void init(FilterConfig filterConfig)
            throws ServletException {

        // Nenhuma configuração inicial necessária.
    }

    /**
     * Gera ou verifica o token de sessão antes de encaminhar a requisição.
     * @param request requisição recebida
     * @param response resposta enviada
     * @param chain cadeia de filtros
     * @throws IOException se ocorrer falha de entrada ou saída
     * @throws ServletException se o processamento falhar
     */
    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest =
                (HttpServletRequest) request;

        HttpServletResponse httpResponse =
                (HttpServletResponse) response;

        httpRequest.setCharacterEncoding("UTF-8");

        String metodo = httpRequest.getMethod();

        // Requisições GET e HEAD podem criar
        // uma sessão e receber um token.
        if ("GET".equals(metodo)
                || "HEAD".equals(metodo)) {

            HttpSession session =
                    httpRequest.getSession();

            synchronized (session) {

                if (session.getAttribute(TOKEN_NAME) == null) {

                    session.setAttribute(
                            TOKEN_NAME,
                            gerarToken());
                }
            }

            httpResponse.setHeader(
                    "Cache-Control", "no-store");

            chain.doFilter(request, response);

            return;
        }

        // Validar requisições que modificam dados.
        if ("POST".equals(metodo)) {

            HttpSession session =
                    httpRequest.getSession(false);

            String tokenSessao = null;

            if (session != null) {

                tokenSessao = (String)
                        session.getAttribute(TOKEN_NAME);
            }

            String tokenRecebido =
                    httpRequest.getParameter(TOKEN_NAME);

            if (!tokensValidos(
                    tokenSessao, tokenRecebido)) {

                httpResponse.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "Token de segurança inválido ou ausente.");

                return;
            }

            chain.doFilter(request, response);

            return;
        }

        // Bloquear métodos não utilizados pela aplicação.
        httpResponse.setHeader(
                "Allow", "GET, HEAD, POST");

        httpResponse.sendError(
                HttpServletResponse.SC_METHOD_NOT_ALLOWED);
    }

    // Gerar um token aleatório de 256 bits.
    private String gerarToken() {

        byte[] bytes = new byte[32];

        RANDOM.nextBytes(bytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
    }

    // Comparar o token recebido com o da sessão.
    private boolean tokensValidos(
            String tokenSessao,
            String tokenRecebido) {

        if (tokenSessao == null
                || tokenRecebido == null) {

            return false;
        }

        return MessageDigest.isEqual(
                tokenSessao.getBytes(
                        StandardCharsets.UTF_8),

                tokenRecebido.getBytes(
                        StandardCharsets.UTF_8));
    }

    @Override
    public void destroy() {

        // Nenhum recurso precisa ser liberado.
    }
}
