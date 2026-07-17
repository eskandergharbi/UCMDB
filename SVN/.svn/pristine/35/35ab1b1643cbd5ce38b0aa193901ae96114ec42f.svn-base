package com.nettom.ace.ucmdb.user.service.rest;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.mobinets.nep.client.app.ExceptionsUtil;
import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.ua.api.UAServiceRmi;
import com.mobinets.toolbox.ua.ActionEnum;
import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.Image;
import com.mobinets.toolbox.ua.InterceptionCache;
import com.mobinets.toolbox.ua.LoggedInUserInfo;
import com.mobinets.toolbox.ua.ModuleAccessEnum;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.ReconnectResult;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserAdditionalInfoField;
import com.mobinets.toolbox.ua.UserEvent;
import com.mobinets.toolbox.ua.UserMembership;
import com.mobinets.toolbox.ua.UserPermissionCache;
import com.mobinets.toolbox.ua.UserTypeEnum;
import com.nettom.ace.ucmdb.user.service.rest.dto.LoginDtoRequest;
import com.nettom.ace.ucmdb.user.service.rest.dto.PasswordUpdateDto;

/**
 * @author chammoud
 *
 */

@Service
public class UAServiceRestClient implements UAServiceRmi, HasLogger {
	
	@Value("${ua.api.rest.base.url}")
	private String uaRestBaseUrl;
	static {
		SecurityContextHolder.setStrategyName(SecurityContextHolder.MODE_INHERITABLETHREADLOCAL);

	}
	public UAServiceRestClient() {}
	
	public UAServiceRestClient(String uaRestBaseUrl) {
		this.uaRestBaseUrl = uaRestBaseUrl;
	}
	
	public void setUaRestBaseUrl(String uaRestBaseUrl) {
		this.uaRestBaseUrl=uaRestBaseUrl;
	}

	@Override
	public LoggedInUserInfo login(String username, String password, ModuleEnum module) {
		LoggedInUserInfo userInfo = null;
		try {
			URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl).path("/login").build().toUri();
			getLogger().info(">>>>>>> Calling login endpoint: {}", uri);

			LoginDtoRequest request = new LoginDtoRequest();
			request.setUsername(username);
			request.setPassword(password);
			request.setModule(module);

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);

			HttpEntity<LoginDtoRequest> entity = new HttpEntity<>(request, headers);

			RestTemplate restTemplate = new RestTemplate();
			
			ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.POST, entity, String.class);

			if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
				String responseBody = response.getBody();
				JSONObject jsonResponse = new JSONObject(responseBody);
				userInfo = LoggedInUserInfo.fromJson(jsonResponse);
				getLogger().info(">>>>>>> Successfully logged in user: {}", username);
				return userInfo;
			} else if (response.getStatusCode() == HttpStatus.UNAUTHORIZED) {
				getLogger().warn(">>>>>>> Unauthorized login attempt for username: {}", username);
				throw new Exception(">>>>>>> Unauthorized access");
			} else {
				getLogger().warn(">>>>>>> Failed to log in. Response status: {}", response.getStatusCodeValue());
				throw new Exception(">>>>>>> Non-successful response: " + response.getStatusCode());
			}
		} catch (Exception e) {
			StringWriter sw = new StringWriter();
			e.printStackTrace(new PrintWriter(sw));
			getLogger().debug(">>>>>>> Exception trace: " + sw.toString());
		}
		return null;
	}
	
	@Override
	public void logout(String username) {
		getLogger().debug(">>>>>>> Logout Request will be initilized!");

		try {
			RestTemplate restTemplate = new RestTemplate();
			URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
					.path("/logout").queryParam("username", username)
					.build().toUri();

			getLogger().debug(">>>>>>> Calling get logout Processes: " + uri);

			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);
			System.out.println(response);

			if (response.getStatusCode().is2xxSuccessful()) {
				getLogger().debug(">>>>>>> Logout successful ");
			}

		} catch (Exception e) {
			getLogger().error(">>>>>>> Error while trying to get logout Processes " + e.getMessage());
		}
	}

	@Override
	public void silentLogout(String username) {
		getLogger().debug(">>>>>>> silentLogout Request will be initilized!");

		try {
			RestTemplate restTemplate = new RestTemplate();
			URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
					.path("/silentLogout").queryParam("username", username)
					.build().toUri();

			getLogger().debug(">>>>>>> Calling silentLogout Processes: " + uri);

			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);

			if (response.getStatusCode().is2xxSuccessful()) {
				getLogger().debug(">>>>>>> Silent Logout successful for: "+ username);
			}

		} catch (Exception e) {
			getLogger().error(">>>>>>> Error while trying to silentLogout " + e.getMessage());
		}

	}

	@Override
	public void synchroniseUser(String username) {
		getLogger().debug(">>>>>>> synchroniseUser Request will be initilized!");

		try {
			RestTemplate restTemplate = new RestTemplate();
			URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
					.path("/synchroniseUser").queryParam("username", username)
					.build().toUri();

			getLogger().debug(">>>>>>> Calling synchroniseUser Processes RestApi-Client: " + uri);

			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);

			if (response.getStatusCode().is2xxSuccessful()) {
				getLogger().debug(">>>>>>> synchroniseUser successful for: "+ username);
			}

		} catch (Exception e) {
			getLogger().error(">>>>>>> Error while trying to synchroniseUser: " + username + e.getMessage());
		}

	}

	@Override
	public ReconnectResult reconnect(LoggedInUserInfo loggedInUser) {
		getLogger().debug(">>>>>>> reconnectUser Request will be initialized!");

		try {
			RestTemplate restTemplate = new RestTemplate();
			URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl).path("/reconnect").build().toUri();

			getLogger().debug("Calling reconnect User : " + uri);

			HttpHeaders headers = new HttpHeaders();
			headers.set("Content-Type", "application/json");
			HttpEntity<LoggedInUserInfo> request = new HttpEntity<>(loggedInUser, headers);

			ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.POST, request, String.class);

			if (response.getStatusCode().is2xxSuccessful()) {
				getLogger().debug(">>>>>>> reconnectUser successful for: " + loggedInUser.getUser().getName());
				return ReconnectResult.valueOf(response.getBody());
			} else {
				getLogger().error(">>>>>>> reconnectUser failed for: " + loggedInUser.getUser().getName() + " with response: " + response.getBody());
			}

		} catch (Exception e) {
			getLogger().error(">>>>>>> Error while trying to reconnectUser: " + loggedInUser.getUser().getName() + " "
					+ e.getMessage());
		}
		return ReconnectResult.RECONNECT_FAILURE;
	}

	@Override
	public Set<ActionEnum> getMaybeAllowedToDos(String username, ModuleEnum module) {
	    Set<ActionEnum> actions = new HashSet<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/allowedToDos")
	                .queryParam("username", username)
	                .queryParam("module", module.name())
	                .build()
	                .toUri();

	        getLogger().debug(">>>>>>> Calling getMaybeAllowedToDos " + uri);

	        ResponseEntity<String> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                String.class
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            // Parse response JSON array to retrieve actions
	            JSONArray actionsJsonArray = new JSONArray(response.getBody());
	            for (int i = 0; i < actionsJsonArray.length(); i++) {
	                JSONObject actionJson = actionsJsonArray.getJSONObject(i);
	                ActionEnum action = ActionEnum.fromJson(actionJson);
	                actions.add(action);
	            }
	            getLogger().info(">>>>>>> Successfully retrieved {} actions for user: {} in module: {}", actions.size(), username);
	        } else {
	            getLogger().warn(">>>>>>> No actions found for user: {} in module: {}", username, module);
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling getMaybeAllowedToDos for user: {} and module: {}", username, module);
	    }
	    return actions;
	}


	@Override
	public ModuleAccessEnum getUserRoleForModule(String username, ModuleEnum module) {
		getLogger().info(">>>>>>> getUserRoleForModule Request will be initialized!");

		ModuleAccessEnum role = null;
		try {
			RestTemplate restTemplate = new RestTemplate();
			URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
					.path("/userRole")
					.queryParam("username", username)
					.queryParam("module", module.name())
					.build().toUri();

			getLogger().info(">>>>>>> Calling getUserRoleForModule " + module.name() + " RestApi-Client: " + uri);

			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);

			if (response.getStatusCode().is2xxSuccessful()) {
				String enumStr = response.getBody();
				role = ModuleAccessEnum.fromString(enumStr);
				getLogger().info(">>>>>>> Successfully fetched the user role for the module !");
				return role;
			}
		} catch (Exception e) {
			getLogger().error(">>>>>>> Error while trying to getUserRoleForModule" + e.getMessage());
		}
		return role;
	}

	@Override
	public void createUserEvent(UserEvent userEvent) {
		getLogger().info(">>>>>>> START EXECUTING createUserEvent for userEvent ID: {}", userEvent.getId());

		try {
			URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl).path("/userEvent").build().toUri();

			getLogger().info(">>>>>>> Calling createUserEvent endpoint: {}", uri);

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);

			HttpEntity<UserEvent> entity = new HttpEntity<>(userEvent, headers);
			RestTemplate restTemplate = new RestTemplate();
			ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.POST, entity, String.class);

			if (response.getStatusCode().is2xxSuccessful()) {
				getLogger().info(">>>>>>> Successfully created the userEvent with ID: {}", userEvent.getId());
			} else {
				getLogger().warn(">>>>>>> Failed to create the userEvent. Response status: {}", response.getStatusCodeValue());
			}
		} catch (Exception e) {
			getLogger().error(">>>>>>> Error while calling createUserEvent endpoint for userEvent ID: {}", userEvent.getId());
			getLogger().error(">>>>>>> Exception trace: ", e);
		}
	}

	@Override
	public Set<String> getAllUsernames() {
	    Set<String> usernames = new HashSet<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/usernames")
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling getAllUsername , uri = {}",uri);

	        ResponseEntity<String[]> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                String[].class
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            // Convert response array to Set
	            usernames = new HashSet<>(Arrays.asList(response.getBody()));
	            getLogger().info(">>>>>>> Successfully retrieved {} usernames", usernames.size());
	        } else {
	            getLogger().warn(">>>>>>> No usernames found or response is empty");
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling getAllUsernames", e);
	    }
	    return usernames;
	}


	@Override
	public Set<String> getUserNamesByType(UserTypeEnum userTypeEnum) {
	    Set<String> usernamesByType = new HashSet<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/usernamesByType")
	                .queryParam("userTypeEnum", userTypeEnum.name())
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling getUserNamesByType with userTypeEnum: {} , uri = {}", userTypeEnum,uri);

	        ResponseEntity<String[]> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                String[].class
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            // Convert the array to a Set
	            usernamesByType = new HashSet<>(Arrays.asList(response.getBody()));
	            getLogger().info(">>>>>>> Successfully retrieved {} usernames for type: {}", usernamesByType.size(), userTypeEnum);
	        } else {
	            getLogger().warn(">>>>>>> No usernames found for user type: {} or response is empty", userTypeEnum);
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling getUserNamesByType for user type: {}", userTypeEnum, e);
	    }
	    return usernamesByType;
	}


	@Override
	public InterceptionCache getInterceptionCache(String clientSystemName) {
	    InterceptionCache interceptionCache = null;
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/interceptionCache")
	                .queryParam("clientSystemName", clientSystemName)
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling getInterceptionCache with clientSystemName: {} , uri = {}", clientSystemName,uri);

	        ResponseEntity<InterceptionCache> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                InterceptionCache.class
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            interceptionCache = response.getBody();
	            getLogger().info(">>>>>>> Successfully retrieved interception cache for client system: {}", clientSystemName);
	        } else {
	            getLogger().warn(">>>>>>> Failed to retrieve interception cache for client system: {}", clientSystemName);
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling getInterceptionCache for client system: {}", clientSystemName, e);
	    }
	    return interceptionCache;
	}


	@Override
	public void updatePassword(String username, String newPassword) {
	    try {
	        RestTemplate restTemplate = new RestTemplate();
	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/updatePassword")
	                .build()
	                .toUri();

	        PasswordUpdateDto request = new PasswordUpdateDto(username, newPassword);
	        getLogger().info(">>>>>>> Calling updatePassword endpoint for username: {} , uri = {}", username,uri);

	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_JSON);

	        HttpEntity<PasswordUpdateDto> entity = new HttpEntity<>(request, headers);

	        ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.POST, entity, String.class);

	        if (response.getStatusCode().is2xxSuccessful()) {
	            getLogger().info(">>>>>>> Password updated successfully for user: {}", username);
	        } else {
	            getLogger().warn(">>>>>>> Failed to update password for user: {}. Response status: {}", 
	                              username, response.getStatusCodeValue());
	            throw new Exception(">>>>>>> Failed to update password: " + response.getStatusCode());
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error updating password for user: {}", username, e);
	    }
	}


	@Override
	public Date getServerDate() {
	    Date serverDate = null;
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/serverDate")
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling getServerDate ,uri = {}",uri);

	        ResponseEntity<Date> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                Date.class
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            serverDate = response.getBody();
	            getLogger().info(">>>>>>> Successfully retrieved server date: {}", serverDate);
	        } else {
	            getLogger().warn(">>>>>>> Failed to retrieve server date. Response status: {}", response.getStatusCodeValue());
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling getServerDate", e);
	    }
	    return serverDate;
	}


	@Override
	public User getUserByUsername(String username) {
		getLogger().info(">>>>>>> getUserByUsername Request will be initialized!");

		User user = null;
		try {
			URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl).path("/user/" + username).build().toUri();

			getLogger().info(">>>>>>> Calling getUserByUsername for:" + username + " RestApi-Client: " + uri);
	        RestTemplate restTemplate = new RestTemplate();			
			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);

			if (response.getStatusCode().is2xxSuccessful()) {

				getLogger().info(">>>>>>> The response recived have the following status: " + response.getStatusCodeValue());

				String result =  response.getBody();
				JSONObject res = new JSONObject(result);
				user = User.fromJson(res);

				if (user != null) {
					getLogger().info(">>>>>>> The getUserByUsername Object of: " + user.getName() + " is ready!");
					return user;
				}
				getLogger().error(">>>>>>> The user Object is null");
				return user;

			}
		} catch (Exception e) {
			getLogger().error(">>>>>>> Error while trying to getUserByUsername RestApi-Client\n" + e.getMessage());
		}
		return user;
	}

	@Override
	public List<Group> getAllFMGroups() {
	    List<Group> groups = new ArrayList<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();
	        
	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/allFmGroups")
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling getAllFMGroups..., uri {} ",uri);

	        ResponseEntity<List<Group>> response = restTemplate.exchange(uri, HttpMethod.GET, null, new ParameterizedTypeReference<List<Group>>() {});

	        if (response.getStatusCode().is2xxSuccessful()) {
	            groups = response.getBody();
	            if (groups != null && !groups.isEmpty()) {
	            	getLogger().info(">>>>>>> Successfully retrieved {} groups", groups.size());
	            } else {
	            	getLogger().warn(">>>>>>> No groups found.");
	            }
	        } else {
	        	getLogger().warn(">>>>>>> Failed to retrieve groups. Response status: {}", response.getStatusCodeValue());
	        }
	    } catch (Exception e) {
	    	getLogger().error(">>>>>>> Error while calling getAllFMGroups", e);
	    }
	    return groups;
	}


	@Override
	public List<User> getAllFMUsers() {
	    List<User> users = new ArrayList<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/fm_users")
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling getAllFMUsers..., uri {} ",uri);

	        ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                new ParameterizedTypeReference<List<Map<String, Object>>>() {}
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            List<Map<String, Object>> responseBody = response.getBody();
	            for (Map<String, Object> userMap : responseBody) {
	                // Convert each map entry to JSONObject, then to User
	                JSONObject userJson = new JSONObject(userMap);
	                users.add(User.fromJson(userJson));
	            }
	            getLogger().info(">>>>>>> Successfully retrieved {} users.", users.size());
	        } else {
	            getLogger().warn(">>>>>>> No users found or response body is empty.");
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling getAllFMUsers", e);
	    }
	    return users;
	}



	@Override
	public List<Group> getGroupsByUser(String userId) {
		getLogger().info(">>>>>>> START EXECUTING getGroupsByUser for userId: {}", userId);

		try {
			URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl).path("/groups").queryParam("userId", userId)
					.build().toUri();

			getLogger().info(">>>>>>> Calling getGroupsByUser endpoint: {}", uri);

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);

			HttpEntity<Void> entity = new HttpEntity<>(headers);
			RestTemplate restTemplate = new RestTemplate();
			ResponseEntity<Group[]> response = restTemplate.exchange(uri, HttpMethod.GET, entity, Group[].class);

			if (response.getStatusCode().is2xxSuccessful()) {
				List<Group> groups = Arrays.asList(response.getBody());
				getLogger().info(">>>>>>> Successfully retrieved {} groups for userId: {}", groups.size(), userId);
				return groups;
			} else {
				getLogger().warn(">>>>>>> Failed to retrieve groups for userId: {}. Response status: {}", userId,
						response.getStatusCodeValue());
			}
		} catch (Exception e) {
			getLogger().error(">>>>>>> Error while calling getGroupsByUser endpoint for userId: {}", userId);
			getLogger().error(">>>>>>> Exception trace: ", e);
		}
		return Collections.emptyList();
	}

	@Override
	public List<User> getUsersByGroup(String groupID) {
	    List<User> users = new ArrayList<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/users/groups")
	                .queryParam("groupID", groupID)
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling getUsersByGroup with groupID: {} , uri = {}", groupID,uri);

	        ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                new ParameterizedTypeReference<List<Map<String, Object>>>() {}
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            List<Map<String, Object>> responseBody = response.getBody();
	            for (Map<String, Object> userMap : responseBody) {
	                // Convert each map entry to JSONObject, then to User
	                JSONObject userJson = new JSONObject(userMap);
	                users.add(User.fromJson(userJson));
	            }
	            getLogger().info(">>>>>>> Successfully retrieved {} users for group ID: {}", users.size(), groupID);
	        } else {
	            getLogger().warn(">>>>>>> No users found for group ID: {}", groupID);
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling getUsersByGroup for group ID: {}", groupID, e);
	    }
	    return users;
	}


	@Override
	public List<User> getUsersByGroupName(String groupName) {
	    List<User> usersByGroup = new ArrayList<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/users/groups")
	                .queryParam("groupName", groupName)
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling getUsersByGroupName with groupName: {} , uri = {}", groupName,uri);

	        ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                new ParameterizedTypeReference<List<Map<String, Object>>>() {}
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            List<Map<String, Object>> responseBody = response.getBody();
	            for (Map<String, Object> userMap : responseBody) {
	                // Convert each map entry to JSONObject, then to User
	                JSONObject userJson = new JSONObject(userMap);
	                usersByGroup.add(User.fromJson(userJson));
	            }
	            getLogger().info(">>>>>>> Successfully retrieved {} users for group: {}", usersByGroup.size(), groupName);
	        } else {
	            getLogger().warn(">>>>>>> No users found for groupName: {}", groupName);
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling getUsersByGroupName with groupName: {}", groupName, e);
	    }
	    return usersByGroup;
	}


	@Override
	public Group getGroupByName(String groupName) {
	    Group group = null;
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/group")
	                .queryParam("groupName", groupName)
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling getGroupByName with groupName: {} , uri = {}", groupName,uri);

	        ResponseEntity<Group> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                Group.class
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            group = response.getBody();
	            getLogger().info(">>>>>>> Successfully retrieved group with name: {}", groupName);
	        } else {
	            getLogger().warn(">>>>>>> No group found for name: {}", groupName);
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling getGroupByName for groupName: {}", groupName, e);
	    }
	    return group;
	}


	@Override
	public List<UserAdditionalInfoField> getAllAdditionalInfoFields() {
	    List<UserAdditionalInfoField> result = null;
	    try {
	        RestTemplate restTemplate = new RestTemplate();
	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                                      .path("/additionalInfoFields")
	                                      .build()
	                                      .toUri();
	        
	        getLogger().info(">>>>>>> Fetching all additional info fields from endpoint: {}", uri);

	        ResponseEntity<List<UserAdditionalInfoField>> response = restTemplate.exchange(
	            uri, HttpMethod.GET, null, new ParameterizedTypeReference<List<UserAdditionalInfoField>>() {}
	        );

	        getLogger().debug(">>>>>>> Received response from additional info fields endpoint: {}", response);

	        if (response.getStatusCode().is2xxSuccessful()) {
	            result = response.getBody();
	            getLogger().info(">>>>>>> Successfully retrieved {} additional info fields.", (result != null ? result.size() : 0));
	            return result;
	        } else {
	            getLogger().warn(">>>>>>> Failed to retrieve additional info fields. Response status: {}", response.getStatusCodeValue());
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Exception occurred while fetching additional info fields: {}", e.getMessage(), e);
	    }
	    return null;
	}

	@Override
	public UserPermissionCache getUserPermissionCache(User user) {
		getLogger().info(">>>>>>> getUserPermissionCache Request will be initialized!");

		UserPermissionCache userPermissionCache = null;
		try {
			RestTemplate restTemplate = new RestTemplate();
			URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
					.path("/userPermissionCache")
					.queryParam("username", user.getName())
					.build().toUri();

			getLogger().info(">>>>>>> Calling getUserPermissionCache : " + uri);

			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);

			if (response.getStatusCode().is2xxSuccessful()) {

				getLogger().info(">>>>>>> The response recived have the following status: " + response.getStatusCodeValue());

				String result = response.getBody();
				JSONObject jsonObject = new JSONObject(result);
				userPermissionCache = UserPermissionCache.fromJson(jsonObject);
				
				if (userPermissionCache != null) {
					getLogger().info(">>>>>>> The userPermissionCache Object of: " + userPermissionCache.getUser().getName() + " is ready!");
					return userPermissionCache;
				}

				getLogger().error(">>>>>>> The userPermissionCache Object is null");
			}
		} catch (Exception e) {
			getLogger().error(">>>>>>> Error while trying to getUserPermissionCache RestApi-Client\n" + e.getMessage());
		}
		return userPermissionCache;
	}

	@Override
	public List<UserMembership> getUsersMembershipsByModule(ModuleEnum moduleEnum) {
	    List<UserMembership> userMemberships = new ArrayList<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/userMemberships")
	                .queryParam("moduleEnum", moduleEnum.name())
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling getUsersMembershipsByModule with moduleEnum: {} , uri = {}", moduleEnum.name(),uri);

	        ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                new ParameterizedTypeReference<List<Map<String, Object>>>() {}
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            List<Map<String, Object>> responseBody = response.getBody();
	            for (Map<String, Object> membershipMap : responseBody) {
	                // Convert each map entry to JSONObject, then to UserMembership
	                JSONObject membershipJson = new JSONObject(membershipMap);
	                userMemberships.add(UserMembership.fromJson(membershipJson));
	            }
	            getLogger().info(">>>>>>> Successfully retrieved {} user memberships for module: {}", userMemberships.size(), moduleEnum.name());
	        } else {
	            getLogger().warn(">>>>>>> No user memberships found for moduleEnum: {}", moduleEnum.name());
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling getUsersMembershipsByModule with moduleEnum: {}", moduleEnum.name(), e);
	    }
	    return userMemberships;
	}


	@Override
	public List<UserMembership> getUsersMembershipsByModuleAndGroups(ModuleEnum moduleEnum, Set<String> groupIds) {
	    List<UserMembership> userMemberships = new ArrayList<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/userMemberships/groups")
	                .queryParam("moduleEnum", moduleEnum.name())
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>>Calling getUsersMembershipsByModuleAndGroups with uri = {}", uri);

	        HttpEntity<Set<String>> requestEntity = new HttpEntity<>(groupIds);

	        ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                requestEntity,
	                new ParameterizedTypeReference<List<Map<String, Object>>>() {}
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            List<Map<String, Object>> responseBody = response.getBody();
	            for (Map<String, Object> membershipMap : responseBody) {
	                // Convert each map entry to JSONObject, then to UserMembership
	                JSONObject membershipJson = new JSONObject(membershipMap);
	                userMemberships.add(UserMembership.fromJson(membershipJson));
	            }
	            getLogger().info(">>>>>>> Successfully retrieved {} user memberships for module: {} and groupIds: {}", userMemberships.size(), moduleEnum.name());
	        } else {
	            getLogger().warn(">>>>>>> No user memberships found for moduleEnum: {} and groupIds: {}", moduleEnum.name(), groupIds);
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling getUsersMembershipsByModuleAndGroups with moduleEnum: {} and groupIds: {}", moduleEnum.name(), groupIds);
	    }
	    return userMemberships;
	}


	@Override
	public boolean isEldapEnabled() {
	    boolean isEnabled = false;
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/isEldapEnabled")
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling isEldapEnabled , uri = {}",uri);

	        ResponseEntity<Boolean> response = restTemplate.getForEntity(uri,Boolean.class);

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            isEnabled = response.getBody();
	            getLogger().info(">>>>>>> The isEldapEnabled response is {} and ready to return to the client side...", isEnabled);
	        } else {
	            getLogger().warn(">>>>>>> Failed to determine Eldap status. Response status: {}", response.getStatusCodeValue());
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling isEldapEnabled", e);
	    }
	    return isEnabled;
	}


	@Override
	public Collection<String> getConnectedUsers() {
	    Collection<String> connectedUsers = new ArrayList<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/connectedUsers")
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling getConnectedUsers , uri = {}",uri);

	        ResponseEntity<List<String>> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                new ParameterizedTypeReference<List<String>>() {}
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            connectedUsers = response.getBody();
	            getLogger().info(">>>>>>> The getConnectedUsers response is ready to return to the client side...");
	            getLogger().info(">>>>>>> {} users found", connectedUsers.size());
	        } else {
	            getLogger().warn(">>>>>>> No connected users found. Response status: {}", response.getStatusCodeValue());
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling getConnectedUsers", e);
	    }
	    return connectedUsers;
	}


	@Override
	public void killSession(String userName) {
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/killSession")
	                .queryParam("userName", userName)
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling killSession for user: {} , uri = {}", userName,uri);

	        ResponseEntity<Void> response = restTemplate.exchange(
	                uri,
	                HttpMethod.DELETE,
	                null,
	                Void.class
	        );

	        if (response.getStatusCode().is2xxSuccessful()) {
	            getLogger().info(">>>>>>> The killSession request for user: {} has been done successfully.", userName);
	        } else {
	            getLogger().warn(">>>>>>> Failed to kill session for user: {}. Response status: {}", userName, response.getStatusCodeValue());
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling killSession for user: " + userName, e);
	    }
	}


	@Override
	public boolean isActionAllowed(String userName, ActionEnum action) {
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/isActionAllowed")
	                .queryParam("userName", userName)
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling isActionAllowed for user: {} and action: {}", userName, action.getActionName());
	        getLogger().info(">>>>>>>uri = {}",uri);
	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_JSON);
	        HttpEntity<ActionEnum> requestEntity = new HttpEntity<>(action, headers);

	        ResponseEntity<Boolean> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                requestEntity,
	                Boolean.class
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            boolean isActionAllowed = response.getBody();
	            if (isActionAllowed) {
	                getLogger().info(">>>>>>> The action {} for user {} is allowed.", action.getActionName(), userName);
	            } else {
	                getLogger().info(">>>>>>> The action {} for user {} is not allowed.", action.getActionName(), userName);
	            }
	            return isActionAllowed;
	        } else {
	            getLogger().warn(">>>>>>> Failed to check action allowance for user: {}. Response status: {}", userName, response.getStatusCodeValue());
	            return false;
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling isActionAllowed for user: " + userName + " and action: " + action.getActionName(), e);
	        return false;
	    }
	}


	@Override
	public LoggedInUserInfo gatewayLogin(String userName, String password, ModuleEnum module) {
	    LoggedInUserInfo userInfo = null;
	    try {
	        getLogger().info(">>>>>>> Initiating gateway login for user: {} in module: {}", userName, module);

	        userInfo = login(userName, password, module);

	        if (userInfo != null) {
	            getLogger().info(">>>>>>> Gateway login successful for user: {} in module: {}", userName, module);
	        } else {
	            getLogger().warn(">>>>>>> Gateway login returned null for user: {} in module: {}", userName, module);
	        }

	        return userInfo;
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Exception occurred during gateway login for user '{}': {}", userName, e.getMessage());
	    }
	    return null;
	}


	@Override
	public List<Group> gatewayGetGroupsByModule(ModuleEnum moduleEnum) {
		getLogger().info(">>>>>>> START EXECUTING getGroupsByModule for module: {}", moduleEnum);

		try {
			URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl).path("/gateway/groupsByModule")
					.queryParam("moduleEnum", moduleEnum.name()).build().toUri();

			getLogger().info(">>>>>>> Calling getGroupsByModule endpoint: {}", uri);
			RestTemplate restTemplate = new RestTemplate();
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);

			HttpEntity<Void> entity = new HttpEntity<>(headers);

			ResponseEntity<Group[]> response = restTemplate.exchange(uri, HttpMethod.GET, entity, Group[].class);

			if (response.getStatusCode().is2xxSuccessful()) {
				List<Group> groups = Arrays.asList(response.getBody());
				getLogger().info(">>>>>>> Successfully retrieved {} groups for module: {}", groups.size(), moduleEnum);
				return groups;
			} else {
				getLogger().warn(">>>>>>> Failed to retrieve groups for module: {}. Response status: {}", moduleEnum,
						response.getStatusCodeValue());
			}
		} catch (Exception e) {
			getLogger().error(">>>>>>> Error while calling getGroupsByModule endpoint for module: {}", moduleEnum);
			getLogger().error(">>>>>>> Exception trace: ", e);
		}
		return Collections.emptyList();
	}
	

	@Override
	public List<Group> gatewayGetReportingGroups(Group group) {
	    List<Group> resultGroups = new ArrayList<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();
	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/gateway/reportingGroups")
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling gatewayGetReportingGroups endpoint for group: {}", group.getName());
	        getLogger().info(">>>>>>> uri = {}",uri);
	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_JSON);

	        HttpEntity<Group> entity = new HttpEntity<>(group, headers);

	        ResponseEntity<Group[]> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                entity,
	                Group[].class
	        );

	        if (response.getStatusCode().is2xxSuccessful()) {
	            Group[] groupsArray = response.getBody();
	            if (groupsArray != null && groupsArray.length > 0) {
	                resultGroups = Arrays.asList(groupsArray);
	                getLogger().info(">>>>>>> Successfully retrieved {} reporting groups.", resultGroups.size());
	            } else {
	                getLogger().warn(">>>>>>> Received empty list of reporting groups for group: {}", group.getName());
	            }
	        } else {
	            getLogger().warn(">>>>>>> Failed to retrieve reporting groups. Response status: {}",
	                             response.getStatusCodeValue());
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling gatewayGetReportingGroups endpoint for group: {}", group.getName(), e);
	    }
	    return resultGroups;
	}


	@Override
	public List<Group> gatewayGetGroupsAssignedToUser(String userId) {
		getLogger().info(">>>>>>> START EXECUTING getGroupsByUser for userId: {}", userId);

		try {
			URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl).path("/gateway/groupsAssignedToUser").queryParam("userId", userId)
					.build().toUri();
			RestTemplate restTemplate = new RestTemplate();
			getLogger().info(">>>>>>> Calling getGroupsByUser endpoint: {}", uri);

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);

			HttpEntity<Void> entity = new HttpEntity<>(headers);

			ResponseEntity<Group[]> response = restTemplate.exchange(uri, HttpMethod.GET, entity, Group[].class);

			if (response.getStatusCode().is2xxSuccessful()) {
				List<Group> groups = Arrays.asList(response.getBody());
				getLogger().info(">>>>>>> Successfully retrieved {} groups for userId: {}", groups.size(), userId);
				return groups;
			} else {
				getLogger().warn(">>>>>>> Failed to retrieve groups for userId: {}. Response status: {}", userId,
						response.getStatusCodeValue());
			}
		} catch (Exception e) {
			getLogger().error(">>>>>>> Error while calling getGroupsByUser endpoint for userId: {}", userId);
			getLogger().error(">>>>>>> Exception trace: ", e);
		}
		return Collections.emptyList();
	}

	@Override
	public Group gatewayGetGroupByName(String groupName) {
	    Group resultGroup = null;
	    try {
	        RestTemplate restTemplate = new RestTemplate();
	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/gateway/groupByName")
	                .queryParam("groupName", groupName)
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling gatewayGetGroupByName endpoint for group name: {} , uri = {}", groupName,uri);

	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_JSON);

	        HttpEntity<Void> entity = new HttpEntity<>(headers);

	        ResponseEntity<Group> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                entity,
	                Group.class
	        );

	        if (response.getStatusCode().is2xxSuccessful()) {
	            resultGroup = response.getBody();
	            if (resultGroup != null) {
	                getLogger().info(">>>>>>> Successfully retrieved group for group name: {}", groupName);
	            } else {
	                getLogger().warn(">>>>>>> Received null response for group name: {}", groupName);
	            }
	        } else {
	            getLogger().warn(">>>>>>> Failed to retrieve group for group name: {}. Response status: {}",
	                             groupName, response.getStatusCodeValue());
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling gatewayGetGroupByName endpoint for group name: {}", groupName, e);
	    }
	    return resultGroup;
	}


	@Override
	public List<User> gatewayGetUsersMemberOfGroup(String groupId) {
	    List<User> usersList = new ArrayList<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();
	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/gateway/usersMemberOfGroup")
	                .queryParam("groupId", groupId)
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling gatewayGetUsersMemberOfGroup endpoint for group ID: {}, uri = {}", groupId,uri);

	        ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                new ParameterizedTypeReference<List<Map<String, Object>>>() {}
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            List<Map<String, Object>> responseBody = response.getBody();
	            for (Map<String, Object> userMap : responseBody) {
	                // Convert each map entry to JSONObject, then to User
	                JSONObject userJson = new JSONObject(userMap);
	                usersList.add(User.fromJson(userJson));
	            }
	            getLogger().info(">>>>>>> Successfully retrieved {} users for group ID: {}", usersList.size(), groupId);
	        } else {
	            getLogger().warn(">>>>>>> Failed to retrieve users for group ID: {}. Response status: {}",
	                             groupId, response.getStatusCodeValue());
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling gatewayGetUsersMemberOfGroup endpoint for group ID: {}", groupId, e);
	    }
	    return usersList;
	}



	@Override
	public List<User> gatewayGetUsersMemberOfGroup(String groupId, Boolean withReportedTo) {
	    List<User> usersList = new ArrayList<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();
	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/gateway/usersMemberOfGroupWithReportedTo")
	                .queryParam("groupId", groupId)
	                .queryParam("withReportedTo", withReportedTo)
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling gatewayGetUsersMemberOfGroup endpoint for group ID: {} with withReportedTo: {}", groupId, withReportedTo);
	        getLogger().info(">>>>>>> uri = {}",uri);
	        ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                new ParameterizedTypeReference<List<Map<String, Object>>>() {}
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            List<Map<String, Object>> responseBody = response.getBody();
	            for (Map<String, Object> userMap : responseBody) {
	                // Convert each map entry to JSONObject, then to User
	                JSONObject userJson = new JSONObject(userMap);
	                usersList.add(User.fromJson(userJson));
	            }
	            getLogger().info(">>>>>>> Successfully retrieved {} users for group ID: {}", usersList.size(), groupId);
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling gatewayGetUsersMemberOfGroup endpoint for group ID: {} with withReportedTo: {}", groupId, withReportedTo);
	    }
	    return usersList;
	}


	@Override
	public List<User> gatewayGetUsersMemberOfGroup(List<String> groupList, Boolean withReportedTo) {
		List<User> usersList = new ArrayList<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();
	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/gateway/usersMemberOfMultipleGroups")
	                .queryParam("withReportedTo", withReportedTo)
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling gatewayGetUsersMemberOfMultipleGroups endpoint for group list with withReportedTo: {}", withReportedTo);

	        ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                new ParameterizedTypeReference<List<Map<String, Object>>>() {}
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            List<Map<String, Object>> responseBody = response.getBody();
	            for (Map<String, Object> userMap : responseBody) {
	                // Convert each map entry to JSONObject, then to User
	                JSONObject userJson = new JSONObject(userMap);
	                usersList.add(User.fromJson(userJson));
	            }
	            getLogger().info(">>>>>>> Successfully retrieved {} users", usersList.size());
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling gatewayGetUsersMemberOfMultipleGroups endpoint with withReportedTo: {}", withReportedTo, e);
	    }
	    return usersList;
	}

	@Override
	public List<User> gatewayGetUsersByModule(ModuleEnum moduleEnum) {
	    List<User> usersList = new ArrayList<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();
	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/gateway/usersByModule")
	                .queryParam("moduleEnum", moduleEnum.name())
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling gatewayGetUsersByModule endpoint with moduleEnum: {} , uri = {}", moduleEnum,uri);

	        ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                new ParameterizedTypeReference<List<Map<String, Object>>>() {}
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            List<Map<String, Object>> responseBody = response.getBody();
	            for (Map<String, Object> userMap : responseBody) {
	                // Convert each map entry to JSONObject, then to User
	                JSONObject userJson = new JSONObject(userMap);
	                usersList.add(User.fromJson(userJson));
	            }
	            getLogger().info(">>>>>>> Successfully retrieved {} users", usersList.size());
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling gatewayGetUsersByModule endpoint with moduleEnum: {}", moduleEnum, e);
	    }
	    return usersList;
	}

	@Override
	public User gatewayGetUserById(String userId) {
	    User user = null;
	    try {
	        RestTemplate restTemplate = new RestTemplate();
	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/gateway/userById")
	                .queryParam("userId", userId)
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling gatewayGetUserById endpoint with userId: {} , uri = {}", userId,uri);

			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);

			if (response.getStatusCode().is2xxSuccessful()) {

				getLogger().info(">>>>>>> The response recived have the following status: " + response.getStatusCodeValue());
				String result =  response.getBody();
				JSONObject res = new JSONObject(result);
				user = User.fromJson(res);
				
				if (user != null) {
					getLogger().info(">>>>>>> The getUserByUsername Object of: " + user.getName() + " is ready!");
					return user;
				}}
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling gatewayGetUserById endpoint with userId: {}", userId, e);
	    }
	    return user;
	}

	@Override
	public User gatewayGetUserByName(String userName) {
	    User result = null;
	    try {
	        getLogger().info(">>>>>>> Initiating retrieval of user by username: {} for gateway =", userName);

	        result = getUserByUsername(userName);

	        if (result != null) {
	            getLogger().info(">>>>>>> Successfully retrieved user details for username: {}", userName);
	        } else {
	            getLogger().warn(">>>>>>> No user found with username: {}", userName);
	        }

	        return result;
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error occurred while retrieving user by name '{}': {}", userName, e.getMessage());
	    }
	    return result;
	}

	@Override
    public UserPermissionCache gatewayGetUserPermissionCache(User user) {
        getLogger().info(">>>>>>> START EXECUTING gatewayGetUserPermissionCache for user: {}", user.getName());
        UserPermissionCache result = null;
        try {
        	result = getUserPermissionCache(user);
        	return result;
        } catch (Exception e) {
            getLogger().error(">>>>>>> Error while calling gatewayGetUserPermissionCache endpoint for user: {}", user.getName());
            getLogger().error(">>>>>>> Exception trace: ", e);
        }
        return null;
    }

	@Override
	public List<User> gatewayGetUsersByGroupName(String groupName) {
	    List<User> users = new ArrayList<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();
	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/gateway/usersByGroupName")
	                .queryParam("groupName", groupName)
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling gatewayGetUsersByGroupName endpoint {} ,  with groupName: {}",uri, groupName);

	        ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
	                uri,
	                HttpMethod.GET,
	                null,
	                new ParameterizedTypeReference<List<Map<String, Object>>>() {}
	        );

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            List<Map<String, Object>> responseBody = response.getBody();
	            for (Map<String, Object> userMap : responseBody) {
	                // Convert each map entry to JSONObject, then to User
	                JSONObject userJson = new JSONObject(userMap);
	                users.add(User.fromJson(userJson));
	            }
	            getLogger().info(">>>>>>> Successfully retrieved {} users", users.size());
	        } else {
	            getLogger().warn(">>>>>>> Failed to retrieve users for groupName: {}. Response status: {}", groupName, response.getStatusCodeValue());
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling gatewayGetUsersByGroupName endpoint with groupName: {}", groupName, e);
	    }
	    return users;
	}


	@Override
	public List<UserMembership> gatewayGetUsersMembershipsByModule(ModuleEnum moduleEnum) {
	    getLogger().info(">>>>>>> START EXECUTING gatewayGetUsersMembershipsByModule for moduleEnum: {}", moduleEnum);
	    List<UserMembership> userMemberships = new ArrayList<>();
	    RestTemplate restTemplate = new RestTemplate();

	    try {
	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/gateway/usersMembershipsByModule")
	                .queryParam("moduleEnum", moduleEnum.name())
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling gatewayGetUsersMembershipsByModule endpoint: {}", uri);
	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_JSON);
	        HttpEntity<Void> entity = new HttpEntity<>(headers);

	        ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
	                uri, 
	                HttpMethod.GET, 
	                entity, 
	                new ParameterizedTypeReference<List<Map<String, Object>>>() {});

	        if (response.getStatusCode().is2xxSuccessful()) {
	            List<Map<String, Object>> responseBody = response.getBody();
	            if (responseBody != null) {
	                for (Map<String, Object> membershipMap : responseBody) {
	                    JSONObject jsonMembership = new JSONObject(membershipMap);
	                    UserMembership userMembership = UserMembership.fromJson(jsonMembership);
	                    userMemberships.add(userMembership);
	                }
	            }
	            getLogger().info(">>>>>>> Successfully retrieved {} user memberships for moduleEnum: {}", userMemberships.size(), moduleEnum);
	            return userMemberships;
	        } else {
	            getLogger().warn(">>>>>>> Failed to retrieve user memberships for moduleEnum: {}. Response status: {}", moduleEnum, response.getStatusCodeValue());
	            throw new Exception(">>>>>>> Non-successful response: " + response.getStatusCode());
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling gatewayGetUsersMembershipsByModule endpoint for moduleEnum: {}", moduleEnum);
	        getLogger().error(">>>>>>> Exception trace: ", e);
	    }
	    return Collections.emptyList();
	}




	@Override
	public List<UserMembership> gatewayGetUsersMembershipsByModuleAndGroups(ModuleEnum moduleEnum, Set<String> groupIds) {
	    List<UserMembership> userMemberships = new ArrayList<>();
	    try {
	        RestTemplate restTemplate = new RestTemplate();
	        
	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/gateway/usersMembershipsByModuleAndGroups")
	                .queryParam("moduleEnum", moduleEnum)
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling gatewayGetUsersMembershipsByModuleAndGroups with moduleEnum: {} and groupIds: {}", moduleEnum, groupIds);
	        getLogger().info(">>>>>>> uri = {}",uri);;
	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_JSON);
	        HttpEntity<Set<String>> requestEntity = new HttpEntity<>(groupIds, headers);
	        
	        ResponseEntity<UserMembership> response = restTemplate.exchange(uri, HttpMethod.GET, requestEntity, UserMembership.class);

	        if (response.getStatusCode().is2xxSuccessful()) {
	        	userMemberships = Arrays.asList(response.getBody());
	        	return userMemberships;
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling gatewayGetUsersMembershipsByModuleAndGroups with moduleEnum: {} and groupIds: {}", moduleEnum, groupIds);
	    }
	    return userMemberships;
	}


	@Override
	public boolean getIsImageExist(String imageId) {
	    try {
	        RestTemplate restTemplate = new RestTemplate();

	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/isImageExist")
	                .queryParam("imageId", imageId)
	                .build()
	                .toUri();

	        getLogger().info(">>>>>>> Calling getIsImageExist with imageId: {} , uri = {}", imageId,uri);

	        ResponseEntity<Boolean> response = restTemplate.getForEntity(uri,Boolean.class);

	        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
	            boolean isImageExist = response.getBody();
	            if (isImageExist) {
	                getLogger().info(">>>>>>> The image with imageId {} exists.", imageId);
	            } else {
	                getLogger().info(">>>>>>> The image with imageId {} does not exist.", imageId);
	            }
	            return isImageExist;
	        } else {
	            getLogger().warn(">>>>>>> Failed to check image existence for imageId: {}. Response status: {}", imageId, response.getStatusCodeValue());
	            return false;
	        }
	    } catch (Exception e) {
	        getLogger().error(">>>>>>> Error while calling getIsImageExist for imageId: " + imageId, e);
	        return false;
	    }
	}


	public String uploadImage(Image image) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            
            getLogger().info(">>>>>>> Calling uploadImage API for image: " + image.getImageName());
            
	        URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
	                .path("/uploadImage")
	                .build()
	                .toUri();
	        getLogger().info(">>>>>>> uri = {}",uri);
            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();

            Resource imageResource = new ByteArrayResource(image.getImage()) {
                @Override
                public String getFilename() {
                    return image.getImageName();
                }
            };
            
            body.add("image", imageResource);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            HttpEntity<MultiValueMap<String, Object>> entity = new HttpEntity<>(body, headers);

            ResponseEntity<String> response = restTemplate.exchange(
                    uri,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                String imgResponse = response.getBody();
                if (imgResponse == null) {
                	getLogger().warn(">>>>>>> The uploadImage response is null.");
                } else {
                	getLogger().info(">>>>>>> The uploadImage response is: " + imgResponse);
                }
                return imgResponse;
            } else {
            	getLogger().warn(">>>>>>> Failed to upload image. Response status: " + response.getStatusCodeValue());
                return null;
            }

        } catch (Exception e) {
        	getLogger().error(">>>>>>> Error while calling uploadImage API: " + e.getMessage());
            return null;
        }
    }


	@Override
	public long ping() {
		long ping = 0;
		
		getLogger().info(">>>>>>> Ping Request will be initilized!");

		try {
			RestTemplate restTemplate = new RestTemplate();
			URI uri = UriComponentsBuilder.fromUriString(uaRestBaseUrl)
					.path("/ping")
					.build().toUri();

			getLogger().info(">>>>>>> Calling get logout Processes: " + uri);

			ResponseEntity<String> response = restTemplate.getForEntity(uri, String.class);

			if (response.getStatusCode().is2xxSuccessful()) {
				getLogger().info(">>>>>>> The ping is: ");
				return ping;
			}

		} catch (Exception e) {
			getLogger().error(">>>>>>> Error while trying to get ping Processes " + e.getMessage());
			getLogger().error(ExceptionsUtil.getSummaryTrace(e));
		}
		return ping;
	}

}

