package com.doterp.security;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.doterp.bean.database.Usuario;
import com.doterp.repository.dot.UserRepository;


@Service
public class JwtUserDetailsService implements UserDetailsService {

    @Autowired
    UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
        Usuario user = userRepository.pesquisaLogin(userName);
        if(null == user){
            throw new UsernameNotFoundException("Nome de usuário ou senha inválidos.");
        }
        List<SimpleGrantedAuthority> grantedAuths = new ArrayList<>();
		grantedAuths.add(new SimpleGrantedAuthority("ROLE_ADMIN")); 
		
        return new org.springframework.security.core.userdetails.User(user.getLogin(), user.getSenha(), grantedAuths);
    }
}
