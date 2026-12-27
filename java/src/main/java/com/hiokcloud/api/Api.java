// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;

/** Every API operation, grouped as the API groups them: {@code client.api().<group>().<operation>()}. */
public final class Api {
    private final AccessControlApi accessControl;
    private final AccountApi account;
    private final AdminApi admin;
    private final AdminAnalyticsApi adminAnalytics;
    private final AdminDataApi adminData;
    private final AdminDnsApi adminDns;
    private final AdminInfrastructureApi adminInfrastructure;
    private final AdminLicensingApi adminLicensing;
    private final AdminMachinesApi adminMachines;
    private final AdminMailApi adminMail;
    private final AdminPaymentsApi adminPayments;
    private final AdminVerificationApi adminVerification;
    private final AdminVpnApi adminVpn;
    private final AdvisorApi advisor;
    private final AiConsoleApi aiConsole;
    private final AiOpenAiApi aiOpenAi;
    private final AiPublicApi aiPublic;
    private final AiSuitesApi aiSuites;
    private final AiWorkspaceApi aiWorkspace;
    private final AnalyticsApi analytics;
    private final ApiManagementApi apiManagement;
    private final AssistantApi assistant;
    private final BastionApi bastion;
    private final BillingWebhookApi billingWebhook;
    private final CacheApi cache;
    private final CardsApi cards;
    private final CloudShellApi cloudShell;
    private final CloudSubscriptionApi cloudSubscription;
    private final CommonServicesApi commonServices;
    private final CommunicationApi communication;
    private final ContainerAppApi containerApp;
    private final ContainerJobsApi containerJobs;
    private final ContainerRegistryApi containerRegistry;
    private final ContainersApi containers;
    private final CostTrackingApi costTracking;
    private final CreateResourceApi createResource;
    private final DeploymentApi deployment;
    private final DockerImagesApi dockerImages;
    private final DownloadsApi downloads;
    private final DpsApi dps;
    private final EnquiriesApi enquiries;
    private final ErpApi erp;
    private final ExternalMailApi externalMail;
    private final FxApi fx;
    private final GroupsApi groups;
    private final HierarchyViewApi hierarchyView;
    private final HiokCloudGroupsApi hiokCloudGroups;
    private final HiokCloudHierarchyApi hiokCloudHierarchy;
    private final HiokIdApi hiokId;
    private final HiokUsersApi hiokUsers;
    private final HybridApi hybrid;
    private final IdentityApi identity;
    private final IdentityVerificationApi identityVerification;
    private final InfrastructureApi infrastructure;
    private final InstallationApi installation;
    private final IntegrationsApi integrations;
    private final IoTDeviceGatewayApi ioTDeviceGateway;
    private final IoTHubApi ioTHub;
    private final IoTHubDeviceApi ioTHubDevice;
    private final IoTHubDiagnosticsApi ioTHubDiagnostics;
    private final IoTHubManagementApi ioTHubManagement;
    private final IoTHubProtocolApi ioTHubProtocol;
    private final IphoneProfileApi iphoneProfile;
    private final K9sConsoleApi k9sConsole;
    private final KeyVaultApi keyVault;
    private final KubernetesApi kubernetes;
    private final KubernetesManagementApi kubernetesManagement;
    private final MachinesApi machines;
    private final MailAdminApi mailAdmin;
    private final MarketplaceApi marketplace;
    private final MeshApi mesh;
    private final MetricsApi metrics;
    private final MongoApi mongo;
    private final MySqlDatabaseApi mySqlDatabase;
    private final NetworkAccessApi networkAccess;
    private final NetworkInterfaceApi networkInterface;
    private final NetworkPresenceApi networkPresence;
    private final NetworkSecurityGroupApi networkSecurityGroup;
    private final NotificationApi notification;
    private final OAuthApi oAuth;
    private final OVSApi oVS;
    private final OidcApi oidc;
    private final PanelApi panel;
    private final PhotosAppApi photosApp;
    private final PhotosShareApi photosShare;
    private final PostgresDatabaseApi postgresDatabase;
    private final PricingApi pricing;
    private final PrivateDnsApi privateDns;
    private final PrivateRegionsApi privateRegions;
    private final ProfileApi profile;
    private final PulseApi pulse;
    private final RecentResourcesApi recentResources;
    private final RegionalCustomerKeysApi regionalCustomerKeys;
    private final RegionalHealthApi regionalHealth;
    private final RegionalPlatformKeysApi regionalPlatformKeys;
    private final RegionsApi regions;
    private final ResourceGovernanceApi resourceGovernance;
    private final ResourceGroupsApi resourceGroups;
    private final ResourceMetricsApi resourceMetrics;
    private final ResourceOperationsApi resourceOperations;
    private final SandboxApi sandbox;
    private final SearchApi search;
    private final SecondStepApi secondStep;
    private final ServiceBusApi serviceBus;
    private final SlackApi slack;
    private final StorageApi storage;
    private final StorageAccountApi storageAccount;
    private final StorageDataApi storageData;
    private final StorageImportApi storageImport;
    private final StorageObjectApi storageObject;
    private final StreamAnalyticsApi streamAnalytics;
    private final StreamPipelineApi streamPipeline;
    private final StreamingApi streaming;
    private final SubscriptionApi subscription;
    private final SupportApi support;
    private final SupportQueueApi supportQueue;
    private final TelemetryApi telemetry;
    private final TopUpApi topUp;
    private final UploadApi upload;
    private final UrlAdminApi urlAdmin;
    private final UrlAppApi urlApp;
    private final VPNGatewayApi vPNGateway;
    private final VXLANApi vXLAN;
    private final VirtualMachineApi virtualMachine;
    private final VirtualNetworkApi virtualNetwork;
    private final VmConsoleApi vmConsole;
    private final VmDataDiskApi vmDataDisk;
    private final VmDnsNameApi vmDnsName;
    private final VmIsoApi vmIso;
    private final VmNetworkApi vmNetwork;
    private final VmOperationsApi vmOperations;
    private final VpnApi vpn;
    private final VpnAppApi vpnApp;
    private final VpnRegionApi vpnRegion;
    private final WebmailApi webmail;
    private final WidgetApi widget;
    private final WorkplaceApi workplace;
    private final YugabyteApi yugabyte;
    public Api(HiokClient client) {
        this.accessControl = new AccessControlApi(client);
        this.account = new AccountApi(client);
        this.admin = new AdminApi(client);
        this.adminAnalytics = new AdminAnalyticsApi(client);
        this.adminData = new AdminDataApi(client);
        this.adminDns = new AdminDnsApi(client);
        this.adminInfrastructure = new AdminInfrastructureApi(client);
        this.adminLicensing = new AdminLicensingApi(client);
        this.adminMachines = new AdminMachinesApi(client);
        this.adminMail = new AdminMailApi(client);
        this.adminPayments = new AdminPaymentsApi(client);
        this.adminVerification = new AdminVerificationApi(client);
        this.adminVpn = new AdminVpnApi(client);
        this.advisor = new AdvisorApi(client);
        this.aiConsole = new AiConsoleApi(client);
        this.aiOpenAi = new AiOpenAiApi(client);
        this.aiPublic = new AiPublicApi(client);
        this.aiSuites = new AiSuitesApi(client);
        this.aiWorkspace = new AiWorkspaceApi(client);
        this.analytics = new AnalyticsApi(client);
        this.apiManagement = new ApiManagementApi(client);
        this.assistant = new AssistantApi(client);
        this.bastion = new BastionApi(client);
        this.billingWebhook = new BillingWebhookApi(client);
        this.cache = new CacheApi(client);
        this.cards = new CardsApi(client);
        this.cloudShell = new CloudShellApi(client);
        this.cloudSubscription = new CloudSubscriptionApi(client);
        this.commonServices = new CommonServicesApi(client);
        this.communication = new CommunicationApi(client);
        this.containerApp = new ContainerAppApi(client);
        this.containerJobs = new ContainerJobsApi(client);
        this.containerRegistry = new ContainerRegistryApi(client);
        this.containers = new ContainersApi(client);
        this.costTracking = new CostTrackingApi(client);
        this.createResource = new CreateResourceApi(client);
        this.deployment = new DeploymentApi(client);
        this.dockerImages = new DockerImagesApi(client);
        this.downloads = new DownloadsApi(client);
        this.dps = new DpsApi(client);
        this.enquiries = new EnquiriesApi(client);
        this.erp = new ErpApi(client);
        this.externalMail = new ExternalMailApi(client);
        this.fx = new FxApi(client);
        this.groups = new GroupsApi(client);
        this.hierarchyView = new HierarchyViewApi(client);
        this.hiokCloudGroups = new HiokCloudGroupsApi(client);
        this.hiokCloudHierarchy = new HiokCloudHierarchyApi(client);
        this.hiokId = new HiokIdApi(client);
        this.hiokUsers = new HiokUsersApi(client);
        this.hybrid = new HybridApi(client);
        this.identity = new IdentityApi(client);
        this.identityVerification = new IdentityVerificationApi(client);
        this.infrastructure = new InfrastructureApi(client);
        this.installation = new InstallationApi(client);
        this.integrations = new IntegrationsApi(client);
        this.ioTDeviceGateway = new IoTDeviceGatewayApi(client);
        this.ioTHub = new IoTHubApi(client);
        this.ioTHubDevice = new IoTHubDeviceApi(client);
        this.ioTHubDiagnostics = new IoTHubDiagnosticsApi(client);
        this.ioTHubManagement = new IoTHubManagementApi(client);
        this.ioTHubProtocol = new IoTHubProtocolApi(client);
        this.iphoneProfile = new IphoneProfileApi(client);
        this.k9sConsole = new K9sConsoleApi(client);
        this.keyVault = new KeyVaultApi(client);
        this.kubernetes = new KubernetesApi(client);
        this.kubernetesManagement = new KubernetesManagementApi(client);
        this.machines = new MachinesApi(client);
        this.mailAdmin = new MailAdminApi(client);
        this.marketplace = new MarketplaceApi(client);
        this.mesh = new MeshApi(client);
        this.metrics = new MetricsApi(client);
        this.mongo = new MongoApi(client);
        this.mySqlDatabase = new MySqlDatabaseApi(client);
        this.networkAccess = new NetworkAccessApi(client);
        this.networkInterface = new NetworkInterfaceApi(client);
        this.networkPresence = new NetworkPresenceApi(client);
        this.networkSecurityGroup = new NetworkSecurityGroupApi(client);
        this.notification = new NotificationApi(client);
        this.oAuth = new OAuthApi(client);
        this.oVS = new OVSApi(client);
        this.oidc = new OidcApi(client);
        this.panel = new PanelApi(client);
        this.photosApp = new PhotosAppApi(client);
        this.photosShare = new PhotosShareApi(client);
        this.postgresDatabase = new PostgresDatabaseApi(client);
        this.pricing = new PricingApi(client);
        this.privateDns = new PrivateDnsApi(client);
        this.privateRegions = new PrivateRegionsApi(client);
        this.profile = new ProfileApi(client);
        this.pulse = new PulseApi(client);
        this.recentResources = new RecentResourcesApi(client);
        this.regionalCustomerKeys = new RegionalCustomerKeysApi(client);
        this.regionalHealth = new RegionalHealthApi(client);
        this.regionalPlatformKeys = new RegionalPlatformKeysApi(client);
        this.regions = new RegionsApi(client);
        this.resourceGovernance = new ResourceGovernanceApi(client);
        this.resourceGroups = new ResourceGroupsApi(client);
        this.resourceMetrics = new ResourceMetricsApi(client);
        this.resourceOperations = new ResourceOperationsApi(client);
        this.sandbox = new SandboxApi(client);
        this.search = new SearchApi(client);
        this.secondStep = new SecondStepApi(client);
        this.serviceBus = new ServiceBusApi(client);
        this.slack = new SlackApi(client);
        this.storage = new StorageApi(client);
        this.storageAccount = new StorageAccountApi(client);
        this.storageData = new StorageDataApi(client);
        this.storageImport = new StorageImportApi(client);
        this.storageObject = new StorageObjectApi(client);
        this.streamAnalytics = new StreamAnalyticsApi(client);
        this.streamPipeline = new StreamPipelineApi(client);
        this.streaming = new StreamingApi(client);
        this.subscription = new SubscriptionApi(client);
        this.support = new SupportApi(client);
        this.supportQueue = new SupportQueueApi(client);
        this.telemetry = new TelemetryApi(client);
        this.topUp = new TopUpApi(client);
        this.upload = new UploadApi(client);
        this.urlAdmin = new UrlAdminApi(client);
        this.urlApp = new UrlAppApi(client);
        this.vPNGateway = new VPNGatewayApi(client);
        this.vXLAN = new VXLANApi(client);
        this.virtualMachine = new VirtualMachineApi(client);
        this.virtualNetwork = new VirtualNetworkApi(client);
        this.vmConsole = new VmConsoleApi(client);
        this.vmDataDisk = new VmDataDiskApi(client);
        this.vmDnsName = new VmDnsNameApi(client);
        this.vmIso = new VmIsoApi(client);
        this.vmNetwork = new VmNetworkApi(client);
        this.vmOperations = new VmOperationsApi(client);
        this.vpn = new VpnApi(client);
        this.vpnApp = new VpnAppApi(client);
        this.vpnRegion = new VpnRegionApi(client);
        this.webmail = new WebmailApi(client);
        this.widget = new WidgetApi(client);
        this.workplace = new WorkplaceApi(client);
        this.yugabyte = new YugabyteApi(client);
    }
    public AccessControlApi accessControl() { return accessControl; }
    public AccountApi account() { return account; }
    public AdminApi admin() { return admin; }
    public AdminAnalyticsApi adminAnalytics() { return adminAnalytics; }
    public AdminDataApi adminData() { return adminData; }
    public AdminDnsApi adminDns() { return adminDns; }
    public AdminInfrastructureApi adminInfrastructure() { return adminInfrastructure; }
    public AdminLicensingApi adminLicensing() { return adminLicensing; }
    public AdminMachinesApi adminMachines() { return adminMachines; }
    public AdminMailApi adminMail() { return adminMail; }
    public AdminPaymentsApi adminPayments() { return adminPayments; }
    public AdminVerificationApi adminVerification() { return adminVerification; }
    public AdminVpnApi adminVpn() { return adminVpn; }
    public AdvisorApi advisor() { return advisor; }
    public AiConsoleApi aiConsole() { return aiConsole; }
    public AiOpenAiApi aiOpenAi() { return aiOpenAi; }
    public AiPublicApi aiPublic() { return aiPublic; }
    public AiSuitesApi aiSuites() { return aiSuites; }
    public AiWorkspaceApi aiWorkspace() { return aiWorkspace; }
    public AnalyticsApi analytics() { return analytics; }
    public ApiManagementApi apiManagement() { return apiManagement; }
    public AssistantApi assistant() { return assistant; }
    public BastionApi bastion() { return bastion; }
    public BillingWebhookApi billingWebhook() { return billingWebhook; }
    public CacheApi cache() { return cache; }
    public CardsApi cards() { return cards; }
    public CloudShellApi cloudShell() { return cloudShell; }
    public CloudSubscriptionApi cloudSubscription() { return cloudSubscription; }
    public CommonServicesApi commonServices() { return commonServices; }
    public CommunicationApi communication() { return communication; }
    public ContainerAppApi containerApp() { return containerApp; }
    public ContainerJobsApi containerJobs() { return containerJobs; }
    public ContainerRegistryApi containerRegistry() { return containerRegistry; }
    public ContainersApi containers() { return containers; }
    public CostTrackingApi costTracking() { return costTracking; }
    public CreateResourceApi createResource() { return createResource; }
    public DeploymentApi deployment() { return deployment; }
    public DockerImagesApi dockerImages() { return dockerImages; }
    public DownloadsApi downloads() { return downloads; }
    public DpsApi dps() { return dps; }
    public EnquiriesApi enquiries() { return enquiries; }
    public ErpApi erp() { return erp; }
    public ExternalMailApi externalMail() { return externalMail; }
    public FxApi fx() { return fx; }
    public GroupsApi groups() { return groups; }
    public HierarchyViewApi hierarchyView() { return hierarchyView; }
    public HiokCloudGroupsApi hiokCloudGroups() { return hiokCloudGroups; }
    public HiokCloudHierarchyApi hiokCloudHierarchy() { return hiokCloudHierarchy; }
    public HiokIdApi hiokId() { return hiokId; }
    public HiokUsersApi hiokUsers() { return hiokUsers; }
    public HybridApi hybrid() { return hybrid; }
    public IdentityApi identity() { return identity; }
    public IdentityVerificationApi identityVerification() { return identityVerification; }
    public InfrastructureApi infrastructure() { return infrastructure; }
    public InstallationApi installation() { return installation; }
    public IntegrationsApi integrations() { return integrations; }
    public IoTDeviceGatewayApi ioTDeviceGateway() { return ioTDeviceGateway; }
    public IoTHubApi ioTHub() { return ioTHub; }
    public IoTHubDeviceApi ioTHubDevice() { return ioTHubDevice; }
    public IoTHubDiagnosticsApi ioTHubDiagnostics() { return ioTHubDiagnostics; }
    public IoTHubManagementApi ioTHubManagement() { return ioTHubManagement; }
    public IoTHubProtocolApi ioTHubProtocol() { return ioTHubProtocol; }
    public IphoneProfileApi iphoneProfile() { return iphoneProfile; }
    public K9sConsoleApi k9sConsole() { return k9sConsole; }
    public KeyVaultApi keyVault() { return keyVault; }
    public KubernetesApi kubernetes() { return kubernetes; }
    public KubernetesManagementApi kubernetesManagement() { return kubernetesManagement; }
    public MachinesApi machines() { return machines; }
    public MailAdminApi mailAdmin() { return mailAdmin; }
    public MarketplaceApi marketplace() { return marketplace; }
    public MeshApi mesh() { return mesh; }
    public MetricsApi metrics() { return metrics; }
    public MongoApi mongo() { return mongo; }
    public MySqlDatabaseApi mySqlDatabase() { return mySqlDatabase; }
    public NetworkAccessApi networkAccess() { return networkAccess; }
    public NetworkInterfaceApi networkInterface() { return networkInterface; }
    public NetworkPresenceApi networkPresence() { return networkPresence; }
    public NetworkSecurityGroupApi networkSecurityGroup() { return networkSecurityGroup; }
    public NotificationApi notification() { return notification; }
    public OAuthApi oAuth() { return oAuth; }
    public OVSApi oVS() { return oVS; }
    public OidcApi oidc() { return oidc; }
    public PanelApi panel() { return panel; }
    public PhotosAppApi photosApp() { return photosApp; }
    public PhotosShareApi photosShare() { return photosShare; }
    public PostgresDatabaseApi postgresDatabase() { return postgresDatabase; }
    public PricingApi pricing() { return pricing; }
    public PrivateDnsApi privateDns() { return privateDns; }
    public PrivateRegionsApi privateRegions() { return privateRegions; }
    public ProfileApi profile() { return profile; }
    public PulseApi pulse() { return pulse; }
    public RecentResourcesApi recentResources() { return recentResources; }
    public RegionalCustomerKeysApi regionalCustomerKeys() { return regionalCustomerKeys; }
    public RegionalHealthApi regionalHealth() { return regionalHealth; }
    public RegionalPlatformKeysApi regionalPlatformKeys() { return regionalPlatformKeys; }
    public RegionsApi regions() { return regions; }
    public ResourceGovernanceApi resourceGovernance() { return resourceGovernance; }
    public ResourceGroupsApi resourceGroups() { return resourceGroups; }
    public ResourceMetricsApi resourceMetrics() { return resourceMetrics; }
    public ResourceOperationsApi resourceOperations() { return resourceOperations; }
    public SandboxApi sandbox() { return sandbox; }
    public SearchApi search() { return search; }
    public SecondStepApi secondStep() { return secondStep; }
    public ServiceBusApi serviceBus() { return serviceBus; }
    public SlackApi slack() { return slack; }
    public StorageApi storage() { return storage; }
    public StorageAccountApi storageAccount() { return storageAccount; }
    public StorageDataApi storageData() { return storageData; }
    public StorageImportApi storageImport() { return storageImport; }
    public StorageObjectApi storageObject() { return storageObject; }
    public StreamAnalyticsApi streamAnalytics() { return streamAnalytics; }
    public StreamPipelineApi streamPipeline() { return streamPipeline; }
    public StreamingApi streaming() { return streaming; }
    public SubscriptionApi subscription() { return subscription; }
    public SupportApi support() { return support; }
    public SupportQueueApi supportQueue() { return supportQueue; }
    public TelemetryApi telemetry() { return telemetry; }
    public TopUpApi topUp() { return topUp; }
    public UploadApi upload() { return upload; }
    public UrlAdminApi urlAdmin() { return urlAdmin; }
    public UrlAppApi urlApp() { return urlApp; }
    public VPNGatewayApi vPNGateway() { return vPNGateway; }
    public VXLANApi vXLAN() { return vXLAN; }
    public VirtualMachineApi virtualMachine() { return virtualMachine; }
    public VirtualNetworkApi virtualNetwork() { return virtualNetwork; }
    public VmConsoleApi vmConsole() { return vmConsole; }
    public VmDataDiskApi vmDataDisk() { return vmDataDisk; }
    public VmDnsNameApi vmDnsName() { return vmDnsName; }
    public VmIsoApi vmIso() { return vmIso; }
    public VmNetworkApi vmNetwork() { return vmNetwork; }
    public VmOperationsApi vmOperations() { return vmOperations; }
    public VpnApi vpn() { return vpn; }
    public VpnAppApi vpnApp() { return vpnApp; }
    public VpnRegionApi vpnRegion() { return vpnRegion; }
    public WebmailApi webmail() { return webmail; }
    public WidgetApi widget() { return widget; }
    public WorkplaceApi workplace() { return workplace; }
    public YugabyteApi yugabyte() { return yugabyte; }
}
