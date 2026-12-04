/*
 * Copyright (c) 2002-2021, City of Paris
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *  1. Redistributions of source code must retain the above copyright notice
 *     and the following disclaimer.
 *
 *  2. Redistributions in binary form must reproduce the above copyright notice
 *     and the following disclaimer in the documentation and/or other materials
 *     provided with the distribution.
 *
 *  3. Neither the name of 'Mairie de Paris' nor 'Lutece' nor the names of its
 *     contributors may be used to endorse or promote products derived from
 *     this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDERS OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 *
 * License 1.0
 */
package fr.paris.lutece.portal.business.rbac;

import java.util.ArrayList;
import java.util.Collection;

/**
 * Compatibilite binaire de plugin-profiles 2.0.3 avec lutece-core 7.
 *
 * lutece-core 7.0 a retire AdminRoleHome au profit de RBACRoleHome. plugin-profiles 2.0.3, compile
 * pour le core 6, l'appelle encore (ProfilesJspBean : affectation des roles a un profil ;
 * ProfilesAdminUserFieldListener : creation et modification des utilisateurs). Cette classe
 * restitue les deux methodes appelees, avec leur signature d'origine, en deleguant a RBACRoleHome.
 *
 * A retirer si plugin-profiles passe sur une version concue pour Lutece 7.
 */
@SuppressWarnings( "deprecation" )
public final class AdminRoleHome
{
    /**
     * Private constructor - this class need not be instantiated
     */
    private AdminRoleHome( )
    {
    }

    /**
     * Returns the role whose key is specified in parameter
     *
     * @param strRoleKey
     *            The role key
     * @return the role, or null if it does not exist
     */
    public static AdminRole findByPrimaryKey( String strRoleKey )
    {
        return toAdminRole( RBACRoleHome.findByPrimaryKey( strRoleKey ) );
    }

    /**
     * Returns all the roles, as AdminRole instances (plugin-profiles casts each element)
     *
     * @return the roles
     */
    public static Collection<AdminRole> findAll( )
    {
        Collection<RBACRole> listRoles = RBACRoleHome.findAll( );
        Collection<AdminRole> listAdminRoles = new ArrayList<>( listRoles.size( ) );

        for ( RBACRole role : listRoles )
        {
            listAdminRoles.add( toAdminRole( role ) );
        }

        return listAdminRoles;
    }

    /**
     * Copies a RBACRole into an AdminRole
     *
     * @param role
     *            the role to copy, may be null
     * @return the copy, or null
     */
    private static AdminRole toAdminRole( RBACRole role )
    {
        if ( role == null )
        {
            return null;
        }

        AdminRole adminRole = new AdminRole( );
        adminRole.setKey( role.getKey( ) );
        adminRole.setDescription( role.getDescription( ) );

        return adminRole;
    }
}
