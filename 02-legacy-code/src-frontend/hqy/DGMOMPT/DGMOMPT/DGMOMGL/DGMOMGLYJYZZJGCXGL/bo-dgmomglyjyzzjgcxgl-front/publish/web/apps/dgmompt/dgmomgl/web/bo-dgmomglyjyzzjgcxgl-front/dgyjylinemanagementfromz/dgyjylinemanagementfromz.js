/*! UPDATE TIME: 2026/1/12 10:19:52 */
System.register(['@angular/core', 'tslib', '@angular/common', '@angular/forms', '@farris/kendo-binding', '@progress/kendo-angular-layout', '@farris/ui-flex-layout', '@farris/ui-forms', '@farris/ui-forms/validation-message', '@farris/ui-loading', '@farris/ui-messager', '@farris/ui-notify', '@farris/ui-response-toolbar', '@farris/bef', '@ngx-translate/core', '@ngx-translate/http-loader', 'rxjs', 'rxjs/operators', '@angular/common/http', '@angular/platform-browser', '@farris/devkit', '@farris/command-services', '@farris/ui-verify-detail', '@ecp-caf/caf-common', '@gsp-sys/rtf-common', '@farris/ui-tooltip', '@progress/kendo-angular-grid', '@progress/kendo-angular-dateinputs', '@farris/ui-common', '@farris/ui-common/date', '@progress/kendo-angular-dropdowns', '@progress/kendo-angular-buttons', '@progress/kendo-angular-inputs', '@progress/kendo-angular-intl', '@progress/kendo-angular-intl/locales/zh/all', '@farris/ui-lookup', '@farris/ui-treetable', '@farris/ui-field-group', '@farris/ui-tabs', '@farris/ui-tag', '@farris/ui-sidebar', '@gsp-svc/formdoc-upload', '@farris/ui-section', '@farris/ui-datepicker', '@farris/ui-time-spinner', '@farris/ui-datagrid', '@farris/ui-wizard', '@gsp-cmp/querysolution', '@farris/ui-button', '@farris/ui-list-view', '@farris/ui-time-picker', '@farris/ui-draggable', '@farris/ui-splitter', '@farris/ui-list-nav', '@farris/ui-text', '@gsp-wf/rtdevkit', '@farris/ui-multi-select', '@farris/ui-input-group', '@farris/ui-combo-list', '@farris/ui-html-editor', '@gsp-svc/cloudprint', '@farris/ui-datagrid-editors', '@farris/ui-view-change', '@farris/ui-switch', '@farris/ui-list-filter', '@farris/ui-filter', '@farris/ui-avatar', '@farris/ui-calendar', '@gsp-wf/ui-flowchart', '@farris/ui-number-spinner', '@farris/ui-combo-lookup', '@farris/ui-scrollspy', '@gsp-svc/file-viewer', '@farris/ui-language-textbox', '@farris/dynamic-control-group', '@farris/ui-batch-edit-dialog', '@farris/ui-datagrid-filter', '@farris/ui-datagrid-settings', '@farris/ui-footer', '@farris/discussion-group', '@farris/ui-nav', '@farris/tags', '@farris/ui-editor', '@farris/extend-fileupload-adapt-unifile', '@farris/extend-header-footer', '@farris/extend-page-modal', '@farris/ui-feature-editor', '@farris/extend-scroll-collapsible-area', '@angular/router', '@farris/ui-loading/farris-ui-loading.ngfactory', '@farris/ui-tooltip/farris-ui-tooltip.ngfactory', '@farris/ui-modal/farris-ui-modal.ngfactory', '@farris/ui-messager/farris-ui-messager.ngfactory', '@farris/ui-notify/farris-ui-notify.ngfactory', '@farris/ui-popover/farris-ui-popover.ngfactory', '@farris/ui-forms/farris-ui-forms.ngfactory', '@progress/kendo-angular-popup.ngfactory', '@gsp-svc/file-viewer/gsp-svc-file-viewer.ngfactory', '@gsp-wf/wf-approval-logs/gsp-wf-wf-approval-logs.ngfactory', '@farris/ui-time-picker/farris-ui-time-picker.ngfactory', '@farris/ui-datepicker/farris-ui-datepicker.ngfactory', '@farris/ui-context-menu/farris-ui-context-menu.ngfactory', '@farris/ui-search-box/farris-ui-search-box.ngfactory', '@farris/ui-datatable/farris-ui-datatable.ngfactory', '@farris/ui-treetable/farris-ui-treetable.ngfactory', '@farris/ui-lookup/farris-ui-lookup.ngfactory', '@farris/ui-filter-panel/farris-ui-filter-panel.ngfactory', '@farris/ui-tabs/farris-ui-tabs.ngfactory', '@farris/ui-splitter/farris-ui-splitter.ngfactory', '@gsp-wf/ui-flowchart/gsp-wf-ui-flowchart.ngfactory', '@farris/ui-language-textbox/farris-ui-language-textbox.ngfactory', '@farris/ui-enum-editor/farris-ui-enum-editor.ngfactory', '@farris/ui-filter-editor/farris-ui-filter-editor.ngfactory', '@farris/ui-sort-editor/farris-ui-sort-editor.ngfactory', '@farris/ui-datagrid-editors/farris-ui-datagrid-editors.ngfactory', '@gsp-wf/wf-task-handler/gsp-wf-wf-task-handler.ngfactory', '@farris/ui-verify-detail/farris-ui-verify-detail.ngfactory', '@progress/kendo-angular-grid.ngfactory', '@gsp-svc/formdoc-upload/gsp-svc-formdoc-upload.ngfactory', '@farris/component-querycondition/farris-component-querycondition.ngfactory', '@farris/ui-organization-selector/farris-ui-organization-selector.ngfactory', '@gsp-cmp/querysolution/gsp-cmp-querysolution.ngfactory', '@gsp-wf/rtdevkit/gsp-wf-rtdevkit.ngfactory', '@farris/ui-datagrid-filter/farris-ui-datagrid-filter.ngfactory', '@gsp-svc/cloudprint/gsp-svc-cloudprint.ngfactory', '@farris/dynamic-control-group/farris-dynamic-control-group.ngfactory', '@farris/ui-batch-edit-dialog/farris-ui-batch-edit-dialog.ngfactory', '@farris/discussion-group/farris-discussion-group.ngfactory', '@farris/extend-file-upload/farris-extend-file-upload.ngfactory', '@farris/ui-datagrid-settings/farris-ui-datagrid-settings.ngfactory', '@farris/extend-page-modal/farris-extend-page-modal.ngfactory', '@farris/ui-feature-editor/farris-ui-feature-editor.ngfactory', '@farris/component-querycondition', '@farris/ui-modal', '@farris/ui-locale', '@farris/ui-section/farris-ui-section.ngfactory', '@farris/ui-response-toolbar/farris-ui-response-toolbar.ngfactory', '@farris/ui-datagrid/farris-ui-datagrid.ngfactory', '@farris/ui-dialog', '@gsp-wf/wf-task-handler', '@farris/ui-text/farris-ui-text.ngfactory', '@farris/ui-common/number', '@farris/ui-forms/validation-message/farris-ui-forms-validation-message.ngfactory', '@farris/ui-combo-lookup/farris-ui-combo-lookup.ngfactory', '@farris/ui-combo-list/farris-ui-combo-list.ngfactory', '@progress/kendo-angular-l10n', '@farris/ui-modal/positioning', '@farris/ui-modal/component-loader', '@farris/ui-pagination', '@farris/ui-popover', '@farris/ui-common/column', '@progress/kendo-angular-popup', '@progress/kendo-angular-dialog', '@gsp-wf/wf-approval-logs', '@farris/ui-context-menu', '@farris/ui-common/events', '@farris/ui-filter-condition', '@progress/kendo-angular-resize-sensor', '@farris/rtf', '@gsp-wf/ui-comment', '@farris/extend-file-upload', '@farris/ui-perfect-scrollbar', '@farris/ui-area-response', '@farris/ui-datatable', '@farris/ui-datalist', '@farris/ui-layout', '@farris/ui-dropdown', '@farris/ui-search-box', '@farris/ui-filter-panel', '@gsp-wf/task-impl-api', '@gsp-wf/wf-sign', '@farris/ui-enum-editor', '@farris/ui-filter-editor', '@farris/ui-sort-editor', '@farris/ui-progress', '@farris/ui-progress-step', '@farris/ui-organization-selector', '@farris/ui-panel', '@farris/ui-tree'], function (exports, module) {
    'use strict';
    var Pipe, Injectable, Injector, HostBinding, Component, ElementRef, NgModule, ViewChild, LOCALE_ID, ɵcmf, ɵmod, ɵmpd, ComponentFactoryResolver, ɵCodegenComponentFactoryResolver, NgModuleRef, ɵcrt, ɵccf, ɵvid, ɵeld, ɵdid, ViewContainerRef, ChangeDetectorRef, ɵprd, ApplicationRef, ɵnov, ɵqud, ɵand, TemplateRef, NgZone, Renderer2, ɵpad, ɵpid, ɵted, ɵppd, ɵunv, IterableDiffers, KeyValueDiffers, ɵpod, ɵinlineInterpolate, Inject, InjectionToken, PLATFORM_ID, RendererFactory2, ErrorHandler, __decorate, __metadata, __extends, CommonModule, NgIf, NgClass, DOCUMENT, isPlatformBrowser, NgLocalization, NgLocaleLocalization, ɵangular_packages_common_common_a, FormControl, FormsModule, ReactiveFormsModule, FormGroupDirective, ControlContainer, NgControlStatusGroup, DefaultValueAccessor, COMPOSITION_BUFFER_MODE, MaxLengthValidator, NG_VALIDATORS, NG_VALUE_ACCESSOR, FormControlName, ɵangular_packages_forms_forms_k, NgControl, NgControlStatus, ɵangular_packages_forms_forms_j, FormBuilder, ɵangular_packages_forms_forms_bc, DateConverter, KendoBindingModule, SectionComponentRefDirective, FarrisDatagridUseBindingDataDirective, EditableDirective, FarrisDataGridEndEditDirective, FarrisDataGridRemoteSummaryDirective, DatagridComponentRefDirective, FarrisQuerySolutionEventBindDirective, InputEndEditDirective, ComboLookupComponentRefDirective, ComboLookupDataMappingDirective, ComboListComponentRefDirective, FarrisKendoGridFormatService, FarrisTreetableFormatService, LayoutModule, PanelBarModule, SplitterModule$1, TabStripModule, FlexLayoutModule, FarrisFormsModule, FormMessageModule, ValidationMessageComponent, LoadingModule, LoadingService, LOADING_DEFAULT_CONFIG, loaddingDefaultConfig, MessagerModule, MessagerService, MESSAGER_DEFAULT_CONFIG, MessagerDefaultConfig, NotifyModule, NotifyService, FResponseToolbarModule, ResponseToolbarComponent, Uri, UriService, BefProxy, BefRepository, BefLookupRestService, DefaultComboHttpService, FrameworkSessionService, BE_SESSION_HANDLING_STRATEGY_TOKEN, BE_SERVER_URI_TOKEN, TranslateService, TranslateModule, TranslateLoader, MissingTranslationHandler, TranslateStore, TranslateCompiler, TranslateFakeCompiler, TranslateParser, TranslateDefaultParser, USE_DEFAULT_LANG, USE_STORE, TranslateHttpLoader, of, Observable, BehaviorSubject, switchMap, catchError, tap, HttpClient, HttpXsrfTokenExtractor, ɵangular_packages_common_http_http_g, ɵangular_packages_common_http_http_e, ɵangular_packages_common_http_http_h, ɵangular_packages_common_http_http_f, HTTP_INTERCEPTORS, HttpClientXsrfModule, HttpClientModule, ɵangular_packages_common_http_http_d, XhrFactory, HttpXhrBackend, HttpBackend, HttpHandler, ɵHttpInterceptingHandler, DomSanitizer, EventManager, Declaration, NgCommand, ViewModel, NgField, NgEntity, Entity, NgObject, NgRepository, NgValidateForm, Form, NgState, State, NgRenderState, StateMachine, NgParam, UIState, NgCommandHandler, CommandHandler, FrameContext, NgDeclaration, NgAction, FARRIS_DEVKIT_FRAME_PROVIDERS, FRAME_ID, BindingData, Repository, NAMESPACE, TranslateToken, ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS, EXCEPTION_HANDLER, CHANGE_SET_POLICY_TOKEN, BACK_END_MESSAGE_HANDLER_TOKEN, COMMAND_HANDLERS_TOKEN, FrameComponent, NgSubscription, AppContext, PARAM_TYPE_TRANSFORM_TOKEN, FORM_ID, NgFormControl, FARRIS_DEVKIT_APP_PROVIDERS, FORM_PATH_TOKEN, CommandHandlerRegistry, CommandHandlerExtenderRegistry, COMMAND_HANDLER_EXTENDERS_TOKEN, CommandHandlerFactory, VariableParseService, CommandBus, RouterParamService, ResolveService, ExpressionExecutor, FORM_MANIFEST_SERVICE_TOKEN, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN, FRAME_COMPONENT_INIT_HANDLER_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, ELEMENT_MANIFEST_SERVICE_TOKEN, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, UserSettingsToken, AppContextManager, RESOLVER_TOKEN, EntityDependencyResolver, StateDependencyResolver, CommentDependencyResolver, ResolverRegistry, ExpressionResult, LISTENER_TOKEN, UIStateChangeListener, RepositoryChangeListener, BindingDataChangeListener, StateMachineChangeListener, ExpressionResultChangeListener, EFFECTOR_TOKEN, RepositoryEffector, UIStateEffector, ReadonlyEffector, DependencyEffector, RelativeEffector, ValidateEffector, RequiredEffector, VisibleEffector, ViewRuleRegistry, FormElementRegistry, ListenerRegistry, Listeners, EffectorRegistry, EffectorFactory, ExpressionRegistry, ExpressionEventEmitter, ExpressionManager, ExpressionResultFactory, EVENT_HANDLER_TOKEN, RepositoryAddEntityEventHandler, RepositoryRemoveEntityEventHandler, EntityValueChangedEventHandler, StateValueChangedEventHandler, RepositoryLoadEventHandler, EntityUpdateEventHandler, BindingDataAppendObjectEventHandler, BindingDataValueChangeEventHandler, BindingDataRemoveObjectEventHandler, BindingDataLoadEventHandler, BindingDataSelectionChangedEventHandler, EventHandlerRegistry, ExpressionEngineImpl, FrameEventBus, EventBus, Subscription, RestfulService, VARIABLE_PARSERS, FrameIdVariableParser, ɵa$5, EventParamVariableParser, DataVariableParser, UIStateVariableParser, StateMachineVariableParser, CommandVariableParser, ChangeItemService, ListDataService, FilterService, DataGridService, NavigationMiddlewareService, NavigationService, DataCheckService, DialogService, CommandService, BeActionService, FormMessageService, CardDataService, StateMachineService, ValidationService, EndEditService, PaginationService, FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, BackEndMessageHandler, KeybindingService, LocalizationService, ApplicationParamService, ComponentManagerService, ExceptionHandler, FARRIS_FORM_COMPONENTS, FocusInvalidService, CommandServicesModule, FormNotifyService, LanguageService, UIStateService, BindingDataService, EntityTraversingService, EntityManipulationService, EntityAggregationService, EntityListService, EntityService, FormLoadingService, FormErrorService, FilterConditionService, TreeDataService, SubTreeDataService, RuntimeFrameworkService, SubListDataService, RemoveDataService, SaveDataService, EditDataService, FilterConditionDataService, RemoteSummaryService, ApproveService, PrintService, AttachmentDataService, AttachmentService, FileService, NavigationEventService, MenuStateService, QuerystringService, GridMiddlewareService, SidebarService, FarrisFormService, RouterService, AuthorityService, ɵb, ɵc, BatchEditService, DiscussionGroupService, FormAttentionService, FeatureDataService, FeatureRepository, FeatureEditService, ExpressionService, PopUpService, DirtyCheckingService, FormService, ViewModelService, FormManifestService, FormExpressionManifestService, WorkFlowMessageHandler, WorkFlowMessageService, WorkFlowMessage, FormElementManifestService, ElementManifestService, RuntimeFrameworkContextService, ɵa, BindingPathService, FormControlService, FrameContextService, HideEventService, FormWizardService, CheckService, EventService, ParamService, UserSettingsService, VerifyDetailService, VerifyDetailModule, FrmCommonModule, SessionService, HttpService, LanguageService$1, CacheStorageAbstract, CacheMemoryStorage, CacheService, WindowVariableService, TabEntityService, FrmI18nSettingService, FrameworkService, FrameworkVariableService, AppService, FrmEventBus, FuncsService, LoadingService$1, CommonSharedModule, FarrisTooltipModule, AttentionService, FInputTipsDirective, GridModule, GridComponent, BrowserSupportService, SelectionService, GroupInfoService, GroupsService, ChangeNotificationService, DetailsService, EditService$1, FilterService$1, PDFService, ResponsiveService, ExcelService, ScrollSyncService, DomEventsService, ColumnResizingService, ColumnReorderService, ColumnInfoService, NavigationService$1, SortService, SharedModule, DragAndDropModule, GroupModule, BodyModule, SharedFilterModule, RowFilterModule, FilterMenuModule, ColumnMenuModule, HeaderModule, FooterModule, PagerModule, DateInputsModule, DOMService, CenturyViewService, DecadeViewService, MonthViewService, YearViewService, WeekNamesService, NavigationService$2, BusViewService, DOMService$1, HoursService, MinutesService, SecondsService, DayPeriodService, EventsModule$1, DateInputModule, CalendarCommonModule, TemplatesModule, VirtualizationModule, CalendarModule$1, DatePickerModule, MultiViewCalendarModule, CalendarsModule, TimePickerModule$1, DateRangeModule, TOUCH_ENABLED, touchEnabled, CommonUtils, FarrisCommonModule, RuntimeStateService, IdService, OverLayHiddenService, DateHelperModule, DateTimeHelperService, DropDownsModule, SharedDirectivesModule, SharedModule$1, DropDownListModule, AutoCompleteModule, ComboBoxModule, MultiSelectModule$1, TOUCH_ENABLED$1, touchEnabled$1, ButtonsModule, ButtonModule, ButtonGroupModule, ListModule, SplitButtonModule, DropDownButtonModule, InputsModule, EventsModule, NumericTextBoxModule, TextBoxModule, DraggableModule, SliderModule, SwitchModule$1, MaskedTextBoxModule, IntlModule, IntlService, CldrIntlService, ServerSideToken, LookupGridComponent, LookupModule, LookupUtils, TreeTableModule, TreetableService, TTHotkeys, FieldGroupModule, ɵa$3, FarrisTabsModule, NgbDropdownConfig, NgbTooltipConfig, TabService, TabConfig, NgbDropdownModule, NgbTooltipModule, FarrisTagModule, FarrisSidebarModule, FarrisSidebarService, UploadDialogMoudle, UploadDialogService, DownloadService, UploadService, UploadModule, FarrisSectionModule, FarrisSectionComponent, FarrisDatePickerModule, FarrisTimeSpinnerModule, DatagridComponent, GRID_SETTINGS_HTTP, DatagridModule, DatagridSmartFilterService, DatagridFacadeService, DatagridService, ɵt, ValidatorMessagerService, GRID_SETTINGS_SERVICE, NgxPaginationModule, ScrollbarModule, DatagridSmartFilterModule, SCROLLBAR_CONFIG, GRID_EDITORS, GRID_FILTER_ROW, WizardService, WizardModule, QuerySolutionModule, QUERYSOLUTION_HANDLER_TOKEN, ɵa$2, ɵb$2, QuerySolutionComponent, FarrisButtonModule, ListViewModule, TimePickerModule, AngularDraggableModule, SplitterModule, ListNavModule, TextModule, TextComponent, WFSubmiteService, WFRuntimeModule, I18nService$1, TaskService$1, UserService, MultiSelectModule, InputGroupModule, ComboServerSideToken, ComboListModule, ComboService, ComboListComponent, ComboLocaleService, FarrisHtmlEditorModule, ɵb$4, defaultModules, CloudprintService, CloudPrintModule, ɵa$1, ɵb$1, ɵc$1, ɵl, CloudPrintAttachmentService, ɵe, DatagridEditorsModule, EditorProviders, DatagridTextareaComponent, DatagridTextboxComponent, ɵa$6, ɵb$3, ɵc$2, ɵd$1, ɵe$1, ɵf$1, ɵg$1, ɵh$1, ɵi, ɵj$1, ɵk, DatagridEnumEditorComponent, DatagridFilterEditorComponent, DatagridSortEditorComponent, ViewChangeModule, ViewChangeService, ViewChangeManageService, SwitchModule, SWITCH_OPTIONS, ListFilterModule, LISTFILTER_HANDLER_TOKEN, ConvertorService$2, SolutionService$2, QuerySolutionService$1, SimpleFilterModule, FilterService$2, ConvertorService$1, SolutionService$1, AvatarModule, CalendarModule, WFFlowchartService, UiFlowchartModule, UiFlowchartService, NumberSpinnerModule, ComboLookupModule, ComboLookupComponent, ScrollspyModule, FarrisScrollSpyService, FileListModule, FileViewerService, ɵj, ɵs, ɵn, ɵu, ɵv, ɵo, ɵz, ɵd, ɵa$4, ɵy, ɵf, ɵh, ɵbe, ɵg, ɵt$1, ɵbg, ɵbh, LanguageTextboxModule, DynamicControlGroupModule, BatchEditDialogModule, BatchEditDialogService, DatagridFilterRowModule, FilterRowComponent, DatagridSettingsModule, DatagridSettingsService, FarrisFooterModule, DiscussionGroupModule, DiscussionListService, NavModule, TagsModule, EditorModule, EditorService, TINYMCE_SCRIPT_SRC, FfileuploadAdaptUnifileModule, FFileUploadAdaptUnifileConfigService, FFileUploadAdaptUnifileConfigToken, FfileuploadAdaptUnifileService, FfilepreviewAdaptUnifileService, FEHeaderFooterModule, FEPageModalModule, FEPageModalService, FeatureEditorModule, FeatureEditorService, I18nService, FEScrollCollapsibleAreaModule, FEScrollCollapsibleAreaService, ActivatedRoute, Router, RouterModule, ɵangular_packages_router_router_a, ɵEmptyOutletComponent, RouterOutlet, ChildrenOutletContexts, ROUTES, LoadingComponentNgFactory, TooltipComponentNgFactory, ModalBackdropComponentNgFactory, ModalContainerComponentNgFactory, MessagerComponentNgFactory, NotifyContainerComponentNgFactory, PopoverContainerComponentNgFactory, SingleListComponentNgFactory, PopupComponentNgFactory, ɵbNgFactory, ɵiNgFactory, ɵwNgFactory, ɵbfNgFactory, ɵcNgFactory, ɵeNgFactory, ɵbbNgFactory, ɵbcNgFactory, FileListComponentNgFactory, WfApprovalLogsComponentNgFactory, TimePickerPanelComponentNgFactory, CalendarComponentNgFactory, FarrisContextMenuComponentNgFactory, SearchPanelComponentNgFactory, SearchFieldPanelComponentNgFactory, DataTableComponentNgFactory, TreeTableComponentNgFactory, LookupLeftComponentNgFactory, LookupTabsComponentNgFactory, LookupQuickSelectPanelComponentNgFactory, LookupAdvancedLayoutComponentNgFactory, LookupFilterBarComponentNgFactory, FilterPanelComponentNgFactory, NgbTooltipWindowNgFactory, ɵaNgFactory, UIFlowchartComponentNgFactory, LanguageTextPanelComponentNgFactory, EnumEditorComponentNgFactory, FilterEditorComponentNgFactory, SortEditorComponentNgFactory, ɵlNgFactory, DatagridTextboxComponentNgFactory, DatagridTextareaComponentNgFactory, ɵaNgFactory$1, ɵbNgFactory$1, ɵcNgFactory$1, ɵdNgFactory, ɵeNgFactory$1, ɵfNgFactory, ɵgNgFactory, ɵhNgFactory, ɵiNgFactory$1, ɵjNgFactory, ɵkNgFactory, DatagridEnumEditorComponentNgFactory, DatagridSortEditorComponentNgFactory, DatagridFilterEditorComponentNgFactory, TaskExecuteComponentNgFactory, TaskAssigninfoComponentNgFactory, ProcessSelectorComponentNgFactory, AssigneeInfoComponentNgFactory, TaskCommentComponentNgFactory, CommentManageComponentNgFactory, VerifyDetailComponentNgFactory, StringFilterCellComponentNgFactory, NumericFilterCellComponentNgFactory, BooleanFilterCellComponentNgFactory, DateFilterCellComponentNgFactory, StringFilterMenuComponentNgFactory, NumericFilterMenuComponentNgFactory, DateFilterMenuComponentNgFactory, BooleanFilterMenuComponentNgFactory, FileUploadComponentNgFactory, UploadDialogComponentNgFactory, ɵbNgFactory$2, QueryConditionComponentNgFactory, OrganizationSelectorComponentNgFactory, GridOrganizationSelectorComponentNgFactory, View_QuerySolutionComponent_0, RenderType_QuerySolutionComponent, ɵcNgFactory$2, ɵeNgFactory$2, ProcessSelectorComponentNgFactory$1, WfWorkitemHandleComponentNgFactory, UserHelperComponentNgFactory, TaskAssignComponentNgFactory, TaskSignaddComponentNgFactory, TaskTransferComponentNgFactory, ɵaNgFactory$2, FilterRowComponentNgFactory, FilterTextboxComponentNgFactory, FilterCheckboxComponentNgFactory, ConditionEditorComponentNgFactory, FilterDatalistComponentNgFactory, FilterRowPanelComponentNgFactory, FilterRowEditorComponentNgFactory, FilterSelectComponentNgFactory, ɵdNgFactory$1, ɵfNgFactory$1, ɵgNgFactory$1, ɵhNgFactory$1, ɵiNgFactory$2, ɵbNgFactory$3, ɵcNgFactory$3, ɵdNgFactory$2, ɵeNgFactory$3, ɵfNgFactory$2, ɵgNgFactory$2, ɵhNgFactory$2, BatchEditDialogComponentNgFactory, ResultConfirmComponentNgFactory, DiscussionPersonnelComponentNgFactory, MultiDownloadInfoComponentNgFactory, PreviewTextboxComponentNgFactory, PreviewComboListComponentNgFactory, DatagridSettingsComponentNgFactory, SimpleColumnsComponentNgFactory, NewSchemeComponentNgFactory, SchemeListComponentNgFactory, NewHeaderFormComponentNgFactory, SetColumnsComponentNgFactory, PreviewMultiHeadersComponentNgFactory, FEPageModalComponentNgFactory, FEModalBackdropComponentNgFactory, ɵaNgFactory$3, FeatureEditorComponentNgFactory, ConvertorService, SolutionService, StateService, QueryConditionModule, BsModalService, ModalModule, LocaleService, FARRIS_LOCAL_CUSTOM_DATA, LocaleModule, View_FarrisSectionComponent_0, RenderType_FarrisSectionComponent, View_ResponseToolbarComponent_0, RenderType_ResponseToolbarComponent, View_DatagridComponent_0, RenderType_DatagridComponent, DialogService$1, FarrisDialogModule, WfTaskHandlerService, TaskService, I18nService$2, WfTaskHandlerModule, View_TextComponent_0, RenderType_TextComponent, NumberHelperService, NumberHelperModule, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent, View_ComboLookupComponent_0, RenderType_ComboLookupComponent, View_ComboListComponent_0, RenderType_ComboListComponent, LocalizationService$1, PositioningService, ComponentLoaderFactory, PaginationService$1, PaginationModule, PopoverConfig, PopoverModule, ColumnFormatService, DataColumnModule, PopupService, POPUP_CONTAINER, PopupModule, WindowContainerService, WindowService, WfApprovalLogsService, WfApprovalLogsModule, FarrisContextMenuService, FarrisContextMenuModule, ResizeService, QuerySolutionService, FilterConditionModule, ResizeBatchService, ResizeSensorModule, BasePathService, GSPFrameworkCommonService, FarrisRTFModule, TaskCommentService, TaskCommentUIState, TaskCommentViewModel, I18nService$3, TaskCommentRepository, WFCommentModule, UploadServerService, FFileUploaderService, FFileUploadModule, FFileUploadAPIServiceToken, PerfectScrollbarModule, FAreaResponseModule, DataTableModule, DatalistModule, LayoutModule$1, FDropdownDirectiveTypeModule, SearchBoxModule, FilterPanelModule, TaskImplApiModule, WfSignModule, EnumEditorModule, FilterModule, SorterModule, ProgressModule, ProgressStepModule, OrganizationSelectorModule, FarrisPanelModule, TreeModule;
    return {
        setters: [function (module) {
            Pipe = module.Pipe;
            Injectable = module.Injectable;
            Injector = module.Injector;
            HostBinding = module.HostBinding;
            Component = module.Component;
            ElementRef = module.ElementRef;
            NgModule = module.NgModule;
            ViewChild = module.ViewChild;
            LOCALE_ID = module.LOCALE_ID;
            ɵcmf = module.ɵcmf;
            ɵmod = module.ɵmod;
            ɵmpd = module.ɵmpd;
            ComponentFactoryResolver = module.ComponentFactoryResolver;
            ɵCodegenComponentFactoryResolver = module.ɵCodegenComponentFactoryResolver;
            NgModuleRef = module.NgModuleRef;
            ɵcrt = module.ɵcrt;
            ɵccf = module.ɵccf;
            ɵvid = module.ɵvid;
            ɵeld = module.ɵeld;
            ɵdid = module.ɵdid;
            ViewContainerRef = module.ViewContainerRef;
            ChangeDetectorRef = module.ChangeDetectorRef;
            ɵprd = module.ɵprd;
            ApplicationRef = module.ApplicationRef;
            ɵnov = module.ɵnov;
            ɵqud = module.ɵqud;
            ɵand = module.ɵand;
            TemplateRef = module.TemplateRef;
            NgZone = module.NgZone;
            Renderer2 = module.Renderer2;
            ɵpad = module.ɵpad;
            ɵpid = module.ɵpid;
            ɵted = module.ɵted;
            ɵppd = module.ɵppd;
            ɵunv = module.ɵunv;
            IterableDiffers = module.IterableDiffers;
            KeyValueDiffers = module.KeyValueDiffers;
            ɵpod = module.ɵpod;
            ɵinlineInterpolate = module.ɵinlineInterpolate;
            Inject = module.Inject;
            InjectionToken = module.InjectionToken;
            PLATFORM_ID = module.PLATFORM_ID;
            RendererFactory2 = module.RendererFactory2;
            ErrorHandler = module.ErrorHandler;
        }, function (module) {
            __decorate = module.__decorate;
            __metadata = module.__metadata;
            __extends = module.__extends;
        }, function (module) {
            CommonModule = module.CommonModule;
            NgIf = module.NgIf;
            NgClass = module.NgClass;
            DOCUMENT = module.DOCUMENT;
            isPlatformBrowser = module.isPlatformBrowser;
            NgLocalization = module.NgLocalization;
            NgLocaleLocalization = module.NgLocaleLocalization;
            ɵangular_packages_common_common_a = module.ɵangular_packages_common_common_a;
        }, function (module) {
            FormControl = module.FormControl;
            FormsModule = module.FormsModule;
            ReactiveFormsModule = module.ReactiveFormsModule;
            FormGroupDirective = module.FormGroupDirective;
            ControlContainer = module.ControlContainer;
            NgControlStatusGroup = module.NgControlStatusGroup;
            DefaultValueAccessor = module.DefaultValueAccessor;
            COMPOSITION_BUFFER_MODE = module.COMPOSITION_BUFFER_MODE;
            MaxLengthValidator = module.MaxLengthValidator;
            NG_VALIDATORS = module.NG_VALIDATORS;
            NG_VALUE_ACCESSOR = module.NG_VALUE_ACCESSOR;
            FormControlName = module.FormControlName;
            ɵangular_packages_forms_forms_k = module.ɵangular_packages_forms_forms_k;
            NgControl = module.NgControl;
            NgControlStatus = module.NgControlStatus;
            ɵangular_packages_forms_forms_j = module.ɵangular_packages_forms_forms_j;
            FormBuilder = module.FormBuilder;
            ɵangular_packages_forms_forms_bc = module.ɵangular_packages_forms_forms_bc;
        }, function (module) {
            DateConverter = module.DateConverter;
            KendoBindingModule = module.KendoBindingModule;
            SectionComponentRefDirective = module.SectionComponentRefDirective;
            FarrisDatagridUseBindingDataDirective = module.FarrisDatagridUseBindingDataDirective;
            EditableDirective = module.EditableDirective;
            FarrisDataGridEndEditDirective = module.FarrisDataGridEndEditDirective;
            FarrisDataGridRemoteSummaryDirective = module.FarrisDataGridRemoteSummaryDirective;
            DatagridComponentRefDirective = module.DatagridComponentRefDirective;
            FarrisQuerySolutionEventBindDirective = module.FarrisQuerySolutionEventBindDirective;
            InputEndEditDirective = module.InputEndEditDirective;
            ComboLookupComponentRefDirective = module.ComboLookupComponentRefDirective;
            ComboLookupDataMappingDirective = module.ComboLookupDataMappingDirective;
            ComboListComponentRefDirective = module.ComboListComponentRefDirective;
            FarrisKendoGridFormatService = module.FarrisKendoGridFormatService;
            FarrisTreetableFormatService = module.FarrisTreetableFormatService;
        }, function (module) {
            LayoutModule = module.LayoutModule;
            PanelBarModule = module.PanelBarModule;
            SplitterModule$1 = module.SplitterModule;
            TabStripModule = module.TabStripModule;
        }, function (module) {
            FlexLayoutModule = module.FlexLayoutModule;
        }, function (module) {
            FarrisFormsModule = module.FarrisFormsModule;
        }, function (module) {
            FormMessageModule = module.FormMessageModule;
            ValidationMessageComponent = module.ValidationMessageComponent;
        }, function (module) {
            LoadingModule = module.LoadingModule;
            LoadingService = module.LoadingService;
            LOADING_DEFAULT_CONFIG = module.LOADING_DEFAULT_CONFIG;
            loaddingDefaultConfig = module.loaddingDefaultConfig;
        }, function (module) {
            MessagerModule = module.MessagerModule;
            MessagerService = module.MessagerService;
            MESSAGER_DEFAULT_CONFIG = module.MESSAGER_DEFAULT_CONFIG;
            MessagerDefaultConfig = module.MessagerDefaultConfig;
        }, function (module) {
            NotifyModule = module.NotifyModule;
            NotifyService = module.NotifyService;
        }, function (module) {
            FResponseToolbarModule = module.FResponseToolbarModule;
            ResponseToolbarComponent = module.ResponseToolbarComponent;
        }, function (module) {
            Uri = module.Uri;
            UriService = module.UriService;
            BefProxy = module.BefProxy;
            BefRepository = module.BefRepository;
            BefLookupRestService = module.BefLookupRestService;
            DefaultComboHttpService = module.DefaultComboHttpService;
            FrameworkSessionService = module.FrameworkSessionService;
            BE_SESSION_HANDLING_STRATEGY_TOKEN = module.BE_SESSION_HANDLING_STRATEGY_TOKEN;
            BE_SERVER_URI_TOKEN = module.BE_SERVER_URI_TOKEN;
        }, function (module) {
            TranslateService = module.TranslateService;
            TranslateModule = module.TranslateModule;
            TranslateLoader = module.TranslateLoader;
            MissingTranslationHandler = module.MissingTranslationHandler;
            TranslateStore = module.TranslateStore;
            TranslateCompiler = module.TranslateCompiler;
            TranslateFakeCompiler = module.TranslateFakeCompiler;
            TranslateParser = module.TranslateParser;
            TranslateDefaultParser = module.TranslateDefaultParser;
            USE_DEFAULT_LANG = module.USE_DEFAULT_LANG;
            USE_STORE = module.USE_STORE;
        }, function (module) {
            TranslateHttpLoader = module.TranslateHttpLoader;
        }, function (module) {
            of = module.of;
            Observable = module.Observable;
            BehaviorSubject = module.BehaviorSubject;
        }, function (module) {
            switchMap = module.switchMap;
            catchError = module.catchError;
            tap = module.tap;
        }, function (module) {
            HttpClient = module.HttpClient;
            HttpXsrfTokenExtractor = module.HttpXsrfTokenExtractor;
            ɵangular_packages_common_http_http_g = module.ɵangular_packages_common_http_http_g;
            ɵangular_packages_common_http_http_e = module.ɵangular_packages_common_http_http_e;
            ɵangular_packages_common_http_http_h = module.ɵangular_packages_common_http_http_h;
            ɵangular_packages_common_http_http_f = module.ɵangular_packages_common_http_http_f;
            HTTP_INTERCEPTORS = module.HTTP_INTERCEPTORS;
            HttpClientXsrfModule = module.HttpClientXsrfModule;
            HttpClientModule = module.HttpClientModule;
            ɵangular_packages_common_http_http_d = module.ɵangular_packages_common_http_http_d;
            XhrFactory = module.XhrFactory;
            HttpXhrBackend = module.HttpXhrBackend;
            HttpBackend = module.HttpBackend;
            HttpHandler = module.HttpHandler;
            ɵHttpInterceptingHandler = module.ɵHttpInterceptingHandler;
        }, function (module) {
            DomSanitizer = module.DomSanitizer;
            EventManager = module.EventManager;
        }, function (module) {
            Declaration = module.Declaration;
            NgCommand = module.NgCommand;
            ViewModel = module.ViewModel;
            NgField = module.NgField;
            NgEntity = module.NgEntity;
            Entity = module.Entity;
            NgObject = module.NgObject;
            NgRepository = module.NgRepository;
            NgValidateForm = module.NgValidateForm;
            Form = module.Form;
            NgState = module.NgState;
            State = module.State;
            NgRenderState = module.NgRenderState;
            StateMachine = module.StateMachine;
            NgParam = module.NgParam;
            UIState = module.UIState;
            NgCommandHandler = module.NgCommandHandler;
            CommandHandler = module.CommandHandler;
            FrameContext = module.FrameContext;
            NgDeclaration = module.NgDeclaration;
            NgAction = module.NgAction;
            FARRIS_DEVKIT_FRAME_PROVIDERS = module.FARRIS_DEVKIT_FRAME_PROVIDERS;
            FRAME_ID = module.FRAME_ID;
            BindingData = module.BindingData;
            Repository = module.Repository;
            NAMESPACE = module.NAMESPACE;
            TranslateToken = module.TranslateToken;
            ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN = module.ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN;
            FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS = module.FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS;
            FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS = module.FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS;
            FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS = module.FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS;
            EXCEPTION_HANDLER = module.EXCEPTION_HANDLER;
            CHANGE_SET_POLICY_TOKEN = module.CHANGE_SET_POLICY_TOKEN;
            BACK_END_MESSAGE_HANDLER_TOKEN = module.BACK_END_MESSAGE_HANDLER_TOKEN;
            COMMAND_HANDLERS_TOKEN = module.COMMAND_HANDLERS_TOKEN;
            FrameComponent = module.FrameComponent;
            NgSubscription = module.NgSubscription;
            AppContext = module.AppContext;
            PARAM_TYPE_TRANSFORM_TOKEN = module.PARAM_TYPE_TRANSFORM_TOKEN;
            FORM_ID = module.FORM_ID;
            NgFormControl = module.NgFormControl;
            FARRIS_DEVKIT_APP_PROVIDERS = module.FARRIS_DEVKIT_APP_PROVIDERS;
            FORM_PATH_TOKEN = module.FORM_PATH_TOKEN;
            CommandHandlerRegistry = module.CommandHandlerRegistry;
            CommandHandlerExtenderRegistry = module.CommandHandlerExtenderRegistry;
            COMMAND_HANDLER_EXTENDERS_TOKEN = module.COMMAND_HANDLER_EXTENDERS_TOKEN;
            CommandHandlerFactory = module.CommandHandlerFactory;
            VariableParseService = module.VariableParseService;
            CommandBus = module.CommandBus;
            RouterParamService = module.RouterParamService;
            ResolveService = module.ResolveService;
            ExpressionExecutor = module.ExpressionExecutor;
            FORM_MANIFEST_SERVICE_TOKEN = module.FORM_MANIFEST_SERVICE_TOKEN;
            FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN = module.FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN;
            MESSAGE_SERVICE_TOKEN = module.MESSAGE_SERVICE_TOKEN;
            NOTIFY_SERVICE_TOKEN = module.NOTIFY_SERVICE_TOKEN;
            FRAME_COMPONENT_INIT_HANDLER_TOKEN = module.FRAME_COMPONENT_INIT_HANDLER_TOKEN;
            FORM_ELEMENT_MANIFEST_SERVICE_TOKEN = module.FORM_ELEMENT_MANIFEST_SERVICE_TOKEN;
            ELEMENT_MANIFEST_SERVICE_TOKEN = module.ELEMENT_MANIFEST_SERVICE_TOKEN;
            RUNTIME_FRAMEWORK_CONTEXT_TOKEN = module.RUNTIME_FRAMEWORK_CONTEXT_TOKEN;
            UserSettingsToken = module.UserSettingsToken;
            AppContextManager = module.AppContextManager;
            RESOLVER_TOKEN = module.RESOLVER_TOKEN;
            EntityDependencyResolver = module.EntityDependencyResolver;
            StateDependencyResolver = module.StateDependencyResolver;
            CommentDependencyResolver = module.CommentDependencyResolver;
            ResolverRegistry = module.ResolverRegistry;
            ExpressionResult = module.ExpressionResult;
            LISTENER_TOKEN = module.LISTENER_TOKEN;
            UIStateChangeListener = module.UIStateChangeListener;
            RepositoryChangeListener = module.RepositoryChangeListener;
            BindingDataChangeListener = module.BindingDataChangeListener;
            StateMachineChangeListener = module.StateMachineChangeListener;
            ExpressionResultChangeListener = module.ExpressionResultChangeListener;
            EFFECTOR_TOKEN = module.EFFECTOR_TOKEN;
            RepositoryEffector = module.RepositoryEffector;
            UIStateEffector = module.UIStateEffector;
            ReadonlyEffector = module.ReadonlyEffector;
            DependencyEffector = module.DependencyEffector;
            RelativeEffector = module.RelativeEffector;
            ValidateEffector = module.ValidateEffector;
            RequiredEffector = module.RequiredEffector;
            VisibleEffector = module.VisibleEffector;
            ViewRuleRegistry = module.ViewRuleRegistry;
            FormElementRegistry = module.FormElementRegistry;
            ListenerRegistry = module.ListenerRegistry;
            Listeners = module.Listeners;
            EffectorRegistry = module.EffectorRegistry;
            EffectorFactory = module.EffectorFactory;
            ExpressionRegistry = module.ExpressionRegistry;
            ExpressionEventEmitter = module.ExpressionEventEmitter;
            ExpressionManager = module.ExpressionManager;
            ExpressionResultFactory = module.ExpressionResultFactory;
            EVENT_HANDLER_TOKEN = module.EVENT_HANDLER_TOKEN;
            RepositoryAddEntityEventHandler = module.RepositoryAddEntityEventHandler;
            RepositoryRemoveEntityEventHandler = module.RepositoryRemoveEntityEventHandler;
            EntityValueChangedEventHandler = module.EntityValueChangedEventHandler;
            StateValueChangedEventHandler = module.StateValueChangedEventHandler;
            RepositoryLoadEventHandler = module.RepositoryLoadEventHandler;
            EntityUpdateEventHandler = module.EntityUpdateEventHandler;
            BindingDataAppendObjectEventHandler = module.BindingDataAppendObjectEventHandler;
            BindingDataValueChangeEventHandler = module.BindingDataValueChangeEventHandler;
            BindingDataRemoveObjectEventHandler = module.BindingDataRemoveObjectEventHandler;
            BindingDataLoadEventHandler = module.BindingDataLoadEventHandler;
            BindingDataSelectionChangedEventHandler = module.BindingDataSelectionChangedEventHandler;
            EventHandlerRegistry = module.EventHandlerRegistry;
            ExpressionEngineImpl = module.ExpressionEngineImpl;
            FrameEventBus = module.FrameEventBus;
            EventBus = module.EventBus;
            Subscription = module.Subscription;
            RestfulService = module.RestfulService;
            VARIABLE_PARSERS = module.VARIABLE_PARSERS;
            FrameIdVariableParser = module.FrameIdVariableParser;
            ɵa$5 = module.ɵa;
            EventParamVariableParser = module.EventParamVariableParser;
            DataVariableParser = module.DataVariableParser;
            UIStateVariableParser = module.UIStateVariableParser;
            StateMachineVariableParser = module.StateMachineVariableParser;
            CommandVariableParser = module.CommandVariableParser;
        }, function (module) {
            ChangeItemService = module.ChangeItemService;
            ListDataService = module.ListDataService;
            FilterService = module.FilterService;
            DataGridService = module.DataGridService;
            NavigationMiddlewareService = module.NavigationMiddlewareService;
            NavigationService = module.NavigationService;
            DataCheckService = module.DataCheckService;
            DialogService = module.DialogService;
            CommandService = module.CommandService;
            BeActionService = module.BeActionService;
            FormMessageService = module.FormMessageService;
            CardDataService = module.CardDataService;
            StateMachineService = module.StateMachineService;
            ValidationService = module.ValidationService;
            EndEditService = module.EndEditService;
            PaginationService = module.PaginationService;
            FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS = module.FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS;
            BackEndMessageHandler = module.BackEndMessageHandler;
            KeybindingService = module.KeybindingService;
            LocalizationService = module.LocalizationService;
            ApplicationParamService = module.ApplicationParamService;
            ComponentManagerService = module.ComponentManagerService;
            ExceptionHandler = module.ExceptionHandler;
            FARRIS_FORM_COMPONENTS = module.FARRIS_FORM_COMPONENTS;
            FocusInvalidService = module.FocusInvalidService;
            CommandServicesModule = module.CommandServicesModule;
            FormNotifyService = module.FormNotifyService;
            LanguageService = module.LanguageService;
            UIStateService = module.UIStateService;
            BindingDataService = module.BindingDataService;
            EntityTraversingService = module.EntityTraversingService;
            EntityManipulationService = module.EntityManipulationService;
            EntityAggregationService = module.EntityAggregationService;
            EntityListService = module.EntityListService;
            EntityService = module.EntityService;
            FormLoadingService = module.FormLoadingService;
            FormErrorService = module.FormErrorService;
            FilterConditionService = module.FilterConditionService;
            TreeDataService = module.TreeDataService;
            SubTreeDataService = module.SubTreeDataService;
            RuntimeFrameworkService = module.RuntimeFrameworkService;
            SubListDataService = module.SubListDataService;
            RemoveDataService = module.RemoveDataService;
            SaveDataService = module.SaveDataService;
            EditDataService = module.EditDataService;
            FilterConditionDataService = module.FilterConditionDataService;
            RemoteSummaryService = module.RemoteSummaryService;
            ApproveService = module.ApproveService;
            PrintService = module.PrintService;
            AttachmentDataService = module.AttachmentDataService;
            AttachmentService = module.AttachmentService;
            FileService = module.FileService;
            NavigationEventService = module.NavigationEventService;
            MenuStateService = module.MenuStateService;
            QuerystringService = module.QuerystringService;
            GridMiddlewareService = module.GridMiddlewareService;
            SidebarService = module.SidebarService;
            FarrisFormService = module.FarrisFormService;
            RouterService = module.RouterService;
            AuthorityService = module.AuthorityService;
            ɵb = module.ɵb;
            ɵc = module.ɵc;
            BatchEditService = module.BatchEditService;
            DiscussionGroupService = module.DiscussionGroupService;
            FormAttentionService = module.FormAttentionService;
            FeatureDataService = module.FeatureDataService;
            FeatureRepository = module.FeatureRepository;
            FeatureEditService = module.FeatureEditService;
            ExpressionService = module.ExpressionService;
            PopUpService = module.PopUpService;
            DirtyCheckingService = module.DirtyCheckingService;
            FormService = module.FormService;
            ViewModelService = module.ViewModelService;
            FormManifestService = module.FormManifestService;
            FormExpressionManifestService = module.FormExpressionManifestService;
            WorkFlowMessageHandler = module.WorkFlowMessageHandler;
            WorkFlowMessageService = module.WorkFlowMessageService;
            WorkFlowMessage = module.WorkFlowMessage;
            FormElementManifestService = module.FormElementManifestService;
            ElementManifestService = module.ElementManifestService;
            RuntimeFrameworkContextService = module.RuntimeFrameworkContextService;
            ɵa = module.ɵa;
            BindingPathService = module.BindingPathService;
            FormControlService = module.FormControlService;
            FrameContextService = module.FrameContextService;
            HideEventService = module.HideEventService;
            FormWizardService = module.FormWizardService;
            CheckService = module.CheckService;
            EventService = module.EventService;
            ParamService = module.ParamService;
            UserSettingsService = module.UserSettingsService;
        }, function (module) {
            VerifyDetailService = module.VerifyDetailService;
            VerifyDetailModule = module.VerifyDetailModule;
        }, function (module) {
            FrmCommonModule = module.FrmCommonModule;
            SessionService = module.SessionService;
            HttpService = module.HttpService;
            LanguageService$1 = module.LanguageService;
            CacheStorageAbstract = module.CacheStorageAbstract;
            CacheMemoryStorage = module.CacheMemoryStorage;
            CacheService = module.CacheService;
            WindowVariableService = module.WindowVariableService;
            TabEntityService = module.TabEntityService;
        }, function (module) {
            FrmI18nSettingService = module.FrmI18nSettingService;
            FrameworkService = module.FrameworkService;
            FrameworkVariableService = module.FrameworkVariableService;
            AppService = module.AppService;
            FrmEventBus = module.FrmEventBus;
            FuncsService = module.FuncsService;
            LoadingService$1 = module.LoadingService;
            CommonSharedModule = module.CommonSharedModule;
        }, function (module) {
            FarrisTooltipModule = module.FarrisTooltipModule;
            AttentionService = module.AttentionService;
            FInputTipsDirective = module.FInputTipsDirective;
        }, function (module) {
            GridModule = module.GridModule;
            GridComponent = module.GridComponent;
            BrowserSupportService = module.BrowserSupportService;
            SelectionService = module.SelectionService;
            GroupInfoService = module.GroupInfoService;
            GroupsService = module.GroupsService;
            ChangeNotificationService = module.ChangeNotificationService;
            DetailsService = module.DetailsService;
            EditService$1 = module.EditService$1;
            FilterService$1 = module.FilterService;
            PDFService = module.PDFService;
            ResponsiveService = module.ResponsiveService;
            ExcelService = module.ExcelService;
            ScrollSyncService = module.ScrollSyncService;
            DomEventsService = module.DomEventsService;
            ColumnResizingService = module.ColumnResizingService;
            ColumnReorderService = module.ColumnReorderService;
            ColumnInfoService = module.ColumnInfoService;
            NavigationService$1 = module.NavigationService;
            SortService = module.SortService;
            SharedModule = module.SharedModule;
            DragAndDropModule = module.DragAndDropModule;
            GroupModule = module.GroupModule;
            BodyModule = module.BodyModule;
            SharedFilterModule = module.SharedFilterModule;
            RowFilterModule = module.RowFilterModule;
            FilterMenuModule = module.FilterMenuModule;
            ColumnMenuModule = module.ColumnMenuModule;
            HeaderModule = module.HeaderModule;
            FooterModule = module.FooterModule;
            PagerModule = module.PagerModule;
        }, function (module) {
            DateInputsModule = module.DateInputsModule;
            DOMService = module.DOMService;
            CenturyViewService = module.CenturyViewService;
            DecadeViewService = module.DecadeViewService;
            MonthViewService = module.MonthViewService;
            YearViewService = module.YearViewService;
            WeekNamesService = module.WeekNamesService;
            NavigationService$2 = module.NavigationService;
            BusViewService = module.BusViewService;
            DOMService$1 = module.DOMService$1;
            HoursService = module.HoursService;
            MinutesService = module.MinutesService;
            SecondsService = module.SecondsService;
            DayPeriodService = module.DayPeriodService;
            EventsModule$1 = module.EventsModule;
            DateInputModule = module.DateInputModule;
            CalendarCommonModule = module.CalendarCommonModule;
            TemplatesModule = module.TemplatesModule;
            VirtualizationModule = module.VirtualizationModule;
            CalendarModule$1 = module.CalendarModule;
            DatePickerModule = module.DatePickerModule;
            MultiViewCalendarModule = module.MultiViewCalendarModule;
            CalendarsModule = module.CalendarsModule;
            TimePickerModule$1 = module.TimePickerModule;
            DateRangeModule = module.DateRangeModule;
            TOUCH_ENABLED = module.TOUCH_ENABLED;
            touchEnabled = module.touchEnabled;
        }, function (module) {
            CommonUtils = module.CommonUtils;
            FarrisCommonModule = module.FarrisCommonModule;
            RuntimeStateService = module.RuntimeStateService;
            IdService = module.IdService;
            OverLayHiddenService = module.OverLayHiddenService;
        }, function (module) {
            DateHelperModule = module.DateHelperModule;
            DateTimeHelperService = module.DateTimeHelperService;
        }, function (module) {
            DropDownsModule = module.DropDownsModule;
            SharedDirectivesModule = module.SharedDirectivesModule;
            SharedModule$1 = module.SharedModule;
            DropDownListModule = module.DropDownListModule;
            AutoCompleteModule = module.AutoCompleteModule;
            ComboBoxModule = module.ComboBoxModule;
            MultiSelectModule$1 = module.MultiSelectModule;
            TOUCH_ENABLED$1 = module.TOUCH_ENABLED;
            touchEnabled$1 = module.touchEnabled;
        }, function (module) {
            ButtonsModule = module.ButtonsModule;
            ButtonModule = module.ButtonModule;
            ButtonGroupModule = module.ButtonGroupModule;
            ListModule = module.ListModule;
            SplitButtonModule = module.SplitButtonModule;
            DropDownButtonModule = module.DropDownButtonModule;
        }, function (module) {
            InputsModule = module.InputsModule;
            EventsModule = module.EventsModule;
            NumericTextBoxModule = module.NumericTextBoxModule;
            TextBoxModule = module.TextBoxModule;
            DraggableModule = module.DraggableModule;
            SliderModule = module.SliderModule;
            SwitchModule$1 = module.SwitchModule;
            MaskedTextBoxModule = module.MaskedTextBoxModule;
        }, function (module) {
            IntlModule = module.IntlModule;
            IntlService = module.IntlService;
            CldrIntlService = module.CldrIntlService;
        }, function () {}, function (module) {
            ServerSideToken = module.ServerSideToken;
            LookupGridComponent = module.LookupGridComponent;
            LookupModule = module.LookupModule;
            LookupUtils = module.LookupUtils;
        }, function (module) {
            TreeTableModule = module.TreeTableModule;
            TreetableService = module.TreetableService;
            TTHotkeys = module.TTHotkeys;
        }, function (module) {
            FieldGroupModule = module.FieldGroupModule;
            ɵa$3 = module.ɵa;
        }, function (module) {
            FarrisTabsModule = module.FarrisTabsModule;
            NgbDropdownConfig = module.NgbDropdownConfig;
            NgbTooltipConfig = module.NgbTooltipConfig;
            TabService = module.TabService;
            TabConfig = module.TabConfig;
            NgbDropdownModule = module.NgbDropdownModule;
            NgbTooltipModule = module.NgbTooltipModule;
        }, function (module) {
            FarrisTagModule = module.FarrisTagModule;
        }, function (module) {
            FarrisSidebarModule = module.FarrisSidebarModule;
            FarrisSidebarService = module.FarrisSidebarService;
        }, function (module) {
            UploadDialogMoudle = module.UploadDialogMoudle;
            UploadDialogService = module.UploadDialogService;
            DownloadService = module.DownloadService;
            UploadService = module.UploadService;
            UploadModule = module.UploadModule;
        }, function (module) {
            FarrisSectionModule = module.FarrisSectionModule;
            FarrisSectionComponent = module.FarrisSectionComponent;
        }, function (module) {
            FarrisDatePickerModule = module.FarrisDatePickerModule;
        }, function (module) {
            FarrisTimeSpinnerModule = module.FarrisTimeSpinnerModule;
        }, function (module) {
            DatagridComponent = module.DatagridComponent;
            GRID_SETTINGS_HTTP = module.GRID_SETTINGS_HTTP;
            DatagridModule = module.DatagridModule;
            DatagridSmartFilterService = module.DatagridSmartFilterService;
            DatagridFacadeService = module.DatagridFacadeService;
            DatagridService = module.DatagridService;
            ɵt = module.ɵt;
            ValidatorMessagerService = module.ValidatorMessagerService;
            GRID_SETTINGS_SERVICE = module.GRID_SETTINGS_SERVICE;
            NgxPaginationModule = module.NgxPaginationModule;
            ScrollbarModule = module.ScrollbarModule;
            DatagridSmartFilterModule = module.DatagridSmartFilterModule;
            SCROLLBAR_CONFIG = module.SCROLLBAR_CONFIG;
            GRID_EDITORS = module.GRID_EDITORS;
            GRID_FILTER_ROW = module.GRID_FILTER_ROW;
        }, function (module) {
            WizardService = module.WizardService;
            WizardModule = module.WizardModule;
        }, function (module) {
            QuerySolutionModule = module.QuerySolutionModule;
            QUERYSOLUTION_HANDLER_TOKEN = module.QUERYSOLUTION_HANDLER_TOKEN;
            ɵa$2 = module.ɵa;
            ɵb$2 = module.ɵb;
            QuerySolutionComponent = module.QuerySolutionComponent;
        }, function (module) {
            FarrisButtonModule = module.FarrisButtonModule;
        }, function (module) {
            ListViewModule = module.ListViewModule;
        }, function (module) {
            TimePickerModule = module.TimePickerModule;
        }, function (module) {
            AngularDraggableModule = module.AngularDraggableModule;
        }, function (module) {
            SplitterModule = module.SplitterModule;
        }, function (module) {
            ListNavModule = module.ListNavModule;
        }, function (module) {
            TextModule = module.TextModule;
            TextComponent = module.TextComponent;
        }, function (module) {
            WFSubmiteService = module.WFSubmiteService;
            WFRuntimeModule = module.WFRuntimeModule;
            I18nService$1 = module.I18nService;
            TaskService$1 = module.TaskService;
            UserService = module.UserService;
        }, function (module) {
            MultiSelectModule = module.MultiSelectModule;
        }, function (module) {
            InputGroupModule = module.InputGroupModule;
        }, function (module) {
            ComboServerSideToken = module.ComboServerSideToken;
            ComboListModule = module.ComboListModule;
            ComboService = module.ComboService;
            ComboListComponent = module.ComboListComponent;
            ComboLocaleService = module.ComboLocaleService;
        }, function (module) {
            FarrisHtmlEditorModule = module.FarrisHtmlEditorModule;
            ɵb$4 = module.ɵb;
            defaultModules = module.defaultModules;
        }, function (module) {
            CloudprintService = module.CloudprintService;
            CloudPrintModule = module.CloudPrintModule;
            ɵa$1 = module.ɵa;
            ɵb$1 = module.ɵb;
            ɵc$1 = module.ɵc;
            ɵl = module.ɵl;
            CloudPrintAttachmentService = module.CloudPrintAttachmentService;
            ɵe = module.ɵe;
        }, function (module) {
            DatagridEditorsModule = module.DatagridEditorsModule;
            EditorProviders = module.EditorProviders;
            DatagridTextareaComponent = module.DatagridTextareaComponent;
            DatagridTextboxComponent = module.DatagridTextboxComponent;
            ɵa$6 = module.ɵa;
            ɵb$3 = module.ɵb;
            ɵc$2 = module.ɵc;
            ɵd$1 = module.ɵd;
            ɵe$1 = module.ɵe;
            ɵf$1 = module.ɵf;
            ɵg$1 = module.ɵg;
            ɵh$1 = module.ɵh;
            ɵi = module.ɵi;
            ɵj$1 = module.ɵj;
            ɵk = module.ɵk;
            DatagridEnumEditorComponent = module.DatagridEnumEditorComponent;
            DatagridFilterEditorComponent = module.DatagridFilterEditorComponent;
            DatagridSortEditorComponent = module.DatagridSortEditorComponent;
        }, function (module) {
            ViewChangeModule = module.ViewChangeModule;
            ViewChangeService = module.ViewChangeService;
            ViewChangeManageService = module.ViewChangeManageService;
        }, function (module) {
            SwitchModule = module.SwitchModule;
            SWITCH_OPTIONS = module.SWITCH_OPTIONS;
        }, function (module) {
            ListFilterModule = module.ListFilterModule;
            LISTFILTER_HANDLER_TOKEN = module.LISTFILTER_HANDLER_TOKEN;
            ConvertorService$2 = module.ConvertorService;
            SolutionService$2 = module.SolutionService;
            QuerySolutionService$1 = module.QuerySolutionService;
        }, function (module) {
            SimpleFilterModule = module.SimpleFilterModule;
            FilterService$2 = module.FilterService;
            ConvertorService$1 = module.ConvertorService;
            SolutionService$1 = module.SolutionService;
        }, function (module) {
            AvatarModule = module.AvatarModule;
        }, function (module) {
            CalendarModule = module.CalendarModule;
        }, function (module) {
            WFFlowchartService = module.WFFlowchartService;
            UiFlowchartModule = module.UiFlowchartModule;
            UiFlowchartService = module.UiFlowchartService;
        }, function (module) {
            NumberSpinnerModule = module.NumberSpinnerModule;
        }, function (module) {
            ComboLookupModule = module.ComboLookupModule;
            ComboLookupComponent = module.ComboLookupComponent;
        }, function (module) {
            ScrollspyModule = module.ScrollspyModule;
            FarrisScrollSpyService = module.FarrisScrollSpyService;
        }, function (module) {
            FileListModule = module.FileListModule;
            FileViewerService = module.FileViewerService;
            ɵj = module.ɵj;
            ɵs = module.ɵs;
            ɵn = module.ɵn;
            ɵu = module.ɵu;
            ɵv = module.ɵv;
            ɵo = module.ɵo;
            ɵz = module.ɵz;
            ɵd = module.ɵd;
            ɵa$4 = module.ɵa;
            ɵy = module.ɵy;
            ɵf = module.ɵf;
            ɵh = module.ɵh;
            ɵbe = module.ɵbe;
            ɵg = module.ɵg;
            ɵt$1 = module.ɵt;
            ɵbg = module.ɵbg;
            ɵbh = module.ɵbh;
        }, function (module) {
            LanguageTextboxModule = module.LanguageTextboxModule;
        }, function (module) {
            DynamicControlGroupModule = module.DynamicControlGroupModule;
        }, function (module) {
            BatchEditDialogModule = module.BatchEditDialogModule;
            BatchEditDialogService = module.BatchEditDialogService;
        }, function (module) {
            DatagridFilterRowModule = module.DatagridFilterRowModule;
            FilterRowComponent = module.FilterRowComponent;
        }, function (module) {
            DatagridSettingsModule = module.DatagridSettingsModule;
            DatagridSettingsService = module.DatagridSettingsService;
        }, function (module) {
            FarrisFooterModule = module.FarrisFooterModule;
        }, function (module) {
            DiscussionGroupModule = module.DiscussionGroupModule;
            DiscussionListService = module.DiscussionListService;
        }, function (module) {
            NavModule = module.NavModule;
        }, function (module) {
            TagsModule = module.TagsModule;
        }, function (module) {
            EditorModule = module.EditorModule;
            EditorService = module.EditorService;
            TINYMCE_SCRIPT_SRC = module.TINYMCE_SCRIPT_SRC;
        }, function (module) {
            FfileuploadAdaptUnifileModule = module.FfileuploadAdaptUnifileModule;
            FFileUploadAdaptUnifileConfigService = module.FFileUploadAdaptUnifileConfigService;
            FFileUploadAdaptUnifileConfigToken = module.FFileUploadAdaptUnifileConfigToken;
            FfileuploadAdaptUnifileService = module.FfileuploadAdaptUnifileService;
            FfilepreviewAdaptUnifileService = module.FfilepreviewAdaptUnifileService;
        }, function (module) {
            FEHeaderFooterModule = module.FEHeaderFooterModule;
        }, function (module) {
            FEPageModalModule = module.FEPageModalModule;
            FEPageModalService = module.FEPageModalService;
        }, function (module) {
            FeatureEditorModule = module.FeatureEditorModule;
            FeatureEditorService = module.FeatureEditorService;
            I18nService = module.I18nService;
        }, function (module) {
            FEScrollCollapsibleAreaModule = module.FEScrollCollapsibleAreaModule;
            FEScrollCollapsibleAreaService = module.FEScrollCollapsibleAreaService;
        }, function (module) {
            ActivatedRoute = module.ActivatedRoute;
            Router = module.Router;
            RouterModule = module.RouterModule;
            ɵangular_packages_router_router_a = module.ɵangular_packages_router_router_a;
            ɵEmptyOutletComponent = module.ɵEmptyOutletComponent;
            RouterOutlet = module.RouterOutlet;
            ChildrenOutletContexts = module.ChildrenOutletContexts;
            ROUTES = module.ROUTES;
        }, function (module) {
            LoadingComponentNgFactory = module.LoadingComponentNgFactory;
        }, function (module) {
            TooltipComponentNgFactory = module.TooltipComponentNgFactory;
        }, function (module) {
            ModalBackdropComponentNgFactory = module.ModalBackdropComponentNgFactory;
            ModalContainerComponentNgFactory = module.ModalContainerComponentNgFactory;
        }, function (module) {
            MessagerComponentNgFactory = module.MessagerComponentNgFactory;
        }, function (module) {
            NotifyContainerComponentNgFactory = module.NotifyContainerComponentNgFactory;
        }, function (module) {
            PopoverContainerComponentNgFactory = module.PopoverContainerComponentNgFactory;
        }, function (module) {
            SingleListComponentNgFactory = module.SingleListComponentNgFactory;
        }, function (module) {
            PopupComponentNgFactory = module.PopupComponentNgFactory;
        }, function (module) {
            ɵbNgFactory = module.ɵbNgFactory;
            ɵiNgFactory = module.ɵiNgFactory;
            ɵwNgFactory = module.ɵwNgFactory;
            ɵbfNgFactory = module.ɵbfNgFactory;
            ɵcNgFactory = module.ɵcNgFactory;
            ɵeNgFactory = module.ɵeNgFactory;
            ɵbbNgFactory = module.ɵbbNgFactory;
            ɵbcNgFactory = module.ɵbcNgFactory;
            FileListComponentNgFactory = module.FileListComponentNgFactory;
        }, function (module) {
            WfApprovalLogsComponentNgFactory = module.WfApprovalLogsComponentNgFactory;
        }, function (module) {
            TimePickerPanelComponentNgFactory = module.TimePickerPanelComponentNgFactory;
        }, function (module) {
            CalendarComponentNgFactory = module.CalendarComponentNgFactory;
        }, function (module) {
            FarrisContextMenuComponentNgFactory = module.FarrisContextMenuComponentNgFactory;
        }, function (module) {
            SearchPanelComponentNgFactory = module.SearchPanelComponentNgFactory;
            SearchFieldPanelComponentNgFactory = module.SearchFieldPanelComponentNgFactory;
        }, function (module) {
            DataTableComponentNgFactory = module.DataTableComponentNgFactory;
        }, function (module) {
            TreeTableComponentNgFactory = module.TreeTableComponentNgFactory;
        }, function (module) {
            LookupLeftComponentNgFactory = module.LookupLeftComponentNgFactory;
            LookupTabsComponentNgFactory = module.LookupTabsComponentNgFactory;
            LookupQuickSelectPanelComponentNgFactory = module.LookupQuickSelectPanelComponentNgFactory;
            LookupAdvancedLayoutComponentNgFactory = module.LookupAdvancedLayoutComponentNgFactory;
            LookupFilterBarComponentNgFactory = module.LookupFilterBarComponentNgFactory;
        }, function (module) {
            FilterPanelComponentNgFactory = module.FilterPanelComponentNgFactory;
        }, function (module) {
            NgbTooltipWindowNgFactory = module.NgbTooltipWindowNgFactory;
        }, function (module) {
            ɵaNgFactory = module.ɵaNgFactory;
        }, function (module) {
            UIFlowchartComponentNgFactory = module.UIFlowchartComponentNgFactory;
        }, function (module) {
            LanguageTextPanelComponentNgFactory = module.LanguageTextPanelComponentNgFactory;
        }, function (module) {
            EnumEditorComponentNgFactory = module.EnumEditorComponentNgFactory;
        }, function (module) {
            FilterEditorComponentNgFactory = module.FilterEditorComponentNgFactory;
        }, function (module) {
            SortEditorComponentNgFactory = module.SortEditorComponentNgFactory;
        }, function (module) {
            ɵlNgFactory = module.ɵlNgFactory;
            DatagridTextboxComponentNgFactory = module.DatagridTextboxComponentNgFactory;
            DatagridTextareaComponentNgFactory = module.DatagridTextareaComponentNgFactory;
            ɵaNgFactory$1 = module.ɵaNgFactory;
            ɵbNgFactory$1 = module.ɵbNgFactory;
            ɵcNgFactory$1 = module.ɵcNgFactory;
            ɵdNgFactory = module.ɵdNgFactory;
            ɵeNgFactory$1 = module.ɵeNgFactory;
            ɵfNgFactory = module.ɵfNgFactory;
            ɵgNgFactory = module.ɵgNgFactory;
            ɵhNgFactory = module.ɵhNgFactory;
            ɵiNgFactory$1 = module.ɵiNgFactory;
            ɵjNgFactory = module.ɵjNgFactory;
            ɵkNgFactory = module.ɵkNgFactory;
            DatagridEnumEditorComponentNgFactory = module.DatagridEnumEditorComponentNgFactory;
            DatagridSortEditorComponentNgFactory = module.DatagridSortEditorComponentNgFactory;
            DatagridFilterEditorComponentNgFactory = module.DatagridFilterEditorComponentNgFactory;
        }, function (module) {
            TaskExecuteComponentNgFactory = module.TaskExecuteComponentNgFactory;
            TaskAssigninfoComponentNgFactory = module.TaskAssigninfoComponentNgFactory;
            ProcessSelectorComponentNgFactory = module.ProcessSelectorComponentNgFactory;
            AssigneeInfoComponentNgFactory = module.AssigneeInfoComponentNgFactory;
            TaskCommentComponentNgFactory = module.TaskCommentComponentNgFactory;
            CommentManageComponentNgFactory = module.CommentManageComponentNgFactory;
        }, function (module) {
            VerifyDetailComponentNgFactory = module.VerifyDetailComponentNgFactory;
        }, function (module) {
            StringFilterCellComponentNgFactory = module.StringFilterCellComponentNgFactory;
            NumericFilterCellComponentNgFactory = module.NumericFilterCellComponentNgFactory;
            BooleanFilterCellComponentNgFactory = module.BooleanFilterCellComponentNgFactory;
            DateFilterCellComponentNgFactory = module.DateFilterCellComponentNgFactory;
            StringFilterMenuComponentNgFactory = module.StringFilterMenuComponentNgFactory;
            NumericFilterMenuComponentNgFactory = module.NumericFilterMenuComponentNgFactory;
            DateFilterMenuComponentNgFactory = module.DateFilterMenuComponentNgFactory;
            BooleanFilterMenuComponentNgFactory = module.BooleanFilterMenuComponentNgFactory;
        }, function (module) {
            FileUploadComponentNgFactory = module.FileUploadComponentNgFactory;
            UploadDialogComponentNgFactory = module.UploadDialogComponentNgFactory;
        }, function (module) {
            ɵbNgFactory$2 = module.ɵbNgFactory;
            QueryConditionComponentNgFactory = module.QueryConditionComponentNgFactory;
        }, function (module) {
            OrganizationSelectorComponentNgFactory = module.OrganizationSelectorComponentNgFactory;
            GridOrganizationSelectorComponentNgFactory = module.GridOrganizationSelectorComponentNgFactory;
        }, function (module) {
            View_QuerySolutionComponent_0 = module.View_QuerySolutionComponent_0;
            RenderType_QuerySolutionComponent = module.RenderType_QuerySolutionComponent;
            ɵcNgFactory$2 = module.ɵcNgFactory;
            ɵeNgFactory$2 = module.ɵeNgFactory;
        }, function (module) {
            ProcessSelectorComponentNgFactory$1 = module.ProcessSelectorComponentNgFactory;
            WfWorkitemHandleComponentNgFactory = module.WfWorkitemHandleComponentNgFactory;
            UserHelperComponentNgFactory = module.UserHelperComponentNgFactory;
            TaskAssignComponentNgFactory = module.TaskAssignComponentNgFactory;
            TaskSignaddComponentNgFactory = module.TaskSignaddComponentNgFactory;
            TaskTransferComponentNgFactory = module.TaskTransferComponentNgFactory;
            ɵaNgFactory$2 = module.ɵaNgFactory;
        }, function (module) {
            FilterRowComponentNgFactory = module.FilterRowComponentNgFactory;
            FilterTextboxComponentNgFactory = module.FilterTextboxComponentNgFactory;
            FilterCheckboxComponentNgFactory = module.FilterCheckboxComponentNgFactory;
            ConditionEditorComponentNgFactory = module.ConditionEditorComponentNgFactory;
            FilterDatalistComponentNgFactory = module.FilterDatalistComponentNgFactory;
            FilterRowPanelComponentNgFactory = module.FilterRowPanelComponentNgFactory;
            FilterRowEditorComponentNgFactory = module.FilterRowEditorComponentNgFactory;
            FilterSelectComponentNgFactory = module.FilterSelectComponentNgFactory;
        }, function (module) {
            ɵdNgFactory$1 = module.ɵdNgFactory;
            ɵfNgFactory$1 = module.ɵfNgFactory;
            ɵgNgFactory$1 = module.ɵgNgFactory;
            ɵhNgFactory$1 = module.ɵhNgFactory;
            ɵiNgFactory$2 = module.ɵiNgFactory;
        }, function (module) {
            ɵbNgFactory$3 = module.ɵbNgFactory;
            ɵcNgFactory$3 = module.ɵcNgFactory;
            ɵdNgFactory$2 = module.ɵdNgFactory;
            ɵeNgFactory$3 = module.ɵeNgFactory;
            ɵfNgFactory$2 = module.ɵfNgFactory;
            ɵgNgFactory$2 = module.ɵgNgFactory;
            ɵhNgFactory$2 = module.ɵhNgFactory;
        }, function (module) {
            BatchEditDialogComponentNgFactory = module.BatchEditDialogComponentNgFactory;
            ResultConfirmComponentNgFactory = module.ResultConfirmComponentNgFactory;
        }, function (module) {
            DiscussionPersonnelComponentNgFactory = module.DiscussionPersonnelComponentNgFactory;
        }, function (module) {
            MultiDownloadInfoComponentNgFactory = module.MultiDownloadInfoComponentNgFactory;
            PreviewTextboxComponentNgFactory = module.PreviewTextboxComponentNgFactory;
            PreviewComboListComponentNgFactory = module.PreviewComboListComponentNgFactory;
        }, function (module) {
            DatagridSettingsComponentNgFactory = module.DatagridSettingsComponentNgFactory;
            SimpleColumnsComponentNgFactory = module.SimpleColumnsComponentNgFactory;
            NewSchemeComponentNgFactory = module.NewSchemeComponentNgFactory;
            SchemeListComponentNgFactory = module.SchemeListComponentNgFactory;
            NewHeaderFormComponentNgFactory = module.NewHeaderFormComponentNgFactory;
            SetColumnsComponentNgFactory = module.SetColumnsComponentNgFactory;
            PreviewMultiHeadersComponentNgFactory = module.PreviewMultiHeadersComponentNgFactory;
        }, function (module) {
            FEPageModalComponentNgFactory = module.FEPageModalComponentNgFactory;
            FEModalBackdropComponentNgFactory = module.FEModalBackdropComponentNgFactory;
            ɵaNgFactory$3 = module.ɵaNgFactory;
        }, function (module) {
            FeatureEditorComponentNgFactory = module.FeatureEditorComponentNgFactory;
        }, function (module) {
            ConvertorService = module.ConvertorService;
            SolutionService = module.SolutionService;
            StateService = module.StateService;
            QueryConditionModule = module.QueryConditionModule;
        }, function (module) {
            BsModalService = module.BsModalService;
            ModalModule = module.ModalModule;
        }, function (module) {
            LocaleService = module.LocaleService;
            FARRIS_LOCAL_CUSTOM_DATA = module.FARRIS_LOCAL_CUSTOM_DATA;
            LocaleModule = module.LocaleModule;
        }, function (module) {
            View_FarrisSectionComponent_0 = module.View_FarrisSectionComponent_0;
            RenderType_FarrisSectionComponent = module.RenderType_FarrisSectionComponent;
        }, function (module) {
            View_ResponseToolbarComponent_0 = module.View_ResponseToolbarComponent_0;
            RenderType_ResponseToolbarComponent = module.RenderType_ResponseToolbarComponent;
        }, function (module) {
            View_DatagridComponent_0 = module.View_DatagridComponent_0;
            RenderType_DatagridComponent = module.RenderType_DatagridComponent;
        }, function (module) {
            DialogService$1 = module.DialogService;
            FarrisDialogModule = module.FarrisDialogModule;
        }, function (module) {
            WfTaskHandlerService = module.WfTaskHandlerService;
            TaskService = module.TaskService;
            I18nService$2 = module.I18nService;
            WfTaskHandlerModule = module.WfTaskHandlerModule;
        }, function (module) {
            View_TextComponent_0 = module.View_TextComponent_0;
            RenderType_TextComponent = module.RenderType_TextComponent;
        }, function (module) {
            NumberHelperService = module.NumberHelperService;
            NumberHelperModule = module.NumberHelperModule;
        }, function (module) {
            View_ValidationMessageComponent_0 = module.View_ValidationMessageComponent_0;
            RenderType_ValidationMessageComponent = module.RenderType_ValidationMessageComponent;
        }, function (module) {
            View_ComboLookupComponent_0 = module.View_ComboLookupComponent_0;
            RenderType_ComboLookupComponent = module.RenderType_ComboLookupComponent;
        }, function (module) {
            View_ComboListComponent_0 = module.View_ComboListComponent_0;
            RenderType_ComboListComponent = module.RenderType_ComboListComponent;
        }, function (module) {
            LocalizationService$1 = module.LocalizationService;
        }, function (module) {
            PositioningService = module.PositioningService;
        }, function (module) {
            ComponentLoaderFactory = module.ComponentLoaderFactory;
        }, function (module) {
            PaginationService$1 = module.PaginationService;
            PaginationModule = module.PaginationModule;
        }, function (module) {
            PopoverConfig = module.PopoverConfig;
            PopoverModule = module.PopoverModule;
        }, function (module) {
            ColumnFormatService = module.ColumnFormatService;
            DataColumnModule = module.DataColumnModule;
        }, function (module) {
            PopupService = module.PopupService;
            POPUP_CONTAINER = module.POPUP_CONTAINER;
            PopupModule = module.PopupModule;
        }, function (module) {
            WindowContainerService = module.WindowContainerService;
            WindowService = module.WindowService;
        }, function (module) {
            WfApprovalLogsService = module.WfApprovalLogsService;
            WfApprovalLogsModule = module.WfApprovalLogsModule;
        }, function (module) {
            FarrisContextMenuService = module.FarrisContextMenuService;
            FarrisContextMenuModule = module.FarrisContextMenuModule;
        }, function (module) {
            ResizeService = module.ResizeService;
        }, function (module) {
            QuerySolutionService = module.QuerySolutionService;
            FilterConditionModule = module.FilterConditionModule;
        }, function (module) {
            ResizeBatchService = module.ResizeBatchService;
            ResizeSensorModule = module.ResizeSensorModule;
        }, function (module) {
            BasePathService = module.BasePathService;
            GSPFrameworkCommonService = module.GSPFrameworkCommonService;
            FarrisRTFModule = module.FarrisRTFModule;
        }, function (module) {
            TaskCommentService = module.TaskCommentService;
            TaskCommentUIState = module.TaskCommentUIState;
            TaskCommentViewModel = module.TaskCommentViewModel;
            I18nService$3 = module.I18nService;
            TaskCommentRepository = module.TaskCommentRepository;
            WFCommentModule = module.WFCommentModule;
        }, function (module) {
            UploadServerService = module.UploadServerService;
            FFileUploaderService = module.FFileUploaderService;
            FFileUploadModule = module.FFileUploadModule;
            FFileUploadAPIServiceToken = module.FFileUploadAPIServiceToken;
        }, function (module) {
            PerfectScrollbarModule = module.PerfectScrollbarModule;
        }, function (module) {
            FAreaResponseModule = module.FAreaResponseModule;
        }, function (module) {
            DataTableModule = module.DataTableModule;
        }, function (module) {
            DatalistModule = module.DatalistModule;
        }, function (module) {
            LayoutModule$1 = module.LayoutModule;
        }, function (module) {
            FDropdownDirectiveTypeModule = module.FDropdownDirectiveTypeModule;
        }, function (module) {
            SearchBoxModule = module.SearchBoxModule;
        }, function (module) {
            FilterPanelModule = module.FilterPanelModule;
        }, function (module) {
            TaskImplApiModule = module.TaskImplApiModule;
        }, function (module) {
            WfSignModule = module.WfSignModule;
        }, function (module) {
            EnumEditorModule = module.EnumEditorModule;
        }, function (module) {
            FilterModule = module.FilterModule;
        }, function (module) {
            SorterModule = module.SorterModule;
        }, function (module) {
            ProgressModule = module.ProgressModule;
        }, function (module) {
            ProgressStepModule = module.ProgressStepModule;
        }, function (module) {
            OrganizationSelectorModule = module.OrganizationSelectorModule;
        }, function (module) {
            FarrisPanelModule = module.FarrisPanelModule;
        }, function (module) {
            TreeModule = module.TreeModule;
        }],
        execute: function () {

            function createTranslateLoader(http, version) {
                var versionSuffix = "";
                if (version) {
                    versionSuffix = "?v=" + version;
                }
                return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgcxgl-front/dgyjylinemanagementfromz/i18n/', '.json' + versionSuffix);
            }
            var lang = { "zh-CHS": { "button-view": "查看", "toolBarItem-abgm": "按钮", "momFeature_37b1c26d_ite2": "产线特征信息", "GridField/momFeature_37b1c26d_ite2/enumData/0": "没有特殊处理", "GridField/momFeature_37b1c26d_ite2/enumData/1": "代表在0.5-1M 时先切第一段", "GridField/momFeature_37b1c26d_ite2/enumData/2": "代表切完后再完全其他工序", "momIsSawing_8f4fd444_183p": "可同时锯切两根", "GridField/momIsSawing_8f4fd444_183p/enumData/0": "是", "GridField/momIsSawing_8f4fd444_183p/enumData/1": "否", "momSawingOnelength_bf5fd788_8m6m": "是否锯切第一段可允许长度在0.5-1m", "GridField/momSawingOnelength_bf5fd788_8m6m/enumData/0": "是", "GridField/momSawingOnelength_bf5fd788_8m6m/enumData/1": "否", "momProductionlinebpan_524b22be_0p26": "产线所属跨", "GridField/momProductionlinebpan_524b22be_0p26/enumData/0": "5跨", "GridField/momProductionlinebpan_524b22be_0p26/enumData/1": "7跨", "momXBK_MomXBK_MomReservoirAreaName_bdc313c5_2quu": "线边库", "root-component": "", "root-layout": "", "query-scheme-section": "", "Section/query-scheme-section/mainTitle": "主标题", "Section/query-scheme-section/subTitle": "", "query-scheme-1": "默认筛选方案", "QueryScheme/query-scheme-1/filterText": "筛选", "QueryScheme/query-scheme-1/801efc5c-7cef-47ff-ac05-67dba79c6df4": "主键", "QueryScheme/query-scheme-1/801efc5c-7cef-47ff-ac05-67dba79c6df4/placeHolder": "", "QueryScheme/query-scheme-1/13658bcf-08cf-4deb-ad4a-f22813dc91e7": "版本", "QueryScheme/query-scheme-1/13658bcf-08cf-4deb-ad4a-f22813dc91e7/placeHolder": "", "QueryScheme/query-scheme-1/f29e48f8-95ee-4d68-baee-a7f99be22c35": "产线编码", "QueryScheme/query-scheme-1/f29e48f8-95ee-4d68-baee-a7f99be22c35/placeHolder": "", "QueryScheme/query-scheme-1/9f47adb9-f54c-4236-9e58-074d04073e25": "产线名称", "QueryScheme/query-scheme-1/9f47adb9-f54c-4236-9e58-074d04073e25/placeHolder": "", "QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415": "生产类型", "QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/placeHolder": "", "QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/control/enumValues/0": "连续生产", "QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/control/enumValues/1": "不连续生产", "QueryScheme/query-scheme-1/30b90229-55f0-4fd1-9658-e2011cdea52f": "工作中心", "QueryScheme/query-scheme-1/30b90229-55f0-4fd1-9658-e2011cdea52f/placeHolder": "", "QueryScheme/query-scheme-1/c7d95c21-e38f-4b2c-ad43-ca08e837a12b": "工作中心名称", "QueryScheme/query-scheme-1/c7d95c21-e38f-4b2c-ad43-ca08e837a12b/placeHolder": "", "QueryScheme/query-scheme-1/2bb3ecb9-2859-4de2-9c8d-1f7775fa00ea": "备用字段1", "QueryScheme/query-scheme-1/2bb3ecb9-2859-4de2-9c8d-1f7775fa00ea/placeHolder": "", "QueryScheme/query-scheme-1/bae0c9ca-4acf-4cde-83d5-f5f2f8240fe9": "备用字段2", "QueryScheme/query-scheme-1/bae0c9ca-4acf-4cde-83d5-f5f2f8240fe9/placeHolder": "", "QueryScheme/query-scheme-1/77ada469-79ad-4275-9ecf-7c7a6d2cfbcc": "备用字段3", "QueryScheme/query-scheme-1/77ada469-79ad-4275-9ecf-7c7a6d2cfbcc/placeHolder": "", "QueryScheme/query-scheme-1/a5462137-187a-4c7d-a1fd-699963e5bfbb": "备用字段4", "QueryScheme/query-scheme-1/a5462137-187a-4c7d-a1fd-699963e5bfbb/placeHolder": "", "QueryScheme/query-scheme-1/771445d5-1cea-4d81-99a0-7fed554ff00a": "备用字段5", "QueryScheme/query-scheme-1/771445d5-1cea-4d81-99a0-7fed554ff00a/placeHolder": "", "QueryScheme/query-scheme-1/4e16e41d-d302-4958-945d-6d8ab35293c3": "备用字段6", "QueryScheme/query-scheme-1/4e16e41d-d302-4958-945d-6d8ab35293c3/placeHolder": "", "QueryScheme/query-scheme-1/06536e8d-5067-4fb5-b028-af58332a1dc6": "备用字段7", "QueryScheme/query-scheme-1/06536e8d-5067-4fb5-b028-af58332a1dc6/placeHolder": "", "QueryScheme/query-scheme-1/1e7a2b14-593f-441e-9daa-11982081dbe6": "备用字段8", "QueryScheme/query-scheme-1/1e7a2b14-593f-441e-9daa-11982081dbe6/placeHolder": "", "QueryScheme/query-scheme-1/7d0d4c9b-7469-44b4-89ad-34ac39187f03": "备用字段9", "QueryScheme/query-scheme-1/7d0d4c9b-7469-44b4-89ad-34ac39187f03/placeHolder": "", "QueryScheme/query-scheme-1/617061d0-dbbb-4641-927f-177c0b3f1fea": "备用字段10", "QueryScheme/query-scheme-1/617061d0-dbbb-4641-927f-177c0b3f1fea/placeHolder": "", "QueryScheme/query-scheme-1/0409b66a-cbd0-415b-b9b5-2dd85c02e3d8": "创建人", "QueryScheme/query-scheme-1/0409b66a-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder": "", "QueryScheme/query-scheme-1/0409b66a-1961-459e-8e08-c613ea144d1c": "创建时间", "QueryScheme/query-scheme-1/0409b66a-1961-459e-8e08-c613ea144d1c/placeHolder": "", "QueryScheme/query-scheme-1/0409b66a-db7d-4441-a911-2d11ca7e8a44": "最后修改人", "QueryScheme/query-scheme-1/0409b66a-db7d-4441-a911-2d11ca7e8a44/placeHolder": "", "QueryScheme/query-scheme-1/0409b66a-495b-4f29-a8fa-30644dd72fe6": "最后修改时间", "QueryScheme/query-scheme-1/0409b66a-495b-4f29-a8fa-30644dd72fe6/placeHolder": "", "QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1": "数据状态(0:有效，1:无效)", "QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1/placeHolder": "", "QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1/control/enumValues/true": "true", "QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1/control/enumValues/false": "false", "QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622": "车间编码", "QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/placeHolder": "", "QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/control/enumValues/0": "A102", "QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/control/enumValues/1": "A102_2", "page-header": "", "header-nav": "", "header-title-container": "", "page-header-title": "", "title": "产线管理页面", "page-header-toolbar": "", "button-add": "新增", "button-edit": "编辑", "button-delete": "批量删除", "page-main": "", "data-grid-component-ref": "", "modalcontainer_7687": "", "data-grid-component": "", "data-grid-section": "", "Section/data-grid-section/mainTitle": "", "Section/data-grid-section/subTitle": "", "dataGrid": "", "DataGrid/dataGrid/lineNumberTitle": "", "DataGrid/dataGrid/OperateEditButton": "编辑", "DataGrid/dataGrid/OperateDeleteButton": "删除", "DataGrid/dataGrid/OperateColumn": "操作", "momLineCode_f29e48f8_ekcs": "产线编码", "momLineName_9f47adb9_97jc": "产线名称", "momStore_MomStore_MomReservoirAreaName_23668c84_1630": "库区名称", "momWorkCenterName_MomWorkCenterName_MomWorkCenterName_c7d95c21_031m": "工作中心名称", "momProductionType_ef01a8c8_rjlm": "生产类型", "GridField/momProductionType_ef01a8c8_rjlm/enumData/0": "连续生产", "GridField/momProductionType_ef01a8c8_rjlm/enumData/1": "不连续生产", "momLineMethod_59b60582_svhg": "产线方式", "GridField/momLineMethod_59b60582_svhg/enumData/0": "手动", "GridField/momLineMethod_59b60582_svhg/enumData/1": "自动", "momLineState_ff0258a7_8hy0": "产线状态", "GridField/momLineState_ff0258a7_8hy0/enumData/1": "运行中", "GridField/momLineState_ff0258a7_8hy0/enumData/2": "已暂停", "momLineType_17ba2809_7puc": "产线类型", "GridField/momLineType_17ba2809_7puc/enumData/1": "备料设备", "GridField/momLineType_17ba2809_7puc/enumData/2": "对接焊设备", "GridField/momLineType_17ba2809_7puc/enumData/3": "弯管设备", "GridField/momLineType_17ba2809_7puc/enumData/4": "装配设备", "workshopCode_ddb0a2bf_ovnj": "车间编码", "GridField/workshopCode_ddb0a2bf_ovnj/enumData/0": "A102", "GridField/workshopCode_ddb0a2bf_ovnj/enumData/1": "A102_2", "momCreateEdit_CreatedBy_0409b66a_2fb7": "创建人", "momCreateEdit_CreatedOn_0409b66a_tx89": "创建时间", "momCreateEdit_LastChangedBy_0409b66a_5uen": "最后修改人", "momCreateEdit_LastChangedOn_0409b66a_ct0j": "最后修改时间", "modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_button-add": "新增", "modalcontainer_7687_dgyjylinemanagementfromt_button-edit": "编辑", "modalcontainer_7687_dgyjylinemanagementfromt_momBy1_7b95f886_f4x2": "备用字段1", "modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momBy1_7b95f886_f4x2/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_momBy1_7b95f886_uj9z": "备用字段1", "modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momBy1_7b95f886_uj9z/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_momBy2_016f022e_gsh7": "备用字段2", "modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momBy2_016f022e_gsh7/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_momXBK_MomXBK_MomReservoirAreaName_6284d758_jzf6": "线边库", "modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momXBK_MomXBK_MomReservoirAreaName_6284d758_jzf6/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momXBK_MomXBK_MomReservoirAreaName_6284d758_jzf6/dialogTitle": "", "modalcontainer_7687_dgyjylinemanagementfromt_root-component": "", "modalcontainer_7687_dgyjylinemanagementfromt_root-layout": "", "modalcontainer_7687_dgyjylinemanagementfromt_page-header": "", "modalcontainer_7687_dgyjylinemanagementfromt_header-nav": "", "modalcontainer_7687_dgyjylinemanagementfromt_header-title-container": "", "modalcontainer_7687_dgyjylinemanagementfromt_page-header-title": "", "modalcontainer_7687_dgyjylinemanagementfromt_title": "产线管理维护", "modalcontainer_7687_dgyjylinemanagementfromt_page-header-toolbar": "", "modalcontainer_7687_dgyjylinemanagementfromt_button-save": "保存", "modalcontainer_7687_dgyjylinemanagementfromt_button-cancel": "取消", "modalcontainer_7687_dgyjylinemanagementfromt_main-container": "", "modalcontainer_7687_dgyjylinemanagementfromt_like-card-container": "", "modalcontainer_7687_dgyjylinemanagementfromt_basic-form-component-ref": "", "modalcontainer_7687_dgyjylinemanagementfromt_basic-form-component": "", "modalcontainer_7687_dgyjylinemanagementfromt_basic-form-section": "", "modalcontainer_7687_dgyjylinemanagementfromt_Section/basic-form-section/mainTitle": "基本信息", "modalcontainer_7687_dgyjylinemanagementfromt_Section/basic-form-section/subTitle": "", "modalcontainer_7687_dgyjylinemanagementfromt_basic-form-layout": "", "modalcontainer_7687_dgyjylinemanagementfromt_momLineCode_6bd0d227_ihes": "产线编码", "modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momLineCode_6bd0d227_ihes/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_momLineName_51b34e7a_2afc": "产线名称", "modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momLineName_51b34e7a_2afc/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m": "工作中心名称", "modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/dialogTitle": "", "modalcontainer_7687_dgyjylinemanagementfromt_momProductionType_ac9bd51a_wah9": "生产类型", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionType_ac9bd51a_wah9/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionType_ac9bd51a_wah9/enumData/0": "连续生产", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionType_ac9bd51a_wah9/enumData/1": "不连续生产", "modalcontainer_7687_dgyjylinemanagementfromt_momLineMethod_8a1b0be4_srxe": "产线方式", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineMethod_8a1b0be4_srxe/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineMethod_8a1b0be4_srxe/enumData/0": "手动", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineMethod_8a1b0be4_srxe/enumData/1": "自动", "modalcontainer_7687_dgyjylinemanagementfromt_momLineType_da218704_bniv": "产线类型", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/1": "备料设备", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/2": "对接焊设备", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/3": "弯管设备", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/4": "装配设备", "modalcontainer_7687_dgyjylinemanagementfromt_momFeature_7d19d85e_0ib6": "产线特征信息", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/enumData/0": "没有特殊处理", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/enumData/1": "代表在0.5-1M 时先切第一段", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/enumData/2": "代表切完后再完全其他工序", "modalcontainer_7687_dgyjylinemanagementfromt_momProductionlinebpan_cb09f20b_kvbp": "产线所属跨", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionlinebpan_cb09f20b_kvbp/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionlinebpan_cb09f20b_kvbp/enumData/0": "5跨", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionlinebpan_cb09f20b_kvbp/enumData/1": "7跨", "modalcontainer_7687_dgyjylinemanagementfromt_momIsSawing_20fd8fc7_uq8k": "可同时锯切两根", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momIsSawing_20fd8fc7_uq8k/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momIsSawing_20fd8fc7_uq8k/enumData/0": "是", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momIsSawing_20fd8fc7_uq8k/enumData/1": "否", "modalcontainer_7687_dgyjylinemanagementfromt_momSawingOnelength_0d4d880b_lg0c": "是否锯切第一段可允许长度在0.5-1m", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momSawingOnelength_0d4d880b_lg0c/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momSawingOnelength_0d4d880b_lg0c/enumData/0": "是", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momSawingOnelength_0d4d880b_lg0c/enumData/1": "否", "modalcontainer_7687_dgyjylinemanagementfromt_momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph": "库区名称", "modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/dialogTitle": "", "modalcontainer_7687_dgyjylinemanagementfromt_workshopCode_d271f54f_x8a2": "车间编码", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/workshopCode_d271f54f_x8a2/placeHolder": "", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/workshopCode_d271f54f_x8a2/enumData/0": "A102", "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/workshopCode_d271f54f_x8a2/enumData/1": "A102_2" } };
            var LangPipe = /** @class */ (function () {
                function LangPipe(translate, http) {
                    this.translate = translate;
                    this.http = http;
                }
                LangPipe.prototype.transform = function (key, langCode, defaultValue) {
                    var translateValue = this.translate.instant(key);
                    if (translateValue == "JitI18nDefaultValue") {
                        return defaultValue ? defaultValue : "";
                    }
                    return translateValue;
                };
                LangPipe = __decorate([
                    Pipe({ name: 'lang' }),
                    __metadata("design:paramtypes", [TranslateService, HttpClient])
                ], LangPipe);
                return LangPipe;
            }());
            var SafeHtmlPipe = /** @class */ (function () {
                function SafeHtmlPipe(sanitizer) {
                    this.sanitizer = sanitizer;
                }
                SafeHtmlPipe.prototype.transform = function (url) {
                    if (!url) {
                        url = "";
                    }
                    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
                };
                SafeHtmlPipe = __decorate([
                    Pipe({ name: 'safeHtml' }),
                    __metadata("design:paramtypes", [DomSanitizer])
                ], SafeHtmlPipe);
                return SafeHtmlPipe;
            }());
            var LangService = /** @class */ (function () {
                function LangService(translate) {
                    this.translate = translate;
                }
                LangService.prototype.transform = function (key, langCode, defaultValue) {
                    var translateValue = this.translate.instant(key);
                    if (translateValue == "JitI18nDefaultValue") {
                        return defaultValue ? defaultValue : "";
                    }
                    return translateValue;
                };
                LangService.prototype.getCurrentLanguage = function () {
                    return this.translate.currentLang;
                };
                LangService = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [TranslateService])
                ], LangService);
                return LangService;
            }());
            var TranslateResolveService = /** @class */ (function () {
                function TranslateResolveService(translate, http) {
                    this.translate = translate;
                    this.http = http;
                    translate.defaultLang = 'zh-CHS';
                    translate.setTranslation('zh-CHS', lang['zh-CHS']);
                }
                TranslateResolveService.prototype.resolve = function (route, state) {
                    var _this = this;
                    var langCode = localStorage.getItem('languageCode');
                    if (!langCode) {
                        langCode = "zh-CHS";
                    }
                    if (langCode == "zh-CHS" || (this.translate.defaultLang === langCode && this.translate.currentLoader == createTranslateLoader(this.http, null))) {
                        this.translate.setTranslation('zh-CHS', lang['zh-CHS']);
                        return of(this.translate[langCode]);
                    }
                    else {
                        var httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgcxgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap(function (data) {
                            var currentVersion = null;
                            if (data instanceof Array) {
                                var versionKey_1 = "dgyjylinemanagementfromz/" + langCode + ".json";
                                data.forEach(function (item) {
                                    if (item.category == "i18n" && item.key == versionKey_1) {
                                        currentVersion = item.value;
                                    }
                                });
                            }
                            _this.translate.defaultLang = langCode;
                            _this.translate.currentLang = langCode;
                            _this.translate.currentLoader = createTranslateLoader(_this.http, currentVersion);
                            var tran = _this.translate.getTranslation(langCode).pipe(catchError(function (err) {
                                console.error("read resource file failed,please check!!! " + err);
                                return of(err);
                            }));
                            return tran;
                        }));
                        return httpOb;
                    }
                };
                TranslateResolveService = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [TranslateService, HttpClient])
                ], TranslateResolveService);
                return TranslateResolveService;
            }());

            var EventDeclaration = /** @class */ (function (_super) {
                __extends(EventDeclaration, _super);
                function EventDeclaration() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                EventDeclaration = __decorate([
                    Injectable()
                ], EventDeclaration);
                return EventDeclaration;
            }(Declaration));

            var ɵ0 = { type: 'string' }, ɵ1 = { type: 'any' };
            var RootViewmodel = /** @class */ (function (_super) {
                __extends(RootViewmodel, _super);
                function RootViewmodel() {
                    var _this = _super !== null && _super.apply(this, arguments) || this;
                    _this.bindingPath = '/';
                    _this.dom = {};
                    _this.childViewModels = {
                        'DataGridComponentViewmodel': 'dataGridComponentViewmodel'
                    };
                    return _this;
                }
                RootViewmodel.prototype.Load1 = function (commandParam) { return; };
                RootViewmodel.prototype.Search1 = function (commandParam) { return; };
                RootViewmodel.prototype.RemoveRows1 = function (commandParam) { return; };
                RootViewmodel.prototype.Add1 = function (commandParam) { return; };
                RootViewmodel.prototype.View1 = function (commandParam) { return; };
                RootViewmodel.prototype.Edit1 = function (commandParam) { return; };
                RootViewmodel.prototype.Remove1 = function (commandParam) { return; };
                RootViewmodel.prototype.Filter1 = function (commandParam) { return; };
                RootViewmodel.prototype.rootviewmodelRemoveRows1 = function (commandParam) { return; };
                RootViewmodel.prototype.rootviewmodelopenDialog1 = function (commandParam) { return; };
                RootViewmodel.prototype.rootviewmodelopenDialog2 = function (commandParam) { return; };
                RootViewmodel.prototype.rootviewmodelselectOpenTk1 = function (commandParam) { return; };
                RootViewmodel.prototype.rootviewmodelbeforeDelete1 = function (commandParam) { return; };
                RootViewmodel.prototype.method1 = function (commandParam) { return; };
                RootViewmodel.prototype.rootviewmodelzdyDeletDate1 = function (commandParam) { return; };
                __decorate([
                    NgCommand({
                        name: 'Load1',
                        params: {
                            filter: '',
                            sort: ''
                        },
                        paramDescriptions: {
                            filter: { type: 'string' },
                            sort: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "Load1", null);
                __decorate([
                    NgCommand({
                        name: 'Search1',
                        params: {
                            filter: '',
                            sort: '',
                            pageSize: '',
                            pageIndex: '',
                            specialFilterValues: ''
                        },
                        paramDescriptions: {
                            filter: { type: 'string' },
                            sort: { type: 'string' },
                            pageSize: { type: 'int' },
                            pageIndex: { type: 'int' },
                            specialFilterValues: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "Search1", null);
                __decorate([
                    NgCommand({
                        name: 'RemoveRows1',
                        params: {
                            ids: '{UISTATE~/#{data-grid-component}/ids}',
                            refreshCommandName: '',
                            refreshCommandFrameId: '',
                            successMsg: ''
                        },
                        paramDescriptions: {
                            ids: { type: 'decimal' },
                            refreshCommandName: { type: 'string' },
                            refreshCommandFrameId: { type: 'string' },
                            successMsg: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "RemoveRows1", null);
                __decorate([
                    NgCommand({
                        name: 'Add1',
                        params: {
                            url: '',
                            params: '{"action":"LoadAndAdd1"}',
                            enableRefresh: '',
                            tabName: '',
                            destructuring: ''
                        },
                        paramDescriptions: {
                            url: { type: 'string' },
                            params: { type: 'string' },
                            enableRefresh: { type: 'string' },
                            tabName: { type: 'string' },
                            destructuring: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "Add1", null);
                __decorate([
                    NgCommand({
                        name: 'View1',
                        params: {
                            url: '',
                            params: '{"action":"LoadAndView1", "id":"{DATA~/#{data-grid-component}/id}"}',
                            idToView: '{DATA~/#{data-grid-component}/id}',
                            enableRefresh: '',
                            tabName: '',
                            destructuring: ''
                        },
                        paramDescriptions: {
                            url: { type: 'string' },
                            params: { type: 'string' },
                            idToView: { type: 'string' },
                            enableRefresh: { type: 'string' },
                            tabName: { type: 'string' },
                            destructuring: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "View1", null);
                __decorate([
                    NgCommand({
                        name: 'Edit1',
                        params: {
                            url: '',
                            params: '{"action":"LoadAndEdit1", "id":"{DATA~/#{data-grid-component}/id}"}',
                            idToEdit: '{DATA~/#{data-grid-component}/id}',
                            enableRefresh: '',
                            tabName: '',
                            destructuring: ''
                        },
                        paramDescriptions: {
                            url: { type: 'string' },
                            params: { type: 'string' },
                            idToEdit: { type: 'string' },
                            enableRefresh: { type: 'string' },
                            tabName: { type: 'string' },
                            destructuring: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "Edit1", null);
                __decorate([
                    NgCommand({
                        name: 'Remove1',
                        params: {
                            id: '{DATA~/#{data-grid-component}/id}',
                            refreshCommandName: '',
                            refreshCommandFrameId: '',
                            successMsg: ''
                        },
                        paramDescriptions: {
                            id: ɵ0,
                            refreshCommandName: { type: 'string' },
                            refreshCommandFrameId: { type: 'string' },
                            successMsg: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "Remove1", null);
                __decorate([
                    NgCommand({
                        name: 'Filter1',
                        params: {
                            filter: '{UISTATE~/#{root-component}/originalFilterConditionList}',
                            sort: ''
                        },
                        paramDescriptions: {
                            filter: { type: 'string' },
                            sort: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "Filter1", null);
                __decorate([
                    NgCommand({
                        name: 'rootviewmodelRemoveRows1',
                        params: {
                            ids: '{UISTATE~/data-grid-component/ids}',
                            refreshCommandName: 'Load1',
                            refreshCommandFrameId: '#{root-component}',
                            successMsg: ''
                        },
                        paramDescriptions: {
                            ids: { type: 'decimal' },
                            refreshCommandName: { type: 'string' },
                            refreshCommandFrameId: { type: 'string' },
                            successMsg: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "rootviewmodelRemoveRows1", null);
                __decorate([
                    NgCommand({
                        name: 'rootviewmodelopenDialog1',
                        params: {
                            config: '{"title":"产线管理维护","cancelChanges":true}',
                            modalId: 'modalcontainer_7687',
                            params: '{"action":"LoadAndAdd1","momBy1":"1"}'
                        },
                        paramDescriptions: {
                            config: { type: 'string' },
                            modalId: { type: 'string' },
                            params: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "rootviewmodelopenDialog1", null);
                __decorate([
                    NgCommand({
                        name: 'rootviewmodelopenDialog2',
                        params: {
                            config: '{"title":"产线管理维护","cancelChanges":true}',
                            modalId: 'modalcontainer_7687',
                            params: '{"action":"LoadAndEdit1","id":"{UISTATE~/data-grid-component/ids}","momBy1":"2"}'
                        },
                        paramDescriptions: {
                            config: { type: 'string' },
                            modalId: { type: 'string' },
                            params: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "rootviewmodelopenDialog2", null);
                __decorate([
                    NgCommand({
                        name: 'rootviewmodelselectOpenTk1',
                        params: {
                            id: '{UISTATE~/data-grid-component/ids}',
                            method: 'rootviewmodelopenDialog2'
                        },
                        paramDescriptions: {
                            id: ɵ1,
                            method: { type: 'any' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "rootviewmodelselectOpenTk1", null);
                __decorate([
                    NgCommand({
                        name: 'rootviewmodelbeforeDelete1',
                        params: {
                            selectid: '{UISTATE~/data-grid-component/ids}',
                            ids: '{UISTATE~/data-grid-component/ids}',
                            successMsg: '',
                            uncheckDeletedRows_ids: '',
                            refreshCommandName: '',
                            refreshCommandFrameId: ''
                        },
                        paramDescriptions: {
                            selectid: { type: 'any' },
                            ids: { type: 'any' },
                            successMsg: { type: 'string' },
                            uncheckDeletedRows_ids: { type: 'any' },
                            refreshCommandName: { type: 'any' },
                            refreshCommandFrameId: { type: 'any' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "rootviewmodelbeforeDelete1", null);
                __decorate([
                    NgCommand({
                        name: 'method1',
                        params: {}
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "method1", null);
                __decorate([
                    NgCommand({
                        name: 'rootviewmodelzdyDeletDate1',
                        params: {
                            selectid: '{UISTATE~/data-grid-component/ids}'
                        },
                        paramDescriptions: {
                            selectid: { type: 'any' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "rootviewmodelzdyDeletDate1", null);
                RootViewmodel = __decorate([
                    Injectable()
                ], RootViewmodel);
                return RootViewmodel;
            }(ViewModel));

            var GCJMHQYGZZXGL30b9Entity = /** @class */ (function (_super) {
                __extends(GCJMHQYGZZXGL30b9Entity, _super);
                function GCJMHQYGZZXGL30b9Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'MomWorkCenterName',
                        dataField: 'momWorkCenterName',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWorkCenterName.MomWorkCenterName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], GCJMHQYGZZXGL30b9Entity.prototype, "momWorkCenterName", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomWorkCenterName',
                        dataField: 'momWorkCenterName_MomWorkCenterName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWorkCenterName.MomWorkCenterName_MomWorkCenterName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], GCJMHQYGZZXGL30b9Entity.prototype, "momWorkCenterName_MomWorkCenterName", void 0);
                GCJMHQYGZZXGL30b9Entity = __decorate([
                    NgEntity({
                        originalCode: "MomWorkCenterName",
                        nodeCode: "momWorkCenterName"
                    })
                ], GCJMHQYGZZXGL30b9Entity);
                return GCJMHQYGZZXGL30b9Entity;
            }(Entity));

            var AdministrativeInfo0409Entity = /** @class */ (function (_super) {
                __extends(AdministrativeInfo0409Entity, _super);
                function AdministrativeInfo0409Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'CreatedBy',
                        dataField: 'createdBy',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomCreateEdit.CreatedBy',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [256],
                                message: '最大长度为256',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], AdministrativeInfo0409Entity.prototype, "createdBy", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'CreatedOn',
                        dataField: 'createdOn',
                        originalDataFieldType: 'DateTime',
                        initValue: '0001-01-01T00:00:00',
                        path: 'MomCreateEdit.CreatedOn',
                        enableTimeZone: true,
                    }),
                    __metadata("design:type", String)
                ], AdministrativeInfo0409Entity.prototype, "createdOn", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'LastChangedBy',
                        dataField: 'lastChangedBy',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomCreateEdit.LastChangedBy',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [256],
                                message: '最大长度为256',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], AdministrativeInfo0409Entity.prototype, "lastChangedBy", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'LastChangedOn',
                        dataField: 'lastChangedOn',
                        originalDataFieldType: 'DateTime',
                        initValue: '0001-01-01T00:00:00',
                        path: 'MomCreateEdit.LastChangedOn',
                        enableTimeZone: true,
                    }),
                    __metadata("design:type", String)
                ], AdministrativeInfo0409Entity.prototype, "lastChangedOn", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'CreatedById',
                        dataField: 'createdById',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomCreateEdit.CreatedById',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], AdministrativeInfo0409Entity.prototype, "createdById", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'LastChangedById',
                        dataField: 'lastChangedById',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomCreateEdit.LastChangedById',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], AdministrativeInfo0409Entity.prototype, "lastChangedById", void 0);
                AdministrativeInfo0409Entity = __decorate([
                    NgEntity({
                        originalCode: "MomCreateEdit",
                        nodeCode: "momCreateEdit"
                    })
                ], AdministrativeInfo0409Entity);
                return AdministrativeInfo0409Entity;
            }(Entity));

            var DGMOMGLLJJCKGLKQXX2a3dEntity = /** @class */ (function (_super) {
                __extends(DGMOMGLLJJCKGLKQXX2a3dEntity, _super);
                function DGMOMGLLJJCKGLKQXX2a3dEntity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'MomXBK',
                        dataField: 'momXBK',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomXBK.MomXBK',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLLJJCKGLKQXX2a3dEntity.prototype, "momXBK", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomReservoirAreaName',
                        dataField: 'momXBK_MomReservoirAreaName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomXBK.MomXBK_MomReservoirAreaName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [99],
                                message: '最大长度为99',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLLJJCKGLKQXX2a3dEntity.prototype, "momXBK_MomReservoirAreaName", void 0);
                DGMOMGLLJJCKGLKQXX2a3dEntity = __decorate([
                    NgEntity({
                        originalCode: "MomXBK",
                        nodeCode: "momXBK"
                    })
                ], DGMOMGLLJJCKGLKQXX2a3dEntity);
                return DGMOMGLLJJCKGLKQXX2a3dEntity;
            }(Entity));

            var DGMOMGLLJJCKGLKQXXDc83Entity = /** @class */ (function (_super) {
                __extends(DGMOMGLLJJCKGLKQXXDc83Entity, _super);
                function DGMOMGLLJJCKGLKQXXDc83Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'MomStore',
                        dataField: 'momStore',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomStore.MomStore',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLLJJCKGLKQXXDc83Entity.prototype, "momStore", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'ID',
                        dataField: 'momStore_ID',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomStore.MomStore_ID',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLLJJCKGLKQXXDc83Entity.prototype, "momStore_ID", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomReservoirAreaName',
                        dataField: 'momStore_MomReservoirAreaName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomStore.MomStore_MomReservoirAreaName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [99],
                                message: '最大长度为99',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLLJJCKGLKQXXDc83Entity.prototype, "momStore_MomReservoirAreaName", void 0);
                DGMOMGLLJJCKGLKQXXDc83Entity = __decorate([
                    NgEntity({
                        originalCode: "MomStore",
                        nodeCode: "momStore"
                    })
                ], DGMOMGLLJJCKGLKQXXDc83Entity);
                return DGMOMGLLJJCKGLKQXXDc83Entity;
            }(Entity));

            var DgYjylineManagementEntity = /** @class */ (function (_super) {
                __extends(DgYjylineManagementEntity, _super);
                function DgYjylineManagementEntity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'ID',
                        dataField: 'id',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'ID',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            },
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "id", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'Version',
                        dataField: 'version',
                        originalDataFieldType: 'DateTime',
                        initValue: '0001-01-01T00:00:00',
                        path: 'Version',
                        enableTimeZone: true,
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "version", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomLineCode',
                        dataField: 'momLineCode',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomLineCode',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "momLineCode", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomLineName',
                        dataField: 'momLineName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomLineName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "momLineName", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomProductionType',
                        dataField: 'momProductionType',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomProductionType',
                    }),
                    __metadata("design:type", Object)
                ], DgYjylineManagementEntity.prototype, "momProductionType", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy1',
                        dataField: 'momBy1',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy1',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "momBy1", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy2',
                        dataField: 'momBy2',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy2',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "momBy2", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy3',
                        dataField: 'momBy3',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy3',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "momBy3", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy4',
                        dataField: 'momBy4',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy4',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "momBy4", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy5',
                        dataField: 'momBy5',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy5',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "momBy5", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy6',
                        dataField: 'momBy6',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy6',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "momBy6", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy7',
                        dataField: 'momBy7',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy7',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "momBy7", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy8',
                        dataField: 'momBy8',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy8',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "momBy8", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy9',
                        dataField: 'momBy9',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy9',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "momBy9", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy10',
                        dataField: 'momBy10',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy10',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "momBy10", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDataState',
                        dataField: 'momDataState',
                        originalDataFieldType: 'Boolean',
                        initValue: false,
                        path: 'MomDataState',
                    }),
                    __metadata("design:type", Object)
                ], DgYjylineManagementEntity.prototype, "momDataState", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomLineMethod',
                        dataField: 'momLineMethod',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomLineMethod',
                    }),
                    __metadata("design:type", Object)
                ], DgYjylineManagementEntity.prototype, "momLineMethod", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomLineState',
                        dataField: 'momLineState',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '1',
                        path: 'MomLineState',
                    }),
                    __metadata("design:type", Object)
                ], DgYjylineManagementEntity.prototype, "momLineState", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomFeature',
                        dataField: 'momFeature',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomFeature',
                    }),
                    __metadata("design:type", Object)
                ], DgYjylineManagementEntity.prototype, "momFeature", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomIsSawing',
                        dataField: 'momIsSawing',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomIsSawing',
                    }),
                    __metadata("design:type", Object)
                ], DgYjylineManagementEntity.prototype, "momIsSawing", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomSawingOnelength',
                        dataField: 'momSawingOnelength',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomSawingOnelength',
                    }),
                    __metadata("design:type", Object)
                ], DgYjylineManagementEntity.prototype, "momSawingOnelength", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomProductionlinebpan',
                        dataField: 'momProductionlinebpan',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomProductionlinebpan',
                    }),
                    __metadata("design:type", Object)
                ], DgYjylineManagementEntity.prototype, "momProductionlinebpan", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomLineType',
                        dataField: 'momLineType',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '1',
                        path: 'MomLineType',
                    }),
                    __metadata("design:type", Object)
                ], DgYjylineManagementEntity.prototype, "momLineType", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'currentDate',
                        dataField: 'currentDate',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'currentDate',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "currentDate", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'serialNumber',
                        dataField: 'serialNumber',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'serialNumber',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagementEntity.prototype, "serialNumber", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'workshopCode',
                        dataField: 'workshopCode',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'workshopCode',
                    }),
                    __metadata("design:type", Object)
                ], DgYjylineManagementEntity.prototype, "workshopCode", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momWorkCenterName',
                        originalDataField: 'MomWorkCenterName',
                        type: GCJMHQYGZZXGL30b9Entity
                    }),
                    __metadata("design:type", GCJMHQYGZZXGL30b9Entity)
                ], DgYjylineManagementEntity.prototype, "momWorkCenterName", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momCreateEdit',
                        originalDataField: 'MomCreateEdit',
                        type: AdministrativeInfo0409Entity
                    }),
                    __metadata("design:type", AdministrativeInfo0409Entity)
                ], DgYjylineManagementEntity.prototype, "momCreateEdit", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momXBK',
                        originalDataField: 'MomXBK',
                        type: DGMOMGLLJJCKGLKQXX2a3dEntity
                    }),
                    __metadata("design:type", DGMOMGLLJJCKGLKQXX2a3dEntity)
                ], DgYjylineManagementEntity.prototype, "momXBK", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momStore',
                        originalDataField: 'MomStore',
                        type: DGMOMGLLJJCKGLKQXXDc83Entity
                    }),
                    __metadata("design:type", DGMOMGLLJJCKGLKQXXDc83Entity)
                ], DgYjylineManagementEntity.prototype, "momStore", void 0);
                DgYjylineManagementEntity = __decorate([
                    NgEntity({
                        originalCode: "DgYjylineManagement",
                        nodeCode: "dgYjylineManagements",
                        allowEmpty: true
                    })
                ], DgYjylineManagementEntity);
                return DgYjylineManagementEntity;
            }(Entity));

            var DgYjylineManagementProxy = /** @class */ (function (_super) {
                __extends(DgYjylineManagementProxy, _super);
                function DgYjylineManagementProxy(httpClient, uriService) {
                    var _this = _super.call(this, httpClient, uriService) || this;
                    _this.apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgyjylinemanagementfromz_frm';
                    _this.baseUri = uriService.extendUri(_this.apiUrl);
                    return _this;
                }
                DgYjylineManagementProxy.prototype.Delet = function (ids) {
                    var uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/delet', {});
                    var url = uri.toString();
                    var method = 'PUT';
                    var options = {
                        params: {},
                        headers: {},
                        body: {
                            requestInfo: null,
                            ids: ids,
                        }
                    };
                    return this.invoke(url, method, options);
                };
                DgYjylineManagementProxy = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [HttpClient,
                        UriService])
                ], DgYjylineManagementProxy);
                return DgYjylineManagementProxy;
            }(BefProxy));

            var DgYjylineManagementRepository = /** @class */ (function (_super) {
                __extends(DgYjylineManagementRepository, _super);
                function DgYjylineManagementRepository(injector) {
                    var _this = _super.call(this, injector) || this;
                    _this.name = 'DgYjylineManagementRepository';
                    _this.paginationInfo = {
                        DgYjylineManagementEntity: {
                            pageSize: 20,
                        }
                    };
                    _this.proxy = injector.get(DgYjylineManagementProxy, null);
                    return _this;
                }
                DgYjylineManagementRepository = __decorate([
                    Injectable(),
                    NgRepository({
                        apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgyjylinemanagementfromz_frm',
                        entityType: DgYjylineManagementEntity
                    }),
                    __metadata("design:paramtypes", [Injector])
                ], DgYjylineManagementRepository);
                return DgYjylineManagementRepository;
            }(BefRepository));

            var RootViewmodelForm = /** @class */ (function (_super) {
                __extends(RootViewmodelForm, _super);
                function RootViewmodelForm() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                RootViewmodelForm = __decorate([
                    Injectable(),
                    NgValidateForm({
                        formGroupName: '产线管理',
                        enableValidate: false
                    }),
                    Injectable()
                ], RootViewmodelForm);
                return RootViewmodelForm;
            }(Form));

            var ɵ0$1 = function (context) { return context.state === 'init'; }, ɵ1$1 = function (context) { return context.state === 'init'; }, ɵ2 = function (context) { return context.state === 'init'; }, ɵ3 = function (context) { return context.state === 'init'; };
            var RootViewmodelStateMachine = /** @class */ (function (_super) {
                __extends(RootViewmodelStateMachine, _super);
                function RootViewmodelStateMachine() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgState({
                        initialState: true,
                        name: "初始"
                    }),
                    __metadata("design:type", State)
                ], RootViewmodelStateMachine.prototype, "init", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ0$1
                    }),
                    __metadata("design:type", Boolean)
                ], RootViewmodelStateMachine.prototype, "canView", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ1$1
                    }),
                    __metadata("design:type", Boolean)
                ], RootViewmodelStateMachine.prototype, "canRemove", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ2
                    }),
                    __metadata("design:type", Boolean)
                ], RootViewmodelStateMachine.prototype, "canEdit", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ3
                    }),
                    __metadata("design:type", Boolean)
                ], RootViewmodelStateMachine.prototype, "canAdd", void 0);
                RootViewmodelStateMachine = __decorate([
                    Injectable()
                ], RootViewmodelStateMachine);
                return RootViewmodelStateMachine;
            }(StateMachine));

            var RootViewmodelUIState = /** @class */ (function (_super) {
                __extends(RootViewmodelUIState, _super);
                function RootViewmodelUIState() {
                    var _this = _super !== null && _super.apply(this, arguments) || this;
                    _this.originalFilterConditionList = '';
                    return _this;
                }
                __decorate([
                    NgParam({ originalDataType: "String", category: "locale" }),
                    __metadata("design:type", String)
                ], RootViewmodelUIState.prototype, "originalFilterConditionList", void 0);
                RootViewmodelUIState = __decorate([
                    Injectable()
                ], RootViewmodelUIState);
                return RootViewmodelUIState;
            }(UIState));

            var Load1Handler = /** @class */ (function (_super) {
                __extends(Load1Handler, _super);
                function Load1Handler(_ChangeItemService1, _ListDataService1) {
                    var _this = _super.call(this) || this;
                    _this._ChangeItemService1 = _ChangeItemService1;
                    _this._ListDataService1 = _ListDataService1;
                    return _this;
                }
                Load1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('load', function (context) {
                        var args = [
                            '{COMMAND~/params/filter}',
                            '{COMMAND~/params/sort}'
                        ];
                        return _this.invoke(_this._ListDataService1, 'load', args, context);
                    });
                    this.addTask('setRepository', function (context) {
                        var args = [];
                        return _this.invoke(_this._ChangeItemService1, 'setRepository', args, context);
                    });
                    this.addLink('load', 'setRepository', "1==1");
                };
                Load1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Load1'
                    }),
                    __metadata("design:paramtypes", [ChangeItemService,
                        ListDataService])
                ], Load1Handler);
                return Load1Handler;
            }(CommandHandler));

            var Search1Handler = /** @class */ (function (_super) {
                __extends(Search1Handler, _super);
                function Search1Handler(_ListDataService1, _FilterService1) {
                    var _this = _super.call(this) || this;
                    _this._ListDataService1 = _ListDataService1;
                    _this._FilterService1 = _FilterService1;
                    return _this;
                }
                Search1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('stripFiltersWithSpecialValue', function (context) {
                        var args = [
                            '{COMMAND~/params/filter}',
                            '{COMMAND~/params/specialFilterValues}'
                        ];
                        return _this.invoke(_this._FilterService1, 'stripFiltersWithSpecialValue', args, context);
                    });
                    this.addTask('query', function (context) {
                        var args = [
                            '{COMMAND~/results/stripFiltersWithSpecialValue}',
                            '{COMMAND~/params/sort}',
                            '{COMMAND~/params/pageSize}',
                            '{COMMAND~/params/pageIndex}'
                        ];
                        return _this.invoke(_this._ListDataService1, 'query', args, context);
                    });
                    this.addLink('stripFiltersWithSpecialValue', 'query', "1==1");
                };
                Search1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Search1'
                    }),
                    __metadata("design:paramtypes", [ListDataService,
                        FilterService])
                ], Search1Handler);
                return Search1Handler;
            }(CommandHandler));

            var RemoveRows1Handler = /** @class */ (function (_super) {
                __extends(RemoveRows1Handler, _super);
                function RemoveRows1Handler(_DataGridService1, _ListDataService1) {
                    var _this = _super.call(this) || this;
                    _this._DataGridService1 = _DataGridService1;
                    _this._ListDataService1 = _ListDataService1;
                    return _this;
                }
                RemoveRows1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('removeRows', function (context) {
                        var args = [
                            '{COMMAND~/params/ids}',
                            '',
                            '{COMMAND~/params/successMsg}'
                        ];
                        return _this.invoke(_this._ListDataService1, 'removeRows', args, context);
                    });
                    this.addTask('uncheckDeletedRows', function (context) {
                        var args = [
                            '{COMMAND~/params/ids}'
                        ];
                        return _this.invoke(_this._DataGridService1, 'uncheckDeletedRows', args, context);
                    });
                    this.addTask('refreshAfterRemoving', function (context) {
                        var args = [
                            '{COMMAND~/params/refreshCommandName}',
                            '{COMMAND~/params/refreshCommandFrameId}'
                        ];
                        return _this.invoke(_this._ListDataService1, 'refreshAfterRemoving', args, context);
                    });
                    this.addLink('removeRows', 'uncheckDeletedRows', "1==1");
                    this.addLink('uncheckDeletedRows', 'refreshAfterRemoving', "1==1");
                };
                RemoveRows1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'RemoveRows1'
                    }),
                    __metadata("design:paramtypes", [DataGridService,
                        ListDataService])
                ], RemoveRows1Handler);
                return RemoveRows1Handler;
            }(CommandHandler));

            var Add1Handler = /** @class */ (function (_super) {
                __extends(Add1Handler, _super);
                function Add1Handler(_NavigationMiddlewareService1, _NavigationService1) {
                    var _this = _super.call(this) || this;
                    _this._NavigationMiddlewareService1 = _NavigationMiddlewareService1;
                    _this._NavigationService1 = _NavigationService1;
                    return _this;
                }
                Add1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('getTabId', function (context) {
                        var args = [
                            '{COMMAND~/params/params}',
                            ''
                        ];
                        return _this.invoke(_this._NavigationMiddlewareService1, 'getTabId', args, context);
                    });
                    this.addTask('openMenu', function (context) {
                        var args = [
                            '{COMMAND~/results/getTabId}',
                            '{COMMAND~/params/url}',
                            '{COMMAND~/params/params}',
                            '',
                            '{COMMAND~/params/enableRefresh}',
                            '{COMMAND~/params/tabName}',
                            '{COMMAND~/params/destructuring}'
                        ];
                        return _this.invoke(_this._NavigationService1, 'openMenu', args, context);
                    });
                    this.addLink('getTabId', 'openMenu', "1==1");
                };
                Add1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Add1'
                    }),
                    __metadata("design:paramtypes", [NavigationMiddlewareService,
                        NavigationService])
                ], Add1Handler);
                return Add1Handler;
            }(CommandHandler));

            var View1Handler = /** @class */ (function (_super) {
                __extends(View1Handler, _super);
                function View1Handler(_NavigationMiddlewareService1, _DataCheckService1, _NavigationService1) {
                    var _this = _super.call(this) || this;
                    _this._NavigationMiddlewareService1 = _NavigationMiddlewareService1;
                    _this._DataCheckService1 = _DataCheckService1;
                    _this._NavigationService1 = _NavigationService1;
                    return _this;
                }
                View1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('checkBeforeView', function (context) {
                        var args = [
                            '{COMMAND~/params/idToView}'
                        ];
                        return _this.invoke(_this._DataCheckService1, 'checkBeforeView', args, context);
                    });
                    this.addTask('getTabId', function (context) {
                        var args = [
                            '{COMMAND~/params/params}',
                            '{COMMAND~/params/idToView}'
                        ];
                        return _this.invoke(_this._NavigationMiddlewareService1, 'getTabId', args, context);
                    });
                    this.addTask('openMenu', function (context) {
                        var args = [
                            '{COMMAND~/results/getTabId}',
                            '{COMMAND~/params/url}',
                            '{COMMAND~/params/params}',
                            '',
                            '{COMMAND~/params/enableRefresh}',
                            '{COMMAND~/params/tabName}',
                            '{COMMAND~/params/destructuring}'
                        ];
                        return _this.invoke(_this._NavigationService1, 'openMenu', args, context);
                    });
                    this.addLink('checkBeforeView', 'getTabId', "1==1");
                    this.addLink('getTabId', 'openMenu', "1==1");
                };
                View1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'View1'
                    }),
                    __metadata("design:paramtypes", [NavigationMiddlewareService,
                        DataCheckService,
                        NavigationService])
                ], View1Handler);
                return View1Handler;
            }(CommandHandler));

            var Edit1Handler = /** @class */ (function (_super) {
                __extends(Edit1Handler, _super);
                function Edit1Handler(_NavigationMiddlewareService1, _DataCheckService1, _NavigationService1) {
                    var _this = _super.call(this) || this;
                    _this._NavigationMiddlewareService1 = _NavigationMiddlewareService1;
                    _this._DataCheckService1 = _DataCheckService1;
                    _this._NavigationService1 = _NavigationService1;
                    return _this;
                }
                Edit1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('checkBeforeEdit', function (context) {
                        var args = [
                            '{COMMAND~/params/idToEdit}'
                        ];
                        return _this.invoke(_this._DataCheckService1, 'checkBeforeEdit', args, context);
                    });
                    this.addTask('getTabId', function (context) {
                        var args = [
                            '{COMMAND~/params/params}',
                            '{COMMAND~/params/idToEdit}'
                        ];
                        return _this.invoke(_this._NavigationMiddlewareService1, 'getTabId', args, context);
                    });
                    this.addTask('openMenu', function (context) {
                        var args = [
                            '{COMMAND~/results/getTabId}',
                            '{COMMAND~/params/url}',
                            '{COMMAND~/params/params}',
                            '',
                            '{COMMAND~/params/enableRefresh}',
                            '{COMMAND~/params/tabName}',
                            '{COMMAND~/params/destructuring}'
                        ];
                        return _this.invoke(_this._NavigationService1, 'openMenu', args, context);
                    });
                    this.addLink('checkBeforeEdit', 'getTabId', "1==1");
                    this.addLink('getTabId', 'openMenu', "1==1");
                };
                Edit1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Edit1'
                    }),
                    __metadata("design:paramtypes", [NavigationMiddlewareService,
                        DataCheckService,
                        NavigationService])
                ], Edit1Handler);
                return Edit1Handler;
            }(CommandHandler));

            var Remove1Handler = /** @class */ (function (_super) {
                __extends(Remove1Handler, _super);
                function Remove1Handler(_DataGridService1, _ListDataService1) {
                    var _this = _super.call(this) || this;
                    _this._DataGridService1 = _DataGridService1;
                    _this._ListDataService1 = _ListDataService1;
                    return _this;
                }
                Remove1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('remove', function (context) {
                        var args = [
                            '{COMMAND~/params/id}',
                            'true',
                            '{COMMAND~/params/successMsg}',
                            'true',
                            'true'
                        ];
                        return _this.invoke(_this._ListDataService1, 'remove', args, context);
                    });
                    this.addTask('uncheckDeletedRows', function (context) {
                        var args = [
                            '{COMMAND~/params/id}'
                        ];
                        return _this.invoke(_this._DataGridService1, 'uncheckDeletedRows', args, context);
                    });
                    this.addTask('refreshAfterRemoving', function (context) {
                        var args = [
                            '{COMMAND~/params/refreshCommandName}',
                            '{COMMAND~/params/refreshCommandFrameId}'
                        ];
                        return _this.invoke(_this._ListDataService1, 'refreshAfterRemoving', args, context);
                    });
                    this.addLink('remove', 'uncheckDeletedRows', "1==1");
                    this.addLink('uncheckDeletedRows', 'refreshAfterRemoving', "1==1");
                };
                Remove1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Remove1'
                    }),
                    __metadata("design:paramtypes", [DataGridService,
                        ListDataService])
                ], Remove1Handler);
                return Remove1Handler;
            }(CommandHandler));

            var Filter1Handler = /** @class */ (function (_super) {
                __extends(Filter1Handler, _super);
                function Filter1Handler(_ChangeItemService1, _ListDataService1) {
                    var _this = _super.call(this) || this;
                    _this._ChangeItemService1 = _ChangeItemService1;
                    _this._ListDataService1 = _ListDataService1;
                    return _this;
                }
                Filter1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('filter', function (context) {
                        var args = [
                            '{COMMAND~/params/filter}',
                            '{COMMAND~/params/sort}'
                        ];
                        return _this.invoke(_this._ListDataService1, 'filter', args, context);
                    });
                    this.addTask('setRepository', function (context) {
                        var args = [];
                        return _this.invoke(_this._ChangeItemService1, 'setRepository', args, context);
                    });
                    this.addLink('filter', 'setRepository', "1==1");
                };
                Filter1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Filter1'
                    }),
                    __metadata("design:paramtypes", [ChangeItemService,
                        ListDataService])
                ], Filter1Handler);
                return Filter1Handler;
            }(CommandHandler));

            var rootviewmodelRemoveRows1Handler = /** @class */ (function (_super) {
                __extends(rootviewmodelRemoveRows1Handler, _super);
                function rootviewmodelRemoveRows1Handler(_DataGridService1, _ListDataService1) {
                    var _this = _super.call(this) || this;
                    _this._DataGridService1 = _DataGridService1;
                    _this._ListDataService1 = _ListDataService1;
                    return _this;
                }
                rootviewmodelRemoveRows1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('removeRows', function (context) {
                        var args = [
                            '{COMMAND~/params/ids}',
                            '',
                            '{COMMAND~/params/successMsg}'
                        ];
                        return _this.invoke(_this._ListDataService1, 'removeRows', args, context);
                    });
                    this.addTask('uncheckDeletedRows', function (context) {
                        var args = [
                            '{COMMAND~/params/ids}'
                        ];
                        return _this.invoke(_this._DataGridService1, 'uncheckDeletedRows', args, context);
                    });
                    this.addTask('refreshAfterRemoving', function (context) {
                        var args = [
                            '{COMMAND~/params/refreshCommandName}',
                            '{COMMAND~/params/refreshCommandFrameId}'
                        ];
                        return _this.invoke(_this._ListDataService1, 'refreshAfterRemoving', args, context);
                    });
                    this.addLink('removeRows', 'uncheckDeletedRows', "1==1");
                    this.addLink('uncheckDeletedRows', 'refreshAfterRemoving', "1==1");
                };
                rootviewmodelRemoveRows1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelRemoveRows1'
                    }),
                    __metadata("design:paramtypes", [DataGridService,
                        ListDataService])
                ], rootviewmodelRemoveRows1Handler);
                return rootviewmodelRemoveRows1Handler;
            }(CommandHandler));

            var rootviewmodelopenDialog1Handler = /** @class */ (function (_super) {
                __extends(rootviewmodelopenDialog1Handler, _super);
                function rootviewmodelopenDialog1Handler(_DialogService1) {
                    var _this = _super.call(this) || this;
                    _this._DialogService1 = _DialogService1;
                    return _this;
                }
                rootviewmodelopenDialog1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('openModal', function (context) {
                        var args = [
                            '{COMMAND~/params/config}',
                            '{COMMAND~/params/modalId}',
                            '{COMMAND~/params/params}'
                        ];
                        return _this.invoke(_this._DialogService1, 'openModal', args, context);
                    });
                };
                rootviewmodelopenDialog1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelopenDialog1'
                    }),
                    __metadata("design:paramtypes", [DialogService])
                ], rootviewmodelopenDialog1Handler);
                return rootviewmodelopenDialog1Handler;
            }(CommandHandler));

            var rootviewmodelopenDialog2Handler = /** @class */ (function (_super) {
                __extends(rootviewmodelopenDialog2Handler, _super);
                function rootviewmodelopenDialog2Handler(_DialogService1) {
                    var _this = _super.call(this) || this;
                    _this._DialogService1 = _DialogService1;
                    return _this;
                }
                rootviewmodelopenDialog2Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('openModal', function (context) {
                        var args = [
                            '{COMMAND~/params/config}',
                            '{COMMAND~/params/modalId}',
                            '{COMMAND~/params/params}'
                        ];
                        return _this.invoke(_this._DialogService1, 'openModal', args, context);
                    });
                };
                rootviewmodelopenDialog2Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelopenDialog2'
                    }),
                    __metadata("design:paramtypes", [DialogService])
                ], rootviewmodelopenDialog2Handler);
                return rootviewmodelopenDialog2Handler;
            }(CommandHandler));

            var DgYjylineManagementFromZFrmControllerService = /** @class */ (function () {
                function DgYjylineManagementFromZFrmControllerService(commandService, frameContext, beActionService, messageService) {
                    this.commandService = commandService;
                    this.frameContext = frameContext;
                    this.beActionService = beActionService;
                    this.messageService = messageService;
                }
                /**
                 * 判断是否选择多条并打开弹框
                 * @param id 数据id
                 * @param method 需要调用的方法
                 * @remarks
                 * @returns
                 */
                DgYjylineManagementFromZFrmControllerService.prototype.selectOpenTk = function (id, method) {
                    if (id.length !== 1) {
                        return this.messageService.info("请选择一条数据!");
                    }
                    else {
                        this.commandService.execute(method);
                    }
                };
                /**
                 * 删除前状态改为3（删除）
                 * @remarks
                 * @returns
                 */
                DgYjylineManagementFromZFrmControllerService.prototype.beforeDelete = function (selectid) {
                    var repository = this.frameContext.repository;
                    var requestInfo = repository.restService.buildRequestInfo();
                    var actionUri = 'delet';
                    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
                    var body = {
                        ids: selectid,
                        requestInfo: requestInfo
                    };
                    var action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
                    return action$.pipe(tap(function (responseInfo) {
                        console.log('状态修改成功');
                    }));
                };
                /**
                 * 自定义多行删除
                 * @remarks
                 * @returns
                 */
                DgYjylineManagementFromZFrmControllerService.prototype.zdyDeletDate = function (selectid) {
                    var _this = this;
                    this.messageService.question2("是否确认删除").subscribe(function (value) {
                        console.log(value);
                        _this.beforeDelete(selectid);
                    });
                };
                DgYjylineManagementFromZFrmControllerService = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [CommandService,
                        FrameContext,
                        BeActionService,
                        FormMessageService])
                ], DgYjylineManagementFromZFrmControllerService);
                return DgYjylineManagementFromZFrmControllerService;
            }());

            var rootviewmodelselectOpenTk1Handler = /** @class */ (function (_super) {
                __extends(rootviewmodelselectOpenTk1Handler, _super);
                function rootviewmodelselectOpenTk1Handler(_DgYjylineManagementFromZFrmControllerService1) {
                    var _this = _super.call(this) || this;
                    _this._DgYjylineManagementFromZFrmControllerService1 = _DgYjylineManagementFromZFrmControllerService1;
                    return _this;
                }
                rootviewmodelselectOpenTk1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('selectOpenTk', function (context) {
                        var args = [
                            '{COMMAND~/params/id}',
                            '{COMMAND~/params/method}'
                        ];
                        return _this.invoke(_this._DgYjylineManagementFromZFrmControllerService1, 'selectOpenTk', args, context);
                    });
                };
                rootviewmodelselectOpenTk1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelselectOpenTk1'
                    }),
                    __metadata("design:paramtypes", [DgYjylineManagementFromZFrmControllerService])
                ], rootviewmodelselectOpenTk1Handler);
                return rootviewmodelselectOpenTk1Handler;
            }(CommandHandler));

            var rootviewmodelbeforeDelete1Handler = /** @class */ (function (_super) {
                __extends(rootviewmodelbeforeDelete1Handler, _super);
                function rootviewmodelbeforeDelete1Handler(_DataGridService1, _ListDataService1, _DgYjylineManagementFromZFrmControllerService1) {
                    var _this = _super.call(this) || this;
                    _this._DataGridService1 = _DataGridService1;
                    _this._ListDataService1 = _ListDataService1;
                    _this._DgYjylineManagementFromZFrmControllerService1 = _DgYjylineManagementFromZFrmControllerService1;
                    return _this;
                }
                rootviewmodelbeforeDelete1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('beforeDelete', function (context) {
                        var args = [
                            '{COMMAND~/params/selectid}'
                        ];
                        return _this.invoke(_this._DgYjylineManagementFromZFrmControllerService1, 'beforeDelete', args, context);
                    });
                    this.addTask('removeRows', function (context) {
                        var args = [
                            '{COMMAND~/params/ids}',
                            '{COMMAND~/params/successMsg}'
                        ];
                        return _this.invoke(_this._ListDataService1, 'removeRows', args, context);
                    });
                    this.addTask('uncheckDeletedRows', function (context) {
                        var args = [
                            '{COMMAND~/params/uncheckDeletedRows_ids}'
                        ];
                        return _this.invoke(_this._DataGridService1, 'uncheckDeletedRows', args, context);
                    });
                    this.addTask('refreshAfterRemoving', function (context) {
                        var args = [
                            '{COMMAND~/params/refreshCommandName}',
                            '{COMMAND~/params/refreshCommandFrameId}'
                        ];
                        return _this.invoke(_this._ListDataService1, 'refreshAfterRemoving', args, context);
                    });
                    this.addLink('beforeDelete', 'removeRows', "1==1");
                    this.addLink('removeRows', 'uncheckDeletedRows', "1==1");
                    this.addLink('uncheckDeletedRows', 'refreshAfterRemoving', "1==1");
                };
                rootviewmodelbeforeDelete1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelbeforeDelete1'
                    }),
                    __metadata("design:paramtypes", [DataGridService,
                        ListDataService,
                        DgYjylineManagementFromZFrmControllerService])
                ], rootviewmodelbeforeDelete1Handler);
                return rootviewmodelbeforeDelete1Handler;
            }(CommandHandler));

            var method1Handler = /** @class */ (function (_super) {
                __extends(method1Handler, _super);
                function method1Handler() {
                    return _super.call(this) || this;
                }
                method1Handler.prototype.schedule = function () {
                };
                method1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'method1'
                    }),
                    __metadata("design:paramtypes", [])
                ], method1Handler);
                return method1Handler;
            }(CommandHandler));

            var rootviewmodelzdyDeletDate1Handler = /** @class */ (function (_super) {
                __extends(rootviewmodelzdyDeletDate1Handler, _super);
                function rootviewmodelzdyDeletDate1Handler(_DgYjylineManagementFromZFrmControllerService1) {
                    var _this = _super.call(this) || this;
                    _this._DgYjylineManagementFromZFrmControllerService1 = _DgYjylineManagementFromZFrmControllerService1;
                    return _this;
                }
                rootviewmodelzdyDeletDate1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('zdyDeletDate', function (context) {
                        var args = [
                            '{COMMAND~/params/selectid}'
                        ];
                        return _this.invoke(_this._DgYjylineManagementFromZFrmControllerService1, 'zdyDeletDate', args, context);
                    });
                };
                rootviewmodelzdyDeletDate1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelzdyDeletDate1'
                    }),
                    __metadata("design:paramtypes", [DgYjylineManagementFromZFrmControllerService])
                ], rootviewmodelzdyDeletDate1Handler);
                return rootviewmodelzdyDeletDate1Handler;
            }(CommandHandler));

            var Modalcontainer7687dgyjylinemanagementfromtEventDeclaration = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtEventDeclaration, _super);
                function Modalcontainer7687dgyjylinemanagementfromtEventDeclaration() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                /* 保存 */
                Modalcontainer7687dgyjylinemanagementfromtEventDeclaration.prototype.Save = function () { };
                __decorate([
                    NgDeclaration({
                        name: 'Save',
                        token: 'DgYjylineManagementFromZ-DgYjylineManagementFromT-2300744037',
                        params: {}
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", []),
                    __metadata("design:returntype", void 0)
                ], Modalcontainer7687dgyjylinemanagementfromtEventDeclaration.prototype, "Save", null);
                Modalcontainer7687dgyjylinemanagementfromtEventDeclaration = __decorate([
                    Injectable()
                ], Modalcontainer7687dgyjylinemanagementfromtEventDeclaration);
                return Modalcontainer7687dgyjylinemanagementfromtEventDeclaration;
            }(Declaration));

            var ɵ0$2 = { type: 'string' }, ɵ1$2 = { type: 'string' }, ɵ2$1 = { type: 'string' }, ɵ3$1 = { type: 'string' };
            var Modalcontainer7687dgyjylinemanagementfromtRootViewmodel = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtRootViewmodel, _super);
                function Modalcontainer7687dgyjylinemanagementfromtRootViewmodel() {
                    var _this = _super !== null && _super.apply(this, arguments) || this;
                    _this.bindingPath = '/';
                    _this.dom = {};
                    _this.childViewModels = {
                        'Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodel': 'basicFormViewmodel'
                    };
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype.Load1 = function (commandParam) { return; };
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype.LoadAndAdd1 = function (commandParam) { return; };
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype.LoadAndView1 = function (commandParam) { return; };
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype.LoadAndEdit1 = function (commandParam) { return; };
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype.Add1 = function (commandParam) { return; };
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype.Edit1 = function (commandParam) { return; };
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype.Save1 = function (commandParam) { return; };
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype.Cancel1 = function (commandParam) { return; };
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype.ChangeItem1 = function (commandParam) { return; };
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype.ChangeItem2 = function (commandParam) { return; };
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype.rootviewmodelClose1 = function (commandParam) { return; };
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype.rootviewmodelSaveAndClose1 = function (commandParam) { return; };
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype.method1 = function (commandParam) { return; };
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype.rootviewmodelbeforeSave1 = function (commandParam) { return; };
                __decorate([
                    NgCommand({
                        name: 'Load1',
                        params: {
                            action: '{UISTATE~/#{root-component}/action}'
                        },
                        paramDescriptions: {
                            action: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype, "Load1", null);
                __decorate([
                    NgCommand({
                        name: 'LoadAndAdd1',
                        params: {
                            transitionAction: 'Create'
                        },
                        paramDescriptions: {
                            transitionAction: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype, "LoadAndAdd1", null);
                __decorate([
                    NgCommand({
                        name: 'LoadAndView1',
                        params: {
                            id: '{UISTATE~/#{root-component}/id}',
                            transitionAction: 'Cancel',
                            transitionActionParamName: ''
                        },
                        paramDescriptions: {
                            id: ɵ0$2,
                            transitionAction: { type: 'string' },
                            transitionActionParamName: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype, "LoadAndView1", null);
                __decorate([
                    NgCommand({
                        name: 'LoadAndEdit1',
                        params: {
                            id: '{UISTATE~/#{root-component}/id}',
                            transitionAction: 'Edit',
                            transitionActionParamName: ''
                        },
                        paramDescriptions: {
                            id: ɵ1$2,
                            transitionAction: { type: 'string' },
                            transitionActionParamName: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype, "LoadAndEdit1", null);
                __decorate([
                    NgCommand({
                        name: 'Add1',
                        params: {
                            transitionAction: 'Create'
                        },
                        paramDescriptions: {
                            transitionAction: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype, "Add1", null);
                __decorate([
                    NgCommand({
                        name: 'Edit1',
                        params: {
                            transitionAction: 'Edit'
                        },
                        paramDescriptions: {
                            transitionAction: { type: '' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype, "Edit1", null);
                __decorate([
                    NgCommand({
                        name: 'Save1',
                        params: {
                            transitionAction: 'Cancel',
                            successMsg: ''
                        },
                        paramDescriptions: {
                            transitionAction: { type: 'string' },
                            successMsg: { type: '' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype, "Save1", null);
                __decorate([
                    NgCommand({
                        name: 'Cancel1',
                        params: {
                            transitionAction: 'Cancel'
                        },
                        paramDescriptions: {
                            transitionAction: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype, "Cancel1", null);
                __decorate([
                    NgCommand({
                        name: 'ChangeItem1',
                        params: {
                            id: '{DATA~/#{root-component}/id}',
                            type: 'prev',
                            transitionAction: 'Cancel'
                        },
                        paramDescriptions: {
                            id: ɵ2$1,
                            type: { type: 'string' },
                            transitionAction: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype, "ChangeItem1", null);
                __decorate([
                    NgCommand({
                        name: 'ChangeItem2',
                        params: {
                            id: '{DATA~/#{root-component}/id}',
                            type: 'next',
                            transitionAction: 'Cancel'
                        },
                        paramDescriptions: {
                            id: ɵ3$1,
                            type: { type: 'string' },
                            transitionAction: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype, "ChangeItem2", null);
                __decorate([
                    NgCommand({
                        name: 'rootviewmodelClose1',
                        params: {}
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype, "rootviewmodelClose1", null);
                __decorate([
                    NgCommand({
                        name: 'rootviewmodelSaveAndClose1',
                        params: {
                            transitionAction: ''
                        },
                        paramDescriptions: {
                            transitionAction: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype, "rootviewmodelSaveAndClose1", null);
                __decorate([
                    NgCommand({
                        name: 'method1',
                        params: {}
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype, "method1", null);
                __decorate([
                    NgCommand({
                        name: 'rootviewmodelbeforeSave1',
                        params: {}
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodel.prototype, "rootviewmodelbeforeSave1", null);
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodel = __decorate([
                    Injectable()
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodel);
                return Modalcontainer7687dgyjylinemanagementfromtRootViewmodel;
            }(ViewModel));

            var Modalcontainer7687dgyjylinemanagementfromtGCJMHQYGZZXGL30b9Entity = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtGCJMHQYGZZXGL30b9Entity, _super);
                function Modalcontainer7687dgyjylinemanagementfromtGCJMHQYGZZXGL30b9Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'MomWorkCenterName',
                        dataField: 'momWorkCenterName',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWorkCenterName.MomWorkCenterName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtGCJMHQYGZZXGL30b9Entity.prototype, "momWorkCenterName", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomWorkCenterName',
                        dataField: 'momWorkCenterName_MomWorkCenterName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWorkCenterName.MomWorkCenterName_MomWorkCenterName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtGCJMHQYGZZXGL30b9Entity.prototype, "momWorkCenterName_MomWorkCenterName", void 0);
                Modalcontainer7687dgyjylinemanagementfromtGCJMHQYGZZXGL30b9Entity = __decorate([
                    NgEntity({
                        originalCode: "MomWorkCenterName",
                        nodeCode: "momWorkCenterName"
                    })
                ], Modalcontainer7687dgyjylinemanagementfromtGCJMHQYGZZXGL30b9Entity);
                return Modalcontainer7687dgyjylinemanagementfromtGCJMHQYGZZXGL30b9Entity;
            }(Entity));

            var Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity, _super);
                function Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'CreatedBy',
                        dataField: 'createdBy',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomCreateEdit.CreatedBy',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [256],
                                message: '最大长度为256',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity.prototype, "createdBy", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'CreatedOn',
                        dataField: 'createdOn',
                        originalDataFieldType: 'DateTime',
                        initValue: '0001-01-01T00:00:00',
                        path: 'MomCreateEdit.CreatedOn',
                        enableTimeZone: true,
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity.prototype, "createdOn", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'LastChangedBy',
                        dataField: 'lastChangedBy',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomCreateEdit.LastChangedBy',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [256],
                                message: '最大长度为256',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity.prototype, "lastChangedBy", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'LastChangedOn',
                        dataField: 'lastChangedOn',
                        originalDataFieldType: 'DateTime',
                        initValue: '0001-01-01T00:00:00',
                        path: 'MomCreateEdit.LastChangedOn',
                        enableTimeZone: true,
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity.prototype, "lastChangedOn", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'CreatedById',
                        dataField: 'createdById',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomCreateEdit.CreatedById',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity.prototype, "createdById", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'LastChangedById',
                        dataField: 'lastChangedById',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomCreateEdit.LastChangedById',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity.prototype, "lastChangedById", void 0);
                Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity = __decorate([
                    NgEntity({
                        originalCode: "MomCreateEdit",
                        nodeCode: "momCreateEdit"
                    })
                ], Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity);
                return Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity;
            }(Entity));

            var Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXX2a3dEntity = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXX2a3dEntity, _super);
                function Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXX2a3dEntity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'MomXBK',
                        dataField: 'momXBK',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomXBK.MomXBK',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXX2a3dEntity.prototype, "momXBK", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomReservoirAreaName',
                        dataField: 'momXBK_MomReservoirAreaName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomXBK.MomXBK_MomReservoirAreaName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [99],
                                message: '最大长度为99',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXX2a3dEntity.prototype, "momXBK_MomReservoirAreaName", void 0);
                Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXX2a3dEntity = __decorate([
                    NgEntity({
                        originalCode: "MomXBK",
                        nodeCode: "momXBK"
                    })
                ], Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXX2a3dEntity);
                return Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXX2a3dEntity;
            }(Entity));

            var Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXXDc83Entity = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXXDc83Entity, _super);
                function Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXXDc83Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'MomStore',
                        dataField: 'momStore',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomStore.MomStore',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXXDc83Entity.prototype, "momStore", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'ID',
                        dataField: 'momStore_ID',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomStore.MomStore_ID',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXXDc83Entity.prototype, "momStore_ID", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomReservoirAreaName',
                        dataField: 'momStore_MomReservoirAreaName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomStore.MomStore_MomReservoirAreaName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [99],
                                message: '最大长度为99',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXXDc83Entity.prototype, "momStore_MomReservoirAreaName", void 0);
                Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXXDc83Entity = __decorate([
                    NgEntity({
                        originalCode: "MomStore",
                        nodeCode: "momStore"
                    })
                ], Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXXDc83Entity);
                return Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXXDc83Entity;
            }(Entity));

            var Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity, _super);
                function Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'ID',
                        dataField: 'id',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'ID',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            },
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "id", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'Version',
                        dataField: 'version',
                        originalDataFieldType: 'DateTime',
                        initValue: '0001-01-01T00:00:00',
                        path: 'Version',
                        enableTimeZone: true,
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "version", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomLineCode',
                        dataField: 'momLineCode',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomLineCode',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momLineCode", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomLineName',
                        dataField: 'momLineName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomLineName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momLineName", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomProductionType',
                        dataField: 'momProductionType',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomProductionType',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momProductionType", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy1',
                        dataField: 'momBy1',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy1',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momBy1", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy2',
                        dataField: 'momBy2',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy2',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momBy2", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy3',
                        dataField: 'momBy3',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy3',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momBy3", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy4',
                        dataField: 'momBy4',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy4',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momBy4", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy5',
                        dataField: 'momBy5',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy5',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momBy5", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy6',
                        dataField: 'momBy6',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy6',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momBy6", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy7',
                        dataField: 'momBy7',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy7',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momBy7", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy8',
                        dataField: 'momBy8',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy8',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momBy8", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy9',
                        dataField: 'momBy9',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy9',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momBy9", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy10',
                        dataField: 'momBy10',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBy10',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momBy10", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDataState',
                        dataField: 'momDataState',
                        originalDataFieldType: 'Boolean',
                        initValue: false,
                        path: 'MomDataState',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momDataState", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomLineMethod',
                        dataField: 'momLineMethod',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomLineMethod',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momLineMethod", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomLineState',
                        dataField: 'momLineState',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '1',
                        path: 'MomLineState',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momLineState", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomFeature',
                        dataField: 'momFeature',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomFeature',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momFeature", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomIsSawing',
                        dataField: 'momIsSawing',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomIsSawing',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momIsSawing", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomSawingOnelength',
                        dataField: 'momSawingOnelength',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomSawingOnelength',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momSawingOnelength", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomProductionlinebpan',
                        dataField: 'momProductionlinebpan',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomProductionlinebpan',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momProductionlinebpan", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomLineType',
                        dataField: 'momLineType',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '1',
                        path: 'MomLineType',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momLineType", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'currentDate',
                        dataField: 'currentDate',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'currentDate',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "currentDate", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'serialNumber',
                        dataField: 'serialNumber',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'serialNumber',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "serialNumber", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'workshopCode',
                        dataField: 'workshopCode',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'workshopCode',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "workshopCode", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momWorkCenterName',
                        originalDataField: 'MomWorkCenterName',
                        type: Modalcontainer7687dgyjylinemanagementfromtGCJMHQYGZZXGL30b9Entity
                    }),
                    __metadata("design:type", Modalcontainer7687dgyjylinemanagementfromtGCJMHQYGZZXGL30b9Entity)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momWorkCenterName", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momCreateEdit',
                        originalDataField: 'MomCreateEdit',
                        type: Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity
                    }),
                    __metadata("design:type", Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momCreateEdit", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momXBK',
                        originalDataField: 'MomXBK',
                        type: Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXX2a3dEntity
                    }),
                    __metadata("design:type", Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXX2a3dEntity)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momXBK", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momStore',
                        originalDataField: 'MomStore',
                        type: Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXXDc83Entity
                    }),
                    __metadata("design:type", Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXXDc83Entity)
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity.prototype, "momStore", void 0);
                Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity = __decorate([
                    NgEntity({
                        originalCode: "DgYjylineManagement",
                        nodeCode: "dgYjylineManagements"
                    })
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity);
                return Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity;
            }(Entity));

            var Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementProxy = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementProxy, _super);
                function Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementProxy(httpClient, uriService) {
                    var _this = _super.call(this, httpClient, uriService) || this;
                    _this.apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgyjylinemanagementfromt_frm';
                    _this.baseUri = uriService.extendUri(_this.apiUrl);
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementProxy = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [HttpClient,
                        UriService])
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementProxy);
                return Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementProxy;
            }(BefProxy));

            var Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository, _super);
                function Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository(injector) {
                    var _this = _super.call(this, injector) || this;
                    _this.name = 'Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository';
                    _this.paginationInfo = {};
                    _this.proxy = injector.get(Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementProxy, null);
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository = __decorate([
                    Injectable(),
                    NgRepository({
                        apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgyjylinemanagementfromt_frm',
                        entityType: Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity
                    }),
                    __metadata("design:paramtypes", [Injector])
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository);
                return Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository;
            }(BefRepository));

            var lang$1 = { "zh-CHS": { "TextBox/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/placeHolder": "", "button-add": "新增", "button-edit": "编辑", "momBy1_7b95f886_f4x2": "备用字段1", "TextBox/momBy1_7b95f886_f4x2/placeHolder": "", "momBy1_7b95f886_uj9z": "备用字段1", "TextBox/momBy1_7b95f886_uj9z/placeHolder": "", "momBy2_016f022e_gsh7": "备用字段2", "TextBox/momBy2_016f022e_gsh7/placeHolder": "", "TextBox/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/placeHolder": "", "momXBK_MomXBK_MomReservoirAreaName_6284d758_jzf6": "线边库", "LookupEdit/momXBK_MomXBK_MomReservoirAreaName_6284d758_jzf6/placeHolder": "", "LookupEdit/momXBK_MomXBK_MomReservoirAreaName_6284d758_jzf6/dialogTitle": "", "root-component": "", "root-layout": "", "page-header": "", "header-nav": "", "header-title-container": "", "page-header-title": "", "title": "产线管理维护", "page-header-toolbar": "", "button-save": "保存", "button-cancel": "取消", "main-container": "", "like-card-container": "", "basic-form-component-ref": "", "basic-form-component": "", "basic-form-section": "", "Section/basic-form-section/mainTitle": "基本信息", "Section/basic-form-section/subTitle": "", "basic-form-layout": "", "momLineCode_6bd0d227_ihes": "产线编码", "TextBox/momLineCode_6bd0d227_ihes/placeHolder": "", "momLineName_51b34e7a_2afc": "产线名称", "TextBox/momLineName_51b34e7a_2afc/placeHolder": "", "momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m": "工作中心名称", "LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/placeHolder": "", "LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/dialogTitle": "", "momProductionType_ac9bd51a_wah9": "生产类型", "EnumField/momProductionType_ac9bd51a_wah9/placeHolder": "", "EnumField/momProductionType_ac9bd51a_wah9/enumData/0": "连续生产", "EnumField/momProductionType_ac9bd51a_wah9/enumData/1": "不连续生产", "momLineMethod_8a1b0be4_srxe": "产线方式", "EnumField/momLineMethod_8a1b0be4_srxe/placeHolder": "", "EnumField/momLineMethod_8a1b0be4_srxe/enumData/0": "手动", "EnumField/momLineMethod_8a1b0be4_srxe/enumData/1": "自动", "momLineType_da218704_bniv": "产线类型", "EnumField/momLineType_da218704_bniv/placeHolder": "", "EnumField/momLineType_da218704_bniv/enumData/1": "备料设备", "EnumField/momLineType_da218704_bniv/enumData/2": "对接焊设备", "EnumField/momLineType_da218704_bniv/enumData/3": "弯管设备", "EnumField/momLineType_da218704_bniv/enumData/4": "装配设备", "momFeature_7d19d85e_0ib6": "产线特征信息", "EnumField/momFeature_7d19d85e_0ib6/placeHolder": "", "EnumField/momFeature_7d19d85e_0ib6/enumData/0": "没有特殊处理", "EnumField/momFeature_7d19d85e_0ib6/enumData/1": "代表在0.5-1M 时先切第一段", "EnumField/momFeature_7d19d85e_0ib6/enumData/2": "代表切完后再完全其他工序", "momProductionlinebpan_cb09f20b_kvbp": "产线所属跨", "EnumField/momProductionlinebpan_cb09f20b_kvbp/placeHolder": "", "EnumField/momProductionlinebpan_cb09f20b_kvbp/enumData/0": "5跨", "EnumField/momProductionlinebpan_cb09f20b_kvbp/enumData/1": "7跨", "momIsSawing_20fd8fc7_uq8k": "可同时锯切两根", "EnumField/momIsSawing_20fd8fc7_uq8k/placeHolder": "", "EnumField/momIsSawing_20fd8fc7_uq8k/enumData/0": "是", "EnumField/momIsSawing_20fd8fc7_uq8k/enumData/1": "否", "momSawingOnelength_0d4d880b_lg0c": "是否锯切第一段可允许长度在0.5-1m", "EnumField/momSawingOnelength_0d4d880b_lg0c/placeHolder": "", "EnumField/momSawingOnelength_0d4d880b_lg0c/enumData/0": "是", "EnumField/momSawingOnelength_0d4d880b_lg0c/enumData/1": "否", "momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph": "库区名称", "LookupEdit/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/placeHolder": "", "LookupEdit/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/dialogTitle": "", "workshopCode_d271f54f_x8a2": "车间编码", "EnumField/workshopCode_d271f54f_x8a2/placeHolder": "", "EnumField/workshopCode_d271f54f_x8a2/enumData/0": "A102", "EnumField/workshopCode_d271f54f_x8a2/enumData/1": "A102_2" } };
            var Modalcontainer7687dgyjylinemanagementfromtLangPipe = /** @class */ (function () {
                function Modalcontainer7687dgyjylinemanagementfromtLangPipe(translate, http) {
                    this.translate = translate;
                    this.http = http;
                }
                Modalcontainer7687dgyjylinemanagementfromtLangPipe.prototype.transform = function (key, langCode, defaultValue) {
                    var translateValue = this.translate.instant(key);
                    if (translateValue == "JitI18nDefaultValue") {
                        return defaultValue ? defaultValue : "";
                    }
                    return translateValue;
                };
                Modalcontainer7687dgyjylinemanagementfromtLangPipe = __decorate([
                    Pipe({ name: 'lang' }),
                    __metadata("design:paramtypes", [TranslateService, HttpClient])
                ], Modalcontainer7687dgyjylinemanagementfromtLangPipe);
                return Modalcontainer7687dgyjylinemanagementfromtLangPipe;
            }());
            var Modalcontainer7687dgyjylinemanagementfromtSafeHtmlPipe = /** @class */ (function () {
                function Modalcontainer7687dgyjylinemanagementfromtSafeHtmlPipe(sanitizer) {
                    this.sanitizer = sanitizer;
                }
                Modalcontainer7687dgyjylinemanagementfromtSafeHtmlPipe.prototype.transform = function (url) {
                    if (!url) {
                        url = "";
                    }
                    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
                };
                Modalcontainer7687dgyjylinemanagementfromtSafeHtmlPipe = __decorate([
                    Pipe({ name: 'safeHtml' }),
                    __metadata("design:paramtypes", [DomSanitizer])
                ], Modalcontainer7687dgyjylinemanagementfromtSafeHtmlPipe);
                return Modalcontainer7687dgyjylinemanagementfromtSafeHtmlPipe;
            }());
            var Modalcontainer7687dgyjylinemanagementfromtLangService = /** @class */ (function () {
                function Modalcontainer7687dgyjylinemanagementfromtLangService(translate) {
                    this.translate = translate;
                }
                Modalcontainer7687dgyjylinemanagementfromtLangService.prototype.transform = function (key, langCode, defaultValue) {
                    var translateValue = this.translate.instant(key);
                    if (translateValue == "JitI18nDefaultValue") {
                        return defaultValue ? defaultValue : "";
                    }
                    return translateValue;
                };
                Modalcontainer7687dgyjylinemanagementfromtLangService.prototype.getCurrentLanguage = function () {
                    return this.translate.currentLang;
                };
                Modalcontainer7687dgyjylinemanagementfromtLangService = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [TranslateService])
                ], Modalcontainer7687dgyjylinemanagementfromtLangService);
                return Modalcontainer7687dgyjylinemanagementfromtLangService;
            }());
            var Modalcontainer7687dgyjylinemanagementfromtTranslateResolveService = /** @class */ (function () {
                function Modalcontainer7687dgyjylinemanagementfromtTranslateResolveService(translate, http) {
                    this.translate = translate;
                    this.http = http;
                    translate.defaultLang = 'zh-CHS';
                    translate.setTranslation('zh-CHS', lang$1['zh-CHS']);
                }
                Modalcontainer7687dgyjylinemanagementfromtTranslateResolveService.prototype.resolve = function (route, state) {
                    var _this = this;
                    var langCode = localStorage.getItem('languageCode');
                    if (!langCode) {
                        langCode = "zh-CHS";
                    }
                    if (this.translate.defaultLang === langCode) {
                        this.translate.setTranslation('zh-CHS', lang$1['zh-CHS']);
                        return of(this.translate[langCode]);
                    }
                    else {
                        var httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgcxgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap(function (data) {
                            var currentVersion = null;
                            if (data instanceof Array) {
                                var versionKey_1 = "dgyjylinemanagementfromt/" + langCode + ".json";
                                data.forEach(function (item) {
                                    if (item.category == "i18n" && item.key == versionKey_1) {
                                        currentVersion = item.value;
                                    }
                                });
                            }
                            _this.translate.defaultLang = langCode;
                            _this.translate.currentLang = langCode;
                            var tran = _this.translate.getTranslation(langCode).pipe(catchError(function (err) {
                                console.error("read resource file failed,please check!!! " + err);
                                return of(err);
                            }));
                            return tran;
                        }));
                        return httpOb;
                    }
                };
                Modalcontainer7687dgyjylinemanagementfromtTranslateResolveService = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [TranslateService, HttpClient])
                ], Modalcontainer7687dgyjylinemanagementfromtTranslateResolveService);
                return Modalcontainer7687dgyjylinemanagementfromtTranslateResolveService;
            }());

            var Modalcontainer7687dgyjylinemanagementfromtRootViewmodelForm = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtRootViewmodelForm, _super);
                function Modalcontainer7687dgyjylinemanagementfromtRootViewmodelForm() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodelForm = __decorate([
                    Injectable(),
                    NgValidateForm({
                        formGroupName: '产线管理',
                        enableValidate: false
                    }),
                    Injectable()
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelForm);
                return Modalcontainer7687dgyjylinemanagementfromtRootViewmodelForm;
            }(Form));

            var ɵ0$3 = function (context) { return context.state === 'init'; }, ɵ1$3 = function (context) { return context.state === 'add' || context.state === 'edit'; }, ɵ2$2 = function (context) { return context.state === 'init'; }, ɵ3$2 = function (context) { return context.state === 'add' || context.state === 'edit'; }, ɵ4 = function (context) { return context.state === 'init'; }, ɵ5 = function (context) { return context.state === 'add' || context.state === 'edit'; }, ɵ6 = function (context) { return context.state === 'add' || context.state === 'edit'; }, ɵ7 = function (context) { return context.state === 'add' || context.state === 'edit'; };
            var Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine, _super);
                function Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgState({ name: "新增" }),
                    __metadata("design:type", State)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine.prototype, "add", void 0);
                __decorate([
                    NgState({
                        initialState: true,
                        name: "初始"
                    }),
                    __metadata("design:type", State)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine.prototype, "init", void 0);
                __decorate([
                    NgState({ name: "编辑" }),
                    __metadata("design:type", State)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine.prototype, "edit", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ0$3
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine.prototype, "canRemove", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ1$3
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine.prototype, "editable", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ2$2
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine.prototype, "canEdit", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ3$2
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine.prototype, "canRemoveDetail", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ4
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine.prototype, "canAdd", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ5
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine.prototype, "canSave", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ6
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine.prototype, "canCancel", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ7
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine.prototype, "canAddDetail", void 0);
                __decorate([
                    NgAction({
                        transitTo: 'init'
                    }),
                    __metadata("design:type", Function)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine.prototype, "Cancel", void 0);
                __decorate([
                    NgAction({
                        transitTo: 'add'
                    }),
                    __metadata("design:type", Function)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine.prototype, "Create", void 0);
                __decorate([
                    NgAction({
                        transitTo: 'edit'
                    }),
                    __metadata("design:type", Function)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine.prototype, "Edit", void 0);
                __decorate([
                    NgAction({
                        transitTo: 'init'
                    }),
                    __metadata("design:type", Function)
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine.prototype, "Save", void 0);
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine = __decorate([
                    Injectable()
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine);
                return Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine;
            }(StateMachine));

            var Modalcontainer7687dgyjylinemanagementfromtRootViewmodelUIState = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtRootViewmodelUIState, _super);
                function Modalcontainer7687dgyjylinemanagementfromtRootViewmodelUIState() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                Modalcontainer7687dgyjylinemanagementfromtRootViewmodelUIState = __decorate([
                    Injectable()
                ], Modalcontainer7687dgyjylinemanagementfromtRootViewmodelUIState);
                return Modalcontainer7687dgyjylinemanagementfromtRootViewmodelUIState;
            }(UIState));

            var Modalcontainer7687dgyjylinemanagementfromtLoad1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtLoad1Handler, _super);
                function Modalcontainer7687dgyjylinemanagementfromtLoad1Handler(_NavigationMiddlewareService1, _CommandService1) {
                    var _this = _super.call(this) || this;
                    _this._NavigationMiddlewareService1 = _NavigationMiddlewareService1;
                    _this._CommandService1 = _CommandService1;
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtLoad1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('onClosing', function (context) {
                        var args = [];
                        return _this.invoke(_this._NavigationMiddlewareService1, 'onClosing', args, context);
                    });
                    this.addTask('execute', function (context) {
                        var args = [
                            '{COMMAND~/params/action}'
                        ];
                        return _this.invoke(_this._CommandService1, 'execute', args, context);
                    });
                    this.addLink('onClosing', 'execute', "1==1");
                };
                Modalcontainer7687dgyjylinemanagementfromtLoad1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Load1'
                    }),
                    __metadata("design:paramtypes", [NavigationMiddlewareService,
                        CommandService])
                ], Modalcontainer7687dgyjylinemanagementfromtLoad1Handler);
                return Modalcontainer7687dgyjylinemanagementfromtLoad1Handler;
            }(CommandHandler));

            var Modalcontainer7687dgyjylinemanagementfromtLoadAndAdd1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtLoadAndAdd1Handler, _super);
                function Modalcontainer7687dgyjylinemanagementfromtLoadAndAdd1Handler(_CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtLoadAndAdd1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('add', function (context) {
                        var args = [];
                        return _this.invoke(_this._CardDataService1, 'add', args, context);
                    });
                    this.addTask('transit', function (context) {
                        var args = [
                            '{COMMAND~/params/transitionAction}'
                        ];
                        return _this.invoke(_this._StateMachineService1, 'transit', args, context);
                    });
                    this.addLink('add', 'transit', "1==1");
                };
                Modalcontainer7687dgyjylinemanagementfromtLoadAndAdd1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'LoadAndAdd1'
                    }),
                    __metadata("design:paramtypes", [CardDataService,
                        StateMachineService])
                ], Modalcontainer7687dgyjylinemanagementfromtLoadAndAdd1Handler);
                return Modalcontainer7687dgyjylinemanagementfromtLoadAndAdd1Handler;
            }(CommandHandler));

            var Modalcontainer7687dgyjylinemanagementfromtLoadAndView1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtLoadAndView1Handler, _super);
                function Modalcontainer7687dgyjylinemanagementfromtLoadAndView1Handler(_CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtLoadAndView1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('onLoading', function (context) {
                        var args = [
                            '{COMMAND~/params/transitionActionParamName}'
                        ];
                        return _this.invoke(_this._CardDataService1, 'onLoading', args, context);
                    });
                    this.addTask('load', function (context) {
                        var args = [
                            '{COMMAND~/params/id}'
                        ];
                        return _this.invoke(_this._CardDataService1, 'load', args, context);
                    });
                    this.addTask('transit', function (context) {
                        var args = [
                            '{COMMAND~/params/transitionAction}'
                        ];
                        return _this.invoke(_this._StateMachineService1, 'transit', args, context);
                    });
                    this.addLink('onLoading', 'load', "1==1");
                    this.addLink('load', 'transit', "1==1");
                };
                Modalcontainer7687dgyjylinemanagementfromtLoadAndView1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'LoadAndView1'
                    }),
                    __metadata("design:paramtypes", [CardDataService,
                        StateMachineService])
                ], Modalcontainer7687dgyjylinemanagementfromtLoadAndView1Handler);
                return Modalcontainer7687dgyjylinemanagementfromtLoadAndView1Handler;
            }(CommandHandler));

            var Modalcontainer7687dgyjylinemanagementfromtLoadAndEdit1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtLoadAndEdit1Handler, _super);
                function Modalcontainer7687dgyjylinemanagementfromtLoadAndEdit1Handler(_CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtLoadAndEdit1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('onLoading', function (context) {
                        var args = [
                            '{COMMAND~/params/transitionActionParamName}'
                        ];
                        return _this.invoke(_this._CardDataService1, 'onLoading', args, context);
                    });
                    this.addTask('load', function (context) {
                        var args = [
                            '{COMMAND~/params/id}'
                        ];
                        return _this.invoke(_this._CardDataService1, 'load', args, context);
                    });
                    this.addTask('transit', function (context) {
                        var args = [
                            '{COMMAND~/params/transitionAction}'
                        ];
                        return _this.invoke(_this._StateMachineService1, 'transit', args, context);
                    });
                    this.addLink('onLoading', 'load', "1==1");
                    this.addLink('load', 'transit', "1==1");
                };
                Modalcontainer7687dgyjylinemanagementfromtLoadAndEdit1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'LoadAndEdit1'
                    }),
                    __metadata("design:paramtypes", [CardDataService,
                        StateMachineService])
                ], Modalcontainer7687dgyjylinemanagementfromtLoadAndEdit1Handler);
                return Modalcontainer7687dgyjylinemanagementfromtLoadAndEdit1Handler;
            }(CommandHandler));

            var Modalcontainer7687dgyjylinemanagementfromtAdd1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtAdd1Handler, _super);
                function Modalcontainer7687dgyjylinemanagementfromtAdd1Handler(_CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtAdd1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('add', function (context) {
                        var args = [];
                        return _this.invoke(_this._CardDataService1, 'add', args, context);
                    });
                    this.addTask('transit', function (context) {
                        var args = [
                            '{COMMAND~/params/transitionAction}'
                        ];
                        return _this.invoke(_this._StateMachineService1, 'transit', args, context);
                    });
                    this.addLink('add', 'transit', "1==1");
                };
                Modalcontainer7687dgyjylinemanagementfromtAdd1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Add1'
                    }),
                    __metadata("design:paramtypes", [CardDataService,
                        StateMachineService])
                ], Modalcontainer7687dgyjylinemanagementfromtAdd1Handler);
                return Modalcontainer7687dgyjylinemanagementfromtAdd1Handler;
            }(CommandHandler));

            var Modalcontainer7687dgyjylinemanagementfromtEdit1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtEdit1Handler, _super);
                function Modalcontainer7687dgyjylinemanagementfromtEdit1Handler(_CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtEdit1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('checkBeforeUpdate', function (context) {
                        var args = [];
                        return _this.invoke(_this._CardDataService1, 'checkBeforeUpdate', args, context);
                    });
                    this.addTask('update', function (context) {
                        var args = [];
                        return _this.invoke(_this._CardDataService1, 'update', args, context);
                    });
                    this.addTask('transit', function (context) {
                        var args = [
                            '{COMMAND~/params/transitionAction}'
                        ];
                        return _this.invoke(_this._StateMachineService1, 'transit', args, context);
                    });
                    this.addLink('checkBeforeUpdate', 'update', "1==1");
                    this.addLink('update', 'transit', "1==1");
                };
                Modalcontainer7687dgyjylinemanagementfromtEdit1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Edit1'
                    }),
                    __metadata("design:paramtypes", [CardDataService,
                        StateMachineService])
                ], Modalcontainer7687dgyjylinemanagementfromtEdit1Handler);
                return Modalcontainer7687dgyjylinemanagementfromtEdit1Handler;
            }(CommandHandler));

            var Modalcontainer7687dgyjylinemanagementfromtSave1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtSave1Handler, _super);
                function Modalcontainer7687dgyjylinemanagementfromtSave1Handler(_ValidationService1, _EndEditService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ValidationService1 = _ValidationService1;
                    _this._EndEditService1 = _EndEditService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtSave1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('endEdit', function (context) {
                        var args = [];
                        return _this.invoke(_this._EndEditService1, 'endEdit', args, context);
                    });
                    this.addTask('validateCurrentRow', function (context) {
                        var args = [];
                        return _this.invoke(_this._ValidationService1, 'validateCurrentRow', args, context);
                    });
                    this.addTask('save', function (context) {
                        var args = [
                            '{COMMAND~/params/successMsg}'
                        ];
                        return _this.invoke(_this._CardDataService1, 'save', args, context);
                    });
                    this.addTask('update', function (context) {
                        var args = [];
                        return _this.invoke(_this._CardDataService1, 'update', args, context);
                    });
                    this.addTask('resetValidation', function (context) {
                        var args = [];
                        return _this.invoke(_this._ValidationService1, 'resetValidation', args, context);
                    });
                    this.addTask('transit', function (context) {
                        var args = [
                            '{COMMAND~/params/transitionAction}'
                        ];
                        return _this.invoke(_this._StateMachineService1, 'transit', args, context);
                    });
                    this.addLink('endEdit', 'validateCurrentRow', "1==1");
                    this.addLink('validateCurrentRow', 'save', "1==1");
                    this.addLink('save', 'update', "1==1");
                    this.addLink('update', 'resetValidation', "1==1");
                    this.addLink('resetValidation', 'transit', "1==1");
                };
                Modalcontainer7687dgyjylinemanagementfromtSave1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Save1'
                    }),
                    __metadata("design:paramtypes", [ValidationService,
                        EndEditService,
                        CardDataService,
                        StateMachineService])
                ], Modalcontainer7687dgyjylinemanagementfromtSave1Handler);
                return Modalcontainer7687dgyjylinemanagementfromtSave1Handler;
            }(CommandHandler));

            var Modalcontainer7687dgyjylinemanagementfromtCancel1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtCancel1Handler, _super);
                function Modalcontainer7687dgyjylinemanagementfromtCancel1Handler(_ValidationService1, _EndEditService1, _PaginationService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ValidationService1 = _ValidationService1;
                    _this._EndEditService1 = _EndEditService1;
                    _this._PaginationService1 = _PaginationService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtCancel1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('endEdit', function (context) {
                        var args = [];
                        return _this.invoke(_this._EndEditService1, 'endEdit', args, context);
                    });
                    this.addTask('cancel', function (context) {
                        var args = [];
                        return _this.invoke(_this._CardDataService1, 'cancel', args, context);
                    });
                    this.addTask('resetChildrenPagination', function (context) {
                        var args = [];
                        return _this.invoke(_this._PaginationService1, 'resetChildrenPagination', args, context);
                    });
                    this.addTask('reload', function (context) {
                        var args = [];
                        return _this.invoke(_this._CardDataService1, 'reload', args, context);
                    });
                    this.addTask('transit', function (context) {
                        var args = [
                            '{COMMAND~/params/transitionAction}'
                        ];
                        return _this.invoke(_this._StateMachineService1, 'transit', args, context);
                    });
                    this.addTask('resetValidation', function (context) {
                        var args = [];
                        return _this.invoke(_this._ValidationService1, 'resetValidation', args, context);
                    });
                    this.addLink('endEdit', 'cancel', "1==1");
                    this.addLink('cancel', 'resetChildrenPagination', "1==1");
                    this.addLink('resetChildrenPagination', 'reload', "1==1");
                    this.addLink('reload', 'transit', "1==1");
                    this.addLink('transit', 'resetValidation', "1==1");
                };
                Modalcontainer7687dgyjylinemanagementfromtCancel1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Cancel1'
                    }),
                    __metadata("design:paramtypes", [ValidationService,
                        EndEditService,
                        PaginationService,
                        CardDataService,
                        StateMachineService])
                ], Modalcontainer7687dgyjylinemanagementfromtCancel1Handler);
                return Modalcontainer7687dgyjylinemanagementfromtCancel1Handler;
            }(CommandHandler));

            var Modalcontainer7687dgyjylinemanagementfromtChangeItem1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtChangeItem1Handler, _super);
                function Modalcontainer7687dgyjylinemanagementfromtChangeItem1Handler(_ChangeItemService1, _PaginationService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ChangeItemService1 = _ChangeItemService1;
                    _this._PaginationService1 = _PaginationService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtChangeItem1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('changeItem', function (context) {
                        var args = [
                            '{COMMAND~/params/type}',
                            '{COMMAND~/params/id}',
                            '{UISTATE~/root-component/innerData/WEB_FORM_ROUTER_PARENT_ID}'
                        ];
                        return _this.invoke(_this._ChangeItemService1, 'changeItem', args, context);
                    });
                    this.addTask('resetChildrenPagination', function (context) {
                        var args = [];
                        return _this.invoke(_this._PaginationService1, 'resetChildrenPagination', args, context);
                    });
                    this.addTask('load', function (context) {
                        var args = [
                            '{COMMAND~/results/changeItem}'
                        ];
                        return _this.invoke(_this._CardDataService1, 'load', args, context);
                    });
                    this.addTask('transit', function (context) {
                        var args = [
                            '{COMMAND~/params/transitionAction}'
                        ];
                        return _this.invoke(_this._StateMachineService1, 'transit', args, context);
                    });
                    this.addLink('changeItem', 'resetChildrenPagination', "1==1");
                    this.addLink('resetChildrenPagination', 'load', "1==1");
                    this.addLink('load', 'transit', "1==1");
                };
                Modalcontainer7687dgyjylinemanagementfromtChangeItem1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'ChangeItem1'
                    }),
                    __metadata("design:paramtypes", [ChangeItemService,
                        PaginationService,
                        CardDataService,
                        StateMachineService])
                ], Modalcontainer7687dgyjylinemanagementfromtChangeItem1Handler);
                return Modalcontainer7687dgyjylinemanagementfromtChangeItem1Handler;
            }(CommandHandler));

            var Modalcontainer7687dgyjylinemanagementfromtChangeItem2Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtChangeItem2Handler, _super);
                function Modalcontainer7687dgyjylinemanagementfromtChangeItem2Handler(_ChangeItemService1, _PaginationService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ChangeItemService1 = _ChangeItemService1;
                    _this._PaginationService1 = _PaginationService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtChangeItem2Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('changeItem', function (context) {
                        var args = [
                            '{COMMAND~/params/type}',
                            '{COMMAND~/params/id}',
                            '{UISTATE~/root-component/innerData/WEB_FORM_ROUTER_PARENT_ID}'
                        ];
                        return _this.invoke(_this._ChangeItemService1, 'changeItem', args, context);
                    });
                    this.addTask('resetChildrenPagination', function (context) {
                        var args = [];
                        return _this.invoke(_this._PaginationService1, 'resetChildrenPagination', args, context);
                    });
                    this.addTask('load', function (context) {
                        var args = [
                            '{COMMAND~/results/changeItem}'
                        ];
                        return _this.invoke(_this._CardDataService1, 'load', args, context);
                    });
                    this.addTask('transit', function (context) {
                        var args = [
                            '{COMMAND~/params/transitionAction}'
                        ];
                        return _this.invoke(_this._StateMachineService1, 'transit', args, context);
                    });
                    this.addLink('changeItem', 'resetChildrenPagination', "1==1");
                    this.addLink('resetChildrenPagination', 'load', "1==1");
                    this.addLink('load', 'transit', "1==1");
                };
                Modalcontainer7687dgyjylinemanagementfromtChangeItem2Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'ChangeItem2'
                    }),
                    __metadata("design:paramtypes", [ChangeItemService,
                        PaginationService,
                        CardDataService,
                        StateMachineService])
                ], Modalcontainer7687dgyjylinemanagementfromtChangeItem2Handler);
                return Modalcontainer7687dgyjylinemanagementfromtChangeItem2Handler;
            }(CommandHandler));

            var Modalcontainer7687dgyjylinemanagementfromtrootviewmodelClose1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtrootviewmodelClose1Handler, _super);
                function Modalcontainer7687dgyjylinemanagementfromtrootviewmodelClose1Handler(_EndEditService1, _NavigationService1) {
                    var _this = _super.call(this) || this;
                    _this._EndEditService1 = _EndEditService1;
                    _this._NavigationService1 = _NavigationService1;
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtrootviewmodelClose1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('endEdit', function (context) {
                        var args = [];
                        return _this.invoke(_this._EndEditService1, 'endEdit', args, context);
                    });
                    this.addTask('close', function (context) {
                        var args = [];
                        return _this.invoke(_this._NavigationService1, 'close', args, context);
                    });
                    this.addLink('endEdit', 'close', "1==1");
                };
                Modalcontainer7687dgyjylinemanagementfromtrootviewmodelClose1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelClose1'
                    }),
                    __metadata("design:paramtypes", [EndEditService,
                        NavigationService])
                ], Modalcontainer7687dgyjylinemanagementfromtrootviewmodelClose1Handler);
                return Modalcontainer7687dgyjylinemanagementfromtrootviewmodelClose1Handler;
            }(CommandHandler));

            var Modalcontainer7687dgyjylinemanagementfromtrootviewmodelSaveAndClose1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtrootviewmodelSaveAndClose1Handler, _super);
                function Modalcontainer7687dgyjylinemanagementfromtrootviewmodelSaveAndClose1Handler(_ValidationService1, _ListDataService1, _EndEditService1, _NavigationService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ValidationService1 = _ValidationService1;
                    _this._ListDataService1 = _ListDataService1;
                    _this._EndEditService1 = _EndEditService1;
                    _this._NavigationService1 = _NavigationService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtrootviewmodelSaveAndClose1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('endEdit', function (context) {
                        var args = [];
                        return _this.invoke(_this._EndEditService1, 'endEdit', args, context);
                    });
                    this.addTask('validateCurrentRow', function (context) {
                        var args = [];
                        return _this.invoke(_this._ValidationService1, 'validateCurrentRow', args, context);
                    });
                    this.addTask('save', function (context) {
                        var args = [
                            ''
                        ];
                        return _this.invoke(_this._ListDataService1, 'save', args, context);
                    });
                    this.addTask('transit', function (context) {
                        var args = [
                            '{COMMAND~/params/transitionAction}'
                        ];
                        return _this.invoke(_this._StateMachineService1, 'transit', args, context);
                    });
                    this.addTask('resetValidation', function (context) {
                        var args = [];
                        return _this.invoke(_this._ValidationService1, 'resetValidation', args, context);
                    });
                    this.addTask('close', function (context) {
                        var args = [];
                        return _this.invoke(_this._NavigationService1, 'close', args, context);
                    });
                    this.addLink('endEdit', 'validateCurrentRow', "1==1");
                    this.addLink('validateCurrentRow', 'save', "1==1");
                    this.addLink('save', 'transit', "1==1");
                    this.addLink('transit', 'resetValidation', "1==1");
                    this.addLink('resetValidation', 'close', "1==1");
                };
                Modalcontainer7687dgyjylinemanagementfromtrootviewmodelSaveAndClose1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelSaveAndClose1'
                    }),
                    __metadata("design:paramtypes", [ValidationService,
                        ListDataService,
                        EndEditService,
                        NavigationService,
                        StateMachineService])
                ], Modalcontainer7687dgyjylinemanagementfromtrootviewmodelSaveAndClose1Handler);
                return Modalcontainer7687dgyjylinemanagementfromtrootviewmodelSaveAndClose1Handler;
            }(CommandHandler));

            var Modalcontainer7687dgyjylinemanagementfromtmethod1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtmethod1Handler, _super);
                function Modalcontainer7687dgyjylinemanagementfromtmethod1Handler() {
                    return _super.call(this) || this;
                }
                Modalcontainer7687dgyjylinemanagementfromtmethod1Handler.prototype.schedule = function () {
                };
                Modalcontainer7687dgyjylinemanagementfromtmethod1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'method1'
                    }),
                    __metadata("design:paramtypes", [])
                ], Modalcontainer7687dgyjylinemanagementfromtmethod1Handler);
                return Modalcontainer7687dgyjylinemanagementfromtmethod1Handler;
            }(CommandHandler));

            var DgYjylineManagementFromTFrmControllerService = /** @class */ (function () {
                function DgYjylineManagementFromTFrmControllerService(commandService, frameContext) {
                    this.commandService = commandService;
                    this.frameContext = frameContext;
                }
                /**
                 * 保存前赋值状态
                 * @remarks
                 * @returns
                 */
                DgYjylineManagementFromTFrmControllerService.prototype.beforeSave = function () {
                    this['context'].frameContext.bindingData.setValue(['momBy1'], this['context'].frameContext.uiState.momBy1, true, true);
                    this['context'].frameContext.bindingData.setValue(['momBy2'], this['context'].frameContext.uiState.momBy1, true, true);
                    this['context'].frameContext.bindingData.setValue(['momBy5'], this['context'].frameContext.uiState.momBy1, true, true);
                    this.commandService.execute('rootviewmodelSaveAndClose1');
                };
                DgYjylineManagementFromTFrmControllerService = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [CommandService,
                        FrameContext])
                ], DgYjylineManagementFromTFrmControllerService);
                return DgYjylineManagementFromTFrmControllerService;
            }());

            var Modalcontainer7687dgyjylinemanagementfromtrootviewmodelbeforeSave1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtrootviewmodelbeforeSave1Handler, _super);
                function Modalcontainer7687dgyjylinemanagementfromtrootviewmodelbeforeSave1Handler(_DgYjylineManagementFromTFrmControllerService1) {
                    var _this = _super.call(this) || this;
                    _this._DgYjylineManagementFromTFrmControllerService1 = _DgYjylineManagementFromTFrmControllerService1;
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtrootviewmodelbeforeSave1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('beforeSave', function (context) {
                        var args = [];
                        return _this.invoke(_this._DgYjylineManagementFromTFrmControllerService1, 'beforeSave', args, context);
                    });
                };
                Modalcontainer7687dgyjylinemanagementfromtrootviewmodelbeforeSave1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelbeforeSave1'
                    }),
                    __metadata("design:paramtypes", [DgYjylineManagementFromTFrmControllerService])
                ], Modalcontainer7687dgyjylinemanagementfromtrootviewmodelbeforeSave1Handler);
                return Modalcontainer7687dgyjylinemanagementfromtrootviewmodelbeforeSave1Handler;
            }(CommandHandler));

            var Modalcontainer7687dgyjylinemanagementfromtRootComponent = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtRootComponent, _super);
                function Modalcontainer7687dgyjylinemanagementfromtRootComponent(wizardSer, keybindingService, langService, route, router, rootElement, localizationService, frmI18nSettingService, frameworkService, applicationParamsService, verifyService, stateMachine, sanitizer, injector) {
                    var _this = _super.call(this, injector) || this;
                    _this.wizardSer = wizardSer;
                    _this.keybindingService = keybindingService;
                    _this.langService = langService;
                    _this.route = route;
                    _this.router = router;
                    _this.rootElement = rootElement;
                    _this.localizationService = localizationService;
                    _this.frmI18nSettingService = frmI18nSettingService;
                    _this.frameworkService = frameworkService;
                    _this.applicationParamsService = applicationParamsService;
                    _this.verifyService = verifyService;
                    _this.stateMachine = stateMachine;
                    _this.sanitizer = sanitizer;
                    _this.injector = injector;
                    _this.cls = 'f-page-root  ';
                    _this.lang = "";
                    _this.size = {};
                    _this.enabledLanguageList = [];
                    _this.pageHeaderToolbarToolbarItems = [{
                            "id": "button-save",
                            "text": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_button-save", _this.lang, "保存"),
                            "resourceId": "modalcontainer_7687_dgyjylinemanagementfromt_button-save",
                            "isDP": false,
                            "class": "btn-primary",
                            "tipsEnable": false,
                            "icon": "",
                            "children": []
                        }, {
                            "id": "button-cancel",
                            "text": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_button-cancel", _this.lang, "取消"),
                            "resourceId": "modalcontainer_7687_dgyjylinemanagementfromt_button-cancel",
                            "isDP": false,
                            "tipsEnable": false,
                            "icon": "",
                            "children": []
                        }
                    ];
                    _this.pageHeaderToolbarToolbarItemsStates = new BehaviorSubject({});
                    _this.pageHeaderToolbarToolbarItemsVisibleStates = new BehaviorSubject({});
                    _this.tabsToolbarStates = new BehaviorSubject({});
                    _this.tabsToolbarVisibleStates = new BehaviorSubject({});
                    _this.lang = localStorage.getItem('languageCode') || "zh-CHS";
                    if (_this.frmI18nSettingService) {
                        var i18nSetting = _this.frmI18nSettingService.getSetting();
                        if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                            i18nSetting.languages.forEach(function (item) {
                                _this.enabledLanguageList.push({
                                    code: item.code,
                                    name: item.name
                                });
                            });
                        }
                        else {
                            console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                            _this.enabledLanguageList.push({ "code": "en", "name": "English" });
                            _this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
                        }
                    }
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtRootComponent.prototype.ngOnInit = function () {
                    var _this = this;
                    if (this.keybindingService) {
                        this.viewModel.keybindingMap.forEach(function (keyBinding, method) {
                            _this.keybindingService.register(keyBinding, function () {
                                return _this.viewModel[method]();
                            });
                        });
                    }
                    this.viewModel.verifycationChanged.subscribe(function (verifyInformations) {
                        if (verifyInformations.length) {
                            _this.verifyService.createVerify({
                                'parent': _this.rootElement,
                                'verifyList': verifyInformations,
                                'showType': 'all',
                                'showList': true
                            });
                        }
                        else {
                            _this.verifyService.clear();
                        }
                    });
                    this.stateMachine.stateChange.subscribe(function () {
                        var pageHeaderToolbarToolbarItemsstates = {
                            'button-save': !_this.viewModel.stateMachine['canSave'],
                            'button-cancel': !_this.viewModel.stateMachine['canCancel'],
                        };
                        _this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
                    });
                    this.stateMachine.stateChange.subscribe(function () {
                        var pageHeaderToolbarToolbarItemsvisibleStates = {
                            'button-save': true,
                            'button-cancel': true,
                        };
                        _this.pageHeaderToolbarToolbarItemsVisibleStates.next(pageHeaderToolbarToolbarItemsvisibleStates);
                    });
                    this.pageHeaderToolbarToolbarItems.forEach(function (toolbarItem) {
                        var transformText = _this.langService.transform(toolbarItem.resourceId, _this.lang, toolbarItem.text);
                        if (transformText) {
                            toolbarItem.text = transformText;
                        }
                    });
                    this.applicationParamsService.parseParams(this.route, this.frameworkService, this.viewModel, function () {
                        _this.onFormLoad();
                    });
                };
                Modalcontainer7687dgyjylinemanagementfromtRootComponent.prototype.ngAfterViewInit = function () {
                };
                Modalcontainer7687dgyjylinemanagementfromtRootComponent.prototype.ngOnDestroy = function () {
                    // 增加表单的自我销毁
                    this.context.dispose && this.context.dispose();
                    this.context = null;
                    this.subscription = null;
                    this.declaration = null;
                    this.wizardSer = null;
                    this.keybindingService = null;
                    this.langService = null;
                    this.route = null;
                    this.router = null;
                    this.rootElement = null;
                    this.localizationService = null;
                    this.frmI18nSettingService = null;
                    this.frameworkService = null;
                    this.applicationParamsService = null;
                    this.verifyService.clear();
                    this.verifyService = null;
                    this.stateMachine = null;
                    this.sanitizer = null;
                    this.injector = null;
                    this.enabledLanguageList = [];
                };
                Modalcontainer7687dgyjylinemanagementfromtRootComponent.prototype.handleSizeChange = function (size) {
                    this.size = size;
                };
                Modalcontainer7687dgyjylinemanagementfromtRootComponent.prototype.onFormLoad = function () {
                    this.viewModel.Load1();
                };
                Modalcontainer7687dgyjylinemanagementfromtRootComponent.prototype.pageHeaderToolbarClickHandler = function (args) {
                    switch (args.id) {
                        case 'button-save':
                            this.viewModel.rootviewmodelbeforeSave1(args);
                            this.trigger('Save');
                            break;
                        case 'button-cancel':
                            this.viewModel.rootviewmodelClose1(args);
                            break;
                    }
                };
                __decorate([
                    HostBinding('class'),
                    __metadata("design:type", Object)
                ], Modalcontainer7687dgyjylinemanagementfromtRootComponent.prototype, "cls", void 0);
                Modalcontainer7687dgyjylinemanagementfromtRootComponent = __decorate([
                    Component({
                        selector: 'app-dgyjylinemanagementfromths1lcomponentdgyjylinemanagementfromtrootcomponent',
                        templateUrl: './rootcomponent.html',
                        styleUrls: ['./rootcomponent.scss'],
                        providers: [
                            FARRIS_DEVKIT_FRAME_PROVIDERS,
                            FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
                            { provide: FRAME_ID, useValue: 'DgYjylineManagementFromT-hs1l-component_dgyjylinemanagementfromt_root-component' },
                            { provide: BindingData, useClass: BindingData },
                            { provide: Repository, useExisting: Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository },
                            Modalcontainer7687dgyjylinemanagementfromtLangService,
                            { provide: NAMESPACE, useValue: 'DgYjylineManagementFromT-hs1l-component_dgyjylinemanagementfromt' },
                            { provide: ServerSideToken, useClass: BefLookupRestService },
                            { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
                            { provide: Form, useClass: Modalcontainer7687dgyjylinemanagementfromtRootViewmodelForm },
                            { provide: StateMachine, useClass: Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine },
                            { provide: UIState, useClass: Modalcontainer7687dgyjylinemanagementfromtRootViewmodelUIState },
                            DgYjylineManagementFromTFrmControllerService,
                            FrameworkSessionService,
                            UriService,
                            Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementProxy,
                            Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository,
                            { provide: ViewModel, useClass: Modalcontainer7687dgyjylinemanagementfromtRootViewmodel },
                            { provide: Declaration, useClass: Modalcontainer7687dgyjylinemanagementfromtEventDeclaration },
                            { provide: TranslateToken, useExisting: Modalcontainer7687dgyjylinemanagementfromtLangService },
                            { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: false },
                            VerifyDetailService,
                            { provide: WFSubmiteService, useClass: WFSubmiteService },
                            { provide: CloudprintService, useClass: CloudprintService },
                            { provide: WFFlowchartService, useClass: WFFlowchartService },
                            FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS,
                            FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS,
                            FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS,
                            { provide: EXCEPTION_HANDLER, useValue: null },
                            { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
                            { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtLoad1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtLoadAndAdd1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtLoadAndView1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtLoadAndEdit1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtAdd1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtEdit1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtSave1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtCancel1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtChangeItem1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtChangeItem2Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtrootviewmodelClose1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtrootviewmodelSaveAndClose1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtmethod1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7687dgyjylinemanagementfromtrootviewmodelbeforeSave1Handler, multi: true },
                        ]
                    }),
                    __metadata("design:paramtypes", [WizardService,
                        KeybindingService,
                        Modalcontainer7687dgyjylinemanagementfromtLangService,
                        ActivatedRoute,
                        Router,
                        ElementRef,
                        LocalizationService,
                        FrmI18nSettingService,
                        FrameworkService,
                        ApplicationParamService,
                        VerifyDetailService,
                        StateMachine,
                        DomSanitizer,
                        Injector])
                ], Modalcontainer7687dgyjylinemanagementfromtRootComponent);
                return Modalcontainer7687dgyjylinemanagementfromtRootComponent;
            }(FrameComponent));

            var FORM_CONTROLS = {
                'modalcontainer_7687': Modalcontainer7687dgyjylinemanagementfromtRootComponent
            };
            var ɵ0$4 = FORM_CONTROLS;
            var RootComponent = /** @class */ (function (_super) {
                __extends(RootComponent, _super);
                function RootComponent(wizardSer, keybindingService, langService, route, router, rootElement, localizationService, frmI18nSettingService, frameworkService, applicationParamsService, verifyService, stateMachine, sanitizer, injector) {
                    var _this = _super.call(this, injector) || this;
                    _this.wizardSer = wizardSer;
                    _this.keybindingService = keybindingService;
                    _this.langService = langService;
                    _this.route = route;
                    _this.router = router;
                    _this.rootElement = rootElement;
                    _this.localizationService = localizationService;
                    _this.frmI18nSettingService = frmI18nSettingService;
                    _this.frameworkService = frameworkService;
                    _this.applicationParamsService = applicationParamsService;
                    _this.verifyService = verifyService;
                    _this.stateMachine = stateMachine;
                    _this.sanitizer = sanitizer;
                    _this.injector = injector;
                    _this.cls = 'f-page-root  ';
                    _this.lang = "";
                    _this.size = {};
                    _this.enabledLanguageList = [];
                    _this.pageHeaderToolbarToolbarItems = [{
                            "id": "button-add",
                            "text": _this.langService.transform("button-add", _this.lang, "新增"),
                            "resourceId": "button-add",
                            "isDP": false,
                            "class": "btn-primary",
                            "tipsEnable": false,
                            "icon": "",
                            "children": []
                        }, {
                            "id": "button-edit",
                            "text": _this.langService.transform("button-edit", _this.lang, "编辑"),
                            "resourceId": "button-edit",
                            "isDP": false,
                            "tipsEnable": false,
                            "icon": "",
                            "children": []
                        }, {
                            "id": "button-delete",
                            "text": _this.langService.transform("button-delete", _this.lang, "批量删除"),
                            "resourceId": "button-delete",
                            "isDP": false,
                            "tipsEnable": false,
                            "icon": "",
                            "children": []
                        }
                    ];
                    _this.pageHeaderToolbarToolbarItemsStates = new BehaviorSubject({});
                    _this.pageHeaderToolbarToolbarItemsVisibleStates = new BehaviorSubject({});
                    _this.tabsToolbarStates = new BehaviorSubject({});
                    _this.tabsToolbarVisibleStates = new BehaviorSubject({});
                    _this.sectionsToolbarStates = new BehaviorSubject({});
                    _this.sectionsToolbarVisibleStates = new BehaviorSubject({});
                    _this.querySchemeSection = {
                        position: 'inHead',
                        contents: []
                    };
                    _this.SectionqueryschemesectionMainTitle = _this.langService.transform("Section/query-scheme-section/mainTitle", _this.lang, "主标题");
                    _this.SectionqueryschemesectionSubTitle = _this.langService.transform("Section/query-scheme-section/subTitle", _this.lang, "");
                    _this.QuerySolutionqueryscheme1 = _this.langService.transform("query-scheme-1", _this.lang, "默认筛选方案");
                    _this.fieldConfigsqueryscheme1 = [
                        {
                            "id": "801efc5c-7cef-47ff-ac05-67dba79c6df4",
                            "labelCode": "ID",
                            "code": "ID",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/801efc5c-7cef-47ff-ac05-67dba79c6df4", _this.lang, "主键"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/801efc5c-7cef-47ff-ac05-67dba79c6df4/placeHolder", _this.lang, ""),
                            "control": { "id": "801efc5c-7cef-47ff-ac05-67dba79c6df4", "controltype": "text", "require": false, "className": "", "modalConfig": { "modalCmp": null, "mapFields": null, "showHeader": true, "title": "", "showCloseButton": true, "showMaxButton": true, "width": 800, "height": 600, "showFooterButtons": true, "footerButtons": [] } }
                        },
                        {
                            "id": "13658bcf-08cf-4deb-ad4a-f22813dc91e7",
                            "labelCode": "Version",
                            "code": "Version",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/13658bcf-08cf-4deb-ad4a-f22813dc91e7", _this.lang, "版本"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/13658bcf-08cf-4deb-ad4a-f22813dc91e7/placeHolder", _this.lang, ""),
                            "control": { "id": "13658bcf-08cf-4deb-ad4a-f22813dc91e7", "controltype": "date", "require": false, "format": "yyyy-MM-dd", "weekSelect": false, "className": "", "returnFormat": "yyyy-MM-dd", "startFieldCode": "Version", "endFieldCode": "Version" }
                        },
                        {
                            "id": "f29e48f8-95ee-4d68-baee-a7f99be22c35",
                            "labelCode": "MomLineCode",
                            "code": "MomLineCode",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/f29e48f8-95ee-4d68-baee-a7f99be22c35", _this.lang, "产线编码"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/f29e48f8-95ee-4d68-baee-a7f99be22c35/placeHolder", _this.lang, ""),
                            "control": { "id": "f29e48f8-95ee-4d68-baee-a7f99be22c35", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "9f47adb9-f54c-4236-9e58-074d04073e25",
                            "labelCode": "MomLineName",
                            "code": "MomLineName",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/9f47adb9-f54c-4236-9e58-074d04073e25", _this.lang, "产线名称"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/9f47adb9-f54c-4236-9e58-074d04073e25/placeHolder", _this.lang, ""),
                            "control": { "id": "9f47adb9-f54c-4236-9e58-074d04073e25", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "ef01a8c8-08a5-49a3-a4c6-1a210f0f0415",
                            "labelCode": "MomProductionType",
                            "code": "MomProductionType",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415", _this.lang, "生产类型"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/placeHolder", _this.lang, ""),
                            "control": {
                                "controltype": "dropdown",
                                "require": false,
                                "valueType": "1",
                                "multiSelect": false,
                                "enumValues": [
                                    {
                                        "value": "0",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/control/enumValues/0", _this.lang, "连续生产")
                                    },
                                    {
                                        "value": "1",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/control/enumValues/1", _this.lang, "不连续生产")
                                    }
                                ]
                            }
                        },
                        {
                            "id": "30b90229-55f0-4fd1-9658-e2011cdea52f",
                            "labelCode": "MomWorkCenterName.MomWorkCenterName",
                            "code": "MomWorkCenterName",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/30b90229-55f0-4fd1-9658-e2011cdea52f", _this.lang, "工作中心"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/30b90229-55f0-4fd1-9658-e2011cdea52f/placeHolder", _this.lang, ""),
                            "control": { "id": "30b90229-55f0-4fd1-9658-e2011cdea52f", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "c7d95c21-e38f-4b2c-ad43-ca08e837a12b",
                            "labelCode": "MomWorkCenterName.MomWorkCenterName_MomWorkCenterName",
                            "code": "MomWorkCenterName",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/c7d95c21-e38f-4b2c-ad43-ca08e837a12b", _this.lang, "工作中心名称"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/c7d95c21-e38f-4b2c-ad43-ca08e837a12b/placeHolder", _this.lang, ""),
                            "control": {
                                "controltype": "combolist-help",
                                "require": false,
                                "uri": "DgYjylineManagement.momWorkCenterName_MomWorkCenterName_MomWorkCenterName",
                                "textField": "momWorkCenterName",
                                "valueField": "momWorkCenterName",
                                "idField": "id",
                                "helpId": "838debb0-7e7a-46ee-95ce-17ec7bd19a99",
                                "displayType": "List",
                                "loadTreeDataType": 'default',
                                "enableFullTree": false,
                                "editable": false,
                                "mapFields": { 'momWorkCenterName': 'momWorkCenterName.momWorkCenterName_MomWorkCenterName', 'id': 'momWorkCenterName.momWorkCenterName' },
                                "singleSelect": false,
                                "pageSize": 20,
                                "pageList": "10,20,30,50",
                                "expandLevel": -1,
                                "context": {
                                    "enableExtendLoadMethod": true
                                }
                            }
                        },
                        {
                            "id": "2bb3ecb9-2859-4de2-9c8d-1f7775fa00ea",
                            "labelCode": "MomBy1",
                            "code": "MomBy1",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/2bb3ecb9-2859-4de2-9c8d-1f7775fa00ea", _this.lang, "备用字段1"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/2bb3ecb9-2859-4de2-9c8d-1f7775fa00ea/placeHolder", _this.lang, ""),
                            "control": { "id": "2bb3ecb9-2859-4de2-9c8d-1f7775fa00ea", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "bae0c9ca-4acf-4cde-83d5-f5f2f8240fe9",
                            "labelCode": "MomBy2",
                            "code": "MomBy2",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/bae0c9ca-4acf-4cde-83d5-f5f2f8240fe9", _this.lang, "备用字段2"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/bae0c9ca-4acf-4cde-83d5-f5f2f8240fe9/placeHolder", _this.lang, ""),
                            "control": { "id": "bae0c9ca-4acf-4cde-83d5-f5f2f8240fe9", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "77ada469-79ad-4275-9ecf-7c7a6d2cfbcc",
                            "labelCode": "MomBy3",
                            "code": "MomBy3",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/77ada469-79ad-4275-9ecf-7c7a6d2cfbcc", _this.lang, "备用字段3"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/77ada469-79ad-4275-9ecf-7c7a6d2cfbcc/placeHolder", _this.lang, ""),
                            "control": { "id": "77ada469-79ad-4275-9ecf-7c7a6d2cfbcc", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "a5462137-187a-4c7d-a1fd-699963e5bfbb",
                            "labelCode": "MomBy4",
                            "code": "MomBy4",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/a5462137-187a-4c7d-a1fd-699963e5bfbb", _this.lang, "备用字段4"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/a5462137-187a-4c7d-a1fd-699963e5bfbb/placeHolder", _this.lang, ""),
                            "control": { "id": "a5462137-187a-4c7d-a1fd-699963e5bfbb", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "771445d5-1cea-4d81-99a0-7fed554ff00a",
                            "labelCode": "MomBy5",
                            "code": "MomBy5",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/771445d5-1cea-4d81-99a0-7fed554ff00a", _this.lang, "备用字段5"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/771445d5-1cea-4d81-99a0-7fed554ff00a/placeHolder", _this.lang, ""),
                            "control": { "id": "771445d5-1cea-4d81-99a0-7fed554ff00a", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "4e16e41d-d302-4958-945d-6d8ab35293c3",
                            "labelCode": "MomBy6",
                            "code": "MomBy6",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/4e16e41d-d302-4958-945d-6d8ab35293c3", _this.lang, "备用字段6"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/4e16e41d-d302-4958-945d-6d8ab35293c3/placeHolder", _this.lang, ""),
                            "control": { "id": "4e16e41d-d302-4958-945d-6d8ab35293c3", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "06536e8d-5067-4fb5-b028-af58332a1dc6",
                            "labelCode": "MomBy7",
                            "code": "MomBy7",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/06536e8d-5067-4fb5-b028-af58332a1dc6", _this.lang, "备用字段7"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/06536e8d-5067-4fb5-b028-af58332a1dc6/placeHolder", _this.lang, ""),
                            "control": { "id": "06536e8d-5067-4fb5-b028-af58332a1dc6", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "1e7a2b14-593f-441e-9daa-11982081dbe6",
                            "labelCode": "MomBy8",
                            "code": "MomBy8",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/1e7a2b14-593f-441e-9daa-11982081dbe6", _this.lang, "备用字段8"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/1e7a2b14-593f-441e-9daa-11982081dbe6/placeHolder", _this.lang, ""),
                            "control": { "id": "1e7a2b14-593f-441e-9daa-11982081dbe6", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "7d0d4c9b-7469-44b4-89ad-34ac39187f03",
                            "labelCode": "MomBy9",
                            "code": "MomBy9",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/7d0d4c9b-7469-44b4-89ad-34ac39187f03", _this.lang, "备用字段9"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/7d0d4c9b-7469-44b4-89ad-34ac39187f03/placeHolder", _this.lang, ""),
                            "control": { "id": "7d0d4c9b-7469-44b4-89ad-34ac39187f03", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "617061d0-dbbb-4641-927f-177c0b3f1fea",
                            "labelCode": "MomBy10",
                            "code": "MomBy10",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/617061d0-dbbb-4641-927f-177c0b3f1fea", _this.lang, "备用字段10"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/617061d0-dbbb-4641-927f-177c0b3f1fea/placeHolder", _this.lang, ""),
                            "control": { "id": "617061d0-dbbb-4641-927f-177c0b3f1fea", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "0409b66a-cbd0-415b-b9b5-2dd85c02e3d8",
                            "labelCode": "MomCreateEdit.CreatedBy",
                            "code": "CreatedBy",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/0409b66a-cbd0-415b-b9b5-2dd85c02e3d8", _this.lang, "创建人"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/0409b66a-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", _this.lang, ""),
                            "control": { "id": "0409b66a-cbd0-415b-b9b5-2dd85c02e3d8", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "0409b66a-1961-459e-8e08-c613ea144d1c",
                            "labelCode": "MomCreateEdit.CreatedOn",
                            "code": "CreatedOn",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/0409b66a-1961-459e-8e08-c613ea144d1c", _this.lang, "创建时间"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/0409b66a-1961-459e-8e08-c613ea144d1c/placeHolder", _this.lang, ""),
                            "control": { "id": "0409b66a-1961-459e-8e08-c613ea144d1c", "controltype": "date", "require": false, "format": "yyyy-MM-dd", "weekSelect": false, "className": "", "returnFormat": "yyyy-MM-dd", "startFieldCode": "MomCreateEdit.CreatedOn", "endFieldCode": "MomCreateEdit.CreatedOn" }
                        },
                        {
                            "id": "0409b66a-db7d-4441-a911-2d11ca7e8a44",
                            "labelCode": "MomCreateEdit.LastChangedBy",
                            "code": "LastChangedBy",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/0409b66a-db7d-4441-a911-2d11ca7e8a44", _this.lang, "最后修改人"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/0409b66a-db7d-4441-a911-2d11ca7e8a44/placeHolder", _this.lang, ""),
                            "control": { "id": "0409b66a-db7d-4441-a911-2d11ca7e8a44", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "0409b66a-495b-4f29-a8fa-30644dd72fe6",
                            "labelCode": "MomCreateEdit.LastChangedOn",
                            "code": "LastChangedOn",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/0409b66a-495b-4f29-a8fa-30644dd72fe6", _this.lang, "最后修改时间"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/0409b66a-495b-4f29-a8fa-30644dd72fe6/placeHolder", _this.lang, ""),
                            "control": { "id": "0409b66a-495b-4f29-a8fa-30644dd72fe6", "controltype": "date", "require": false, "format": "yyyy-MM-dd", "weekSelect": false, "className": "", "returnFormat": "yyyy-MM-dd", "startFieldCode": "MomCreateEdit.LastChangedOn", "endFieldCode": "MomCreateEdit.LastChangedOn" }
                        },
                        {
                            "id": "c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1",
                            "labelCode": "MomDataState",
                            "code": "MomDataState",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1", _this.lang, "数据状态(0:有效，1:无效)"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1/placeHolder", _this.lang, ""),
                            "control": {
                                "controltype": "dropdown",
                                "require": false,
                                "valueType": "2",
                                "multiSelect": false,
                                "enumValues": [
                                    {
                                        "value": "true",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1/control/enumValues/true", _this.lang, "true")
                                    },
                                    {
                                        "value": "false",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1/control/enumValues/false", _this.lang, "false")
                                    }
                                ]
                            }
                        },
                        {
                            "id": "ddb0a2bf-6e10-40dd-8a08-019f6d691622",
                            "labelCode": "workshopCode",
                            "code": "workshopCode",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622", _this.lang, "车间编码"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/placeHolder", _this.lang, ""),
                            "control": {
                                "controltype": "dropdown",
                                "require": false,
                                "valueType": "1",
                                "multiSelect": false,
                                "enumValues": [
                                    {
                                        "value": "0",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/control/enumValues/0", _this.lang, "A102")
                                    },
                                    {
                                        "value": "1",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/control/enumValues/1", _this.lang, "A102_2")
                                    }
                                ]
                            }
                        }
                    ];
                    _this.presetFieldConfigsqueryscheme1 = [
                        {
                            "id": "9f47adb9-f54c-4236-9e58-074d04073e25",
                            "labelCode": "MomLineName",
                            "code": "MomLineName",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/9f47adb9-f54c-4236-9e58-074d04073e25", _this.lang, "产线名称"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/9f47adb9-f54c-4236-9e58-074d04073e25/placeHolder", _this.lang, ""),
                            "control": { "id": "9f47adb9-f54c-4236-9e58-074d04073e25", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "ef01a8c8-08a5-49a3-a4c6-1a210f0f0415",
                            "labelCode": "MomProductionType",
                            "code": "MomProductionType",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415", _this.lang, "生产类型"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/placeHolder", _this.lang, ""),
                            "control": {
                                "controltype": "dropdown",
                                "require": false,
                                "valueType": "1",
                                "multiSelect": false,
                                "enumValues": [
                                    {
                                        "value": "0",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/control/enumValues/0", _this.lang, "连续生产")
                                    },
                                    {
                                        "value": "1",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/control/enumValues/1", _this.lang, "不连续生产")
                                    }
                                ]
                            }
                        },
                        {
                            "id": "c7d95c21-e38f-4b2c-ad43-ca08e837a12b",
                            "labelCode": "MomWorkCenterName.MomWorkCenterName_MomWorkCenterName",
                            "code": "MomWorkCenterName",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/c7d95c21-e38f-4b2c-ad43-ca08e837a12b", _this.lang, "工作中心名称"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/c7d95c21-e38f-4b2c-ad43-ca08e837a12b/placeHolder", _this.lang, ""),
                            "control": {
                                "controltype": "combolist-help",
                                "require": false,
                                "uri": "DgYjylineManagement.momWorkCenterName_MomWorkCenterName_MomWorkCenterName",
                                "textField": "momWorkCenterName",
                                "valueField": "momWorkCenterName",
                                "idField": "id",
                                "helpId": "838debb0-7e7a-46ee-95ce-17ec7bd19a99",
                                "displayType": "List",
                                "loadTreeDataType": 'default',
                                "enableFullTree": false,
                                "editable": false,
                                "mapFields": { 'momWorkCenterName': 'momWorkCenterName.momWorkCenterName_MomWorkCenterName', 'id': 'momWorkCenterName.momWorkCenterName' },
                                "singleSelect": false,
                                "pageSize": 20,
                                "pageList": "10,20,30,50",
                                "expandLevel": -1,
                                "context": {
                                    "enableExtendLoadMethod": true
                                }
                            }
                        },
                        {
                            "id": "f29e48f8-95ee-4d68-baee-a7f99be22c35",
                            "labelCode": "MomLineCode",
                            "code": "MomLineCode",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/f29e48f8-95ee-4d68-baee-a7f99be22c35", _this.lang, "产线编码"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/f29e48f8-95ee-4d68-baee-a7f99be22c35/placeHolder", _this.lang, ""),
                            "control": { "id": "f29e48f8-95ee-4d68-baee-a7f99be22c35", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "ddb0a2bf-6e10-40dd-8a08-019f6d691622",
                            "labelCode": "workshopCode",
                            "code": "workshopCode",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622", _this.lang, "车间编码"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/placeHolder", _this.lang, ""),
                            "control": {
                                "controltype": "dropdown",
                                "require": false,
                                "valueType": "1",
                                "multiSelect": false,
                                "enumValues": [
                                    {
                                        "value": "0",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/control/enumValues/0", _this.lang, "A102")
                                    },
                                    {
                                        "value": "1",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/control/enumValues/1", _this.lang, "A102_2")
                                    }
                                ]
                            }
                        }
                    ];
                    _this.lang = localStorage.getItem('languageCode') || "zh-CHS";
                    if (_this.frmI18nSettingService) {
                        var i18nSetting = _this.frmI18nSettingService.getSetting();
                        if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                            i18nSetting.languages.forEach(function (item) {
                                _this.enabledLanguageList.push({
                                    code: item.code,
                                    name: item.name
                                });
                            });
                        }
                        else {
                            console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                            _this.enabledLanguageList.push({ "code": "en", "name": "English" });
                            _this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
                        }
                    }
                    return _this;
                }
                RootComponent.prototype.ngOnInit = function () {
                    var _this = this;
                    if (this.keybindingService) {
                        this.viewModel.keybindingMap.forEach(function (keyBinding, method) {
                            _this.keybindingService.register(keyBinding, function () {
                                return _this.viewModel[method]();
                            });
                        });
                    }
                    this.viewModel.verifycationChanged.subscribe(function (verifyInformations) {
                        if (verifyInformations.length) {
                            _this.verifyService.createVerify({
                                'parent': _this.rootElement,
                                'verifyList': verifyInformations,
                                'showType': 'all',
                                'showList': true
                            });
                        }
                        else {
                            _this.verifyService.clear();
                        }
                    });
                    this.stateMachine.stateChange.subscribe(function () {
                        var pageHeaderToolbarToolbarItemsstates = {
                            'button-add': !_this.viewModel.stateMachine['canAdd'],
                            'button-edit': !_this.viewModel.stateMachine['canEdit'],
                            'button-delete': !_this.viewModel.stateMachine['canRemove'],
                        };
                        _this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
                    });
                    this.stateMachine.stateChange.subscribe(function () {
                        var pageHeaderToolbarToolbarItemsvisibleStates = {
                            'button-add': true,
                            'button-edit': true,
                            'button-delete': true,
                        };
                        _this.pageHeaderToolbarToolbarItemsVisibleStates.next(pageHeaderToolbarToolbarItemsvisibleStates);
                    });
                    this.pageHeaderToolbarToolbarItems.forEach(function (toolbarItem) {
                        var transformText = _this.langService.transform(toolbarItem.resourceId, _this.lang, toolbarItem.text);
                        if (transformText) {
                            toolbarItem.text = transformText;
                        }
                    });
                    this.applicationParamsService.parseParams(this.route, this.frameworkService, this.viewModel, function () {
                        _this.onFormLoad();
                    });
                };
                RootComponent.prototype.ngAfterViewInit = function () {
                };
                RootComponent.prototype.ngOnDestroy = function () {
                    // 增加表单的自我销毁
                    this.context.dispose && this.context.dispose();
                    this.context = null;
                    this.subscription = null;
                    this.declaration = null;
                    this.wizardSer = null;
                    this.keybindingService = null;
                    this.langService = null;
                    this.route = null;
                    this.router = null;
                    this.rootElement = null;
                    this.localizationService = null;
                    this.frmI18nSettingService = null;
                    this.frameworkService = null;
                    this.applicationParamsService = null;
                    this.verifyService.clear();
                    this.verifyService = null;
                    this.stateMachine = null;
                    this.sanitizer = null;
                    this.injector = null;
                    this.enabledLanguageList = [];
                };
                RootComponent.prototype.handleSizeChange = function (size) {
                    this.size = size;
                };
                RootComponent.prototype.onFormLoad = function () {
                    this.viewModel.Filter1();
                };
                RootComponent.prototype.pageHeaderToolbarClickHandler = function (args) {
                    switch (args.id) {
                        case 'button-add':
                            this.viewModel.rootviewmodelopenDialog1(args);
                            break;
                        case 'button-edit':
                            this.viewModel.rootviewmodelselectOpenTk1(args);
                            break;
                        case 'button-delete':
                            this.viewModel.rootviewmodelRemoveRows1(args);
                            break;
                    }
                };
                RootComponent.prototype.Save = function (currentComponent, eventArgs) {
                    currentComponent.viewModel.Load1.call(this, eventArgs);
                };
                __decorate([
                    HostBinding('class'),
                    __metadata("design:type", Object)
                ], RootComponent.prototype, "cls", void 0);
                __decorate([
                    NgSubscription({
                        name: 'Save',
                        token: 'DgYjylineManagementFromZ-DgYjylineManagementFromT-2300744037',
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [RootComponent, Object]),
                    __metadata("design:returntype", void 0)
                ], RootComponent.prototype, "Save", null);
                RootComponent = __decorate([
                    Component({
                        selector: 'app-rootcomponent',
                        templateUrl: './rootcomponent.html',
                        styleUrls: ['./rootcomponent.scss'],
                        providers: [
                            FARRIS_DEVKIT_FRAME_PROVIDERS,
                            FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
                            { provide: FRAME_ID, useValue: 'root-component' },
                            { provide: BindingData, useClass: BindingData },
                            { provide: Repository, useExisting: DgYjylineManagementRepository },
                            LangService,
                            { provide: NAMESPACE, useValue: '' },
                            { provide: ServerSideToken, useClass: BefLookupRestService },
                            { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
                            { provide: Form, useClass: RootViewmodelForm },
                            { provide: StateMachine, useClass: RootViewmodelStateMachine },
                            { provide: UIState, useClass: RootViewmodelUIState },
                            DgYjylineManagementFromZFrmControllerService,
                            FrameworkSessionService,
                            UriService,
                            DgYjylineManagementProxy,
                            DgYjylineManagementRepository,
                            { provide: ViewModel, useClass: RootViewmodel },
                            { provide: Declaration, useClass: EventDeclaration },
                            { provide: TranslateToken, useExisting: LangService },
                            { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: false },
                            VerifyDetailService,
                            { provide: WFSubmiteService, useClass: WFSubmiteService },
                            { provide: CloudprintService, useClass: CloudprintService },
                            { provide: WFFlowchartService, useClass: WFFlowchartService },
                            FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS,
                            FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS,
                            FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS,
                            AppContext,
                            ComponentManagerService,
                            { provide: PARAM_TYPE_TRANSFORM_TOKEN, useValue: false },
                            { provide: FORM_ID, useValue: "a3d99d4c-5b16-4368-98a6-801fd0379a6c" },
                            { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
                            { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
                            { provide: FARRIS_FORM_COMPONENTS, useValue: ɵ0$4 },
                            { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
                            { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Load1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Search1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: RemoveRows1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Add1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: View1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Edit1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Remove1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Filter1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelselectOpenTk1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelbeforeDelete1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: method1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelzdyDeletDate1Handler, multi: true },
                        ]
                    }),
                    __metadata("design:paramtypes", [WizardService,
                        KeybindingService,
                        LangService,
                        ActivatedRoute,
                        Router,
                        ElementRef,
                        LocalizationService,
                        FrmI18nSettingService,
                        FrameworkService,
                        ApplicationParamService,
                        VerifyDetailService,
                        StateMachine,
                        DomSanitizer,
                        Injector])
                ], RootComponent);
                return RootComponent;
            }(FrameComponent));

            var routes = [
                {
                    path: '',
                    component: RootComponent,
                    children: [],
                    resolve: {
                        'translate': TranslateResolveService
                    }
                }
            ];
            var DgYjylineManagementFromZRoutingModule = /** @class */ (function () {
                function DgYjylineManagementFromZRoutingModule() {
                }
                DgYjylineManagementFromZRoutingModule = __decorate([
                    NgModule({
                        imports: [
                            RouterModule.forChild(routes)
                        ],
                        exports: [
                            RouterModule
                        ]
                    })
                ], DgYjylineManagementFromZRoutingModule);
                return DgYjylineManagementFromZRoutingModule;
            }());

            var DataGridComponentViewmodel = /** @class */ (function (_super) {
                __extends(DataGridComponentViewmodel, _super);
                function DataGridComponentViewmodel() {
                    var _this = _super !== null && _super.apply(this, arguments) || this;
                    _this.bindingPath = '/';
                    _this.dom = {
                        "dataGrid": {
                            "type": "DataGrid",
                            "resourceId": "dataGrid",
                            "visible": {
                                "useQuote": false,
                                "isExpression": false,
                                "value": true
                            },
                            "id": "dataGrid",
                            "size": {},
                            "readonly": {
                                "useQuote": false,
                                "isExpression": false,
                                "value": false
                            },
                            "fields": [
                                {
                                    "type": "GridField",
                                    "resourceId": "momLineCode_f29e48f8_ekcs",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momLineCode_f29e48f8_ekcs",
                                    "size": {
                                        "width": 120
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momLineCode",
                                        "fullPath": "MomLineCode",
                                        "isExpression": false,
                                        "value": "momLineCode"
                                    },
                                    "dataField": "momLineCode",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "产线编码",
                                    "draggable": false,
                                    "frozen": "none",
                                    "sortable": true,
                                    "resizeable": true,
                                    "aggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "groupAggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "linkedLabelEnabled": false,
                                    "updateOn": "blur",
                                    "formatter": {
                                        "type": "none"
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momLineName_9f47adb9_97jc",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momLineName_9f47adb9_97jc",
                                    "size": {
                                        "width": 120
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momLineName",
                                        "fullPath": "MomLineName",
                                        "isExpression": false,
                                        "value": "momLineName"
                                    },
                                    "dataField": "momLineName",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "产线名称",
                                    "draggable": false,
                                    "frozen": "none",
                                    "sortable": true,
                                    "resizeable": true,
                                    "aggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "groupAggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "linkedLabelEnabled": false,
                                    "updateOn": "blur",
                                    "formatter": {
                                        "type": "none"
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momStore_MomStore_MomReservoirAreaName_23668c84_1630",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momStore_MomStore_MomReservoirAreaName_23668c84_1630",
                                    "size": {
                                        "width": 120
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momStore_MomStore_MomReservoirAreaName",
                                        "fullPath": "MomStore.MomStore_MomReservoirAreaName",
                                        "isExpression": false,
                                        "value": "momStore_MomStore_MomReservoirAreaName"
                                    },
                                    "dataField": "momStore.momStore_MomReservoirAreaName",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "库区名称",
                                    "draggable": false,
                                    "frozen": "none",
                                    "sortable": true,
                                    "aggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "groupAggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "linkedLabelEnabled": false,
                                    "formatter": {
                                        "type": "none"
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momWorkCenterName_MomWorkCenterName_MomWorkCenterName_c7d95c21_031m",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momWorkCenterName_MomWorkCenterName_MomWorkCenterName_c7d95c21_031m",
                                    "size": {
                                        "width": 120
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momWorkCenterName_MomWorkCenterName_MomWorkCenterName",
                                        "fullPath": "MomWorkCenterName.MomWorkCenterName_MomWorkCenterName",
                                        "isExpression": false,
                                        "value": "momWorkCenterName_MomWorkCenterName_MomWorkCenterName"
                                    },
                                    "dataField": "momWorkCenterName.momWorkCenterName_MomWorkCenterName",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "工作中心名称",
                                    "draggable": false,
                                    "frozen": "none",
                                    "sortable": true,
                                    "resizeable": true,
                                    "aggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "groupAggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "linkedLabelEnabled": false,
                                    "formatter": {
                                        "type": "none"
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momProductionType_ef01a8c8_rjlm",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momProductionType_ef01a8c8_rjlm",
                                    "size": {
                                        "width": 120
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momProductionType",
                                        "fullPath": "MomProductionType",
                                        "isExpression": false,
                                        "value": "momProductionType"
                                    },
                                    "dataField": "momProductionType",
                                    "dataType": "enum",
                                    "multiLanguage": false,
                                    "caption": "生产类型",
                                    "draggable": false,
                                    "frozen": "none",
                                    "sortable": true,
                                    "enumData": [
                                        {
                                            "name": "连续生产",
                                            "value": "0"
                                        },
                                        {
                                            "name": "不连续生产",
                                            "value": "1"
                                        }
                                    ],
                                    "aggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "groupAggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "linkedLabelEnabled": false,
                                    "updateOn": "change",
                                    "formatter": {
                                        "type": "enum"
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momLineMethod_59b60582_svhg",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momLineMethod_59b60582_svhg",
                                    "size": {
                                        "width": 120
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momLineMethod",
                                        "fullPath": "MomLineMethod",
                                        "isExpression": false,
                                        "value": "momLineMethod"
                                    },
                                    "dataField": "momLineMethod",
                                    "dataType": "enum",
                                    "multiLanguage": false,
                                    "caption": "产线方式",
                                    "draggable": false,
                                    "frozen": "none",
                                    "sortable": true,
                                    "enumData": [
                                        {
                                            "name": "手动",
                                            "value": "0"
                                        },
                                        {
                                            "name": "自动",
                                            "value": "1"
                                        }
                                    ],
                                    "aggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "groupAggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "linkedLabelEnabled": false,
                                    "updateOn": "change",
                                    "formatter": {
                                        "type": "enum"
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momLineState_ff0258a7_8hy0",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momLineState_ff0258a7_8hy0",
                                    "size": {
                                        "width": 120
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momLineState",
                                        "fullPath": "MomLineState",
                                        "isExpression": false,
                                        "value": "momLineState"
                                    },
                                    "dataField": "momLineState",
                                    "dataType": "enum",
                                    "multiLanguage": false,
                                    "caption": "产线状态",
                                    "draggable": false,
                                    "frozen": "none",
                                    "sortable": true,
                                    "enumData": [
                                        {
                                            "name": "运行中",
                                            "value": "1"
                                        },
                                        {
                                            "name": "已暂停",
                                            "value": "2"
                                        }
                                    ],
                                    "aggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "groupAggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "linkedLabelEnabled": false,
                                    "updateOn": "change",
                                    "formatter": {
                                        "type": "enum"
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momLineType_17ba2809_7puc",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momLineType_17ba2809_7puc",
                                    "size": {
                                        "width": 120
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momLineType",
                                        "fullPath": "MomLineType",
                                        "isExpression": false,
                                        "value": "momLineType"
                                    },
                                    "dataField": "momLineType",
                                    "dataType": "enum",
                                    "multiLanguage": false,
                                    "caption": "产线类型",
                                    "draggable": false,
                                    "frozen": "none",
                                    "sortable": true,
                                    "enumData": [
                                        {
                                            "name": "备料设备",
                                            "value": "1"
                                        },
                                        {
                                            "name": "对接焊设备",
                                            "value": "2"
                                        },
                                        {
                                            "name": "弯管设备",
                                            "value": "3"
                                        },
                                        {
                                            "name": "装配设备",
                                            "value": "4"
                                        }
                                    ],
                                    "aggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "groupAggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "linkedLabelEnabled": false,
                                    "updateOn": "change",
                                    "formatter": {
                                        "type": "enum"
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "workshopCode_ddb0a2bf_ovnj",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "workshopCode_ddb0a2bf_ovnj",
                                    "size": {
                                        "width": 120
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "workshopCode",
                                        "fullPath": "workshopCode",
                                        "isExpression": false,
                                        "value": "workshopCode"
                                    },
                                    "dataField": "workshopCode",
                                    "dataType": "enum",
                                    "multiLanguage": false,
                                    "caption": "车间编码",
                                    "draggable": false,
                                    "frozen": "none",
                                    "sortable": true,
                                    "enumData": [
                                        {
                                            "disabled": false,
                                            "name": "A102",
                                            "value": "0"
                                        },
                                        {
                                            "disabled": false,
                                            "name": "A102_2",
                                            "value": "1"
                                        }
                                    ],
                                    "aggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "groupAggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "linkedLabelEnabled": false,
                                    "updateOn": "change",
                                    "formatter": {
                                        "type": "enum"
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momCreateEdit_CreatedBy_0409b66a_2fb7",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momCreateEdit_CreatedBy_0409b66a_2fb7",
                                    "size": {
                                        "width": 120
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momCreateEdit_CreatedBy",
                                        "fullPath": "MomCreateEdit.CreatedBy",
                                        "isExpression": false,
                                        "value": "momCreateEdit_CreatedBy"
                                    },
                                    "dataField": "momCreateEdit.createdBy",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "创建人",
                                    "draggable": false,
                                    "frozen": "none",
                                    "sortable": true,
                                    "resizeable": true,
                                    "aggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "groupAggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "linkedLabelEnabled": false,
                                    "formatter": {
                                        "type": "none"
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momCreateEdit_CreatedOn_0409b66a_tx89",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momCreateEdit_CreatedOn_0409b66a_tx89",
                                    "size": {
                                        "width": 120
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momCreateEdit_CreatedOn",
                                        "fullPath": "MomCreateEdit.CreatedOn",
                                        "isExpression": false,
                                        "value": "momCreateEdit_CreatedOn"
                                    },
                                    "dataField": "momCreateEdit.createdOn",
                                    "dataType": "datetime",
                                    "multiLanguage": false,
                                    "caption": "创建时间",
                                    "draggable": false,
                                    "frozen": "none",
                                    "sortable": true,
                                    "resizeable": true,
                                    "aggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "groupAggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "linkedLabelEnabled": false,
                                    "formatter": {
                                        "type": "date",
                                        "dateFormat": "yyyy-MM-dd HH:mm:ss"
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momCreateEdit_LastChangedBy_0409b66a_5uen",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momCreateEdit_LastChangedBy_0409b66a_5uen",
                                    "size": {
                                        "width": 120
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momCreateEdit_LastChangedBy",
                                        "fullPath": "MomCreateEdit.LastChangedBy",
                                        "isExpression": false,
                                        "value": "momCreateEdit_LastChangedBy"
                                    },
                                    "dataField": "momCreateEdit.lastChangedBy",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "最后修改人",
                                    "draggable": false,
                                    "frozen": "none",
                                    "sortable": true,
                                    "resizeable": true,
                                    "aggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "groupAggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "linkedLabelEnabled": false,
                                    "formatter": {
                                        "type": "none"
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momCreateEdit_LastChangedOn_0409b66a_ct0j",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momCreateEdit_LastChangedOn_0409b66a_ct0j",
                                    "size": {
                                        "width": 120
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momCreateEdit_LastChangedOn",
                                        "fullPath": "MomCreateEdit.LastChangedOn",
                                        "isExpression": false,
                                        "value": "momCreateEdit_LastChangedOn"
                                    },
                                    "dataField": "momCreateEdit.lastChangedOn",
                                    "dataType": "datetime",
                                    "multiLanguage": false,
                                    "caption": "最后修改时间",
                                    "draggable": false,
                                    "frozen": "none",
                                    "sortable": true,
                                    "resizeable": true,
                                    "aggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "groupAggregate": {
                                        "type": "none",
                                        "formatter": {
                                            "type": "none"
                                        }
                                    },
                                    "linkedLabelEnabled": false,
                                    "formatter": {
                                        "type": "date",
                                        "dateFormat": "yyyy-MM-dd HH:mm:ss"
                                    }
                                }
                            ],
                            "multiSelect": true,
                            "showLineNumber": false,
                            "lineNumberTitle": "#",
                            "groupTotalText": "Total",
                            "filterable": false,
                            "groupable": false,
                            "rowClass": ""
                        }
                    };
                    return _this;
                }
                DataGridComponentViewmodel.prototype.ChangePage1 = function (commandParam) { return; };
                __decorate([
                    NgCommand({
                        name: 'ChangePage1',
                        params: {
                            loadCommandName: 'Filter1',
                            loadCommandFrameId: 'root-component'
                        },
                        paramDescriptions: {
                            loadCommandName: { type: 'string' },
                            loadCommandFrameId: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], DataGridComponentViewmodel.prototype, "ChangePage1", null);
                DataGridComponentViewmodel = __decorate([
                    Injectable()
                ], DataGridComponentViewmodel);
                return DataGridComponentViewmodel;
            }(ViewModel));

            var DataGridComponentViewmodelForm = /** @class */ (function (_super) {
                __extends(DataGridComponentViewmodelForm, _super);
                function DataGridComponentViewmodelForm() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgFormControl({
                        id: 'momLineCode',
                        name: "{{momLineCode_f29e48f8_ekcs}}",
                        binding: 'momLineCode',
                        updateOn: 'blur',
                        defaultI18nValue: '产线编码',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momLineCode", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momLineName',
                        name: "{{momLineName_9f47adb9_97jc}}",
                        binding: 'momLineName',
                        updateOn: 'blur',
                        defaultI18nValue: '产线名称',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momLineName", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momWorkCenterName.momWorkCenterName_MomWorkCenterName',
                        name: "{{momWorkCenterName_MomWorkCenterName_MomWorkCenterName_c7d95c21_031m}}",
                        binding: 'momWorkCenterName.momWorkCenterName_MomWorkCenterName',
                        updateOn: 'blur',
                        defaultI18nValue: '工作中心名称',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momWorkCenterName_MomWorkCenterName_MomWorkCenterName", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momCreateEdit.createdBy',
                        name: "{{momCreateEdit_CreatedBy_0409b66a_2fb7}}",
                        binding: 'momCreateEdit.createdBy',
                        updateOn: 'blur',
                        defaultI18nValue: '创建人',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momCreateEdit_CreatedBy", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momCreateEdit.createdOn',
                        name: "{{momCreateEdit_CreatedOn_0409b66a_tx89}}",
                        binding: 'momCreateEdit.createdOn',
                        updateOn: 'blur',
                        valueConverter: new DateConverter('yyyy-MM-dd'),
                        defaultI18nValue: '创建时间',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momCreateEdit_CreatedOn", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momCreateEdit.lastChangedBy',
                        name: "{{momCreateEdit_LastChangedBy_0409b66a_5uen}}",
                        binding: 'momCreateEdit.lastChangedBy',
                        updateOn: 'blur',
                        defaultI18nValue: '最后修改人',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momCreateEdit_LastChangedBy", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momCreateEdit.lastChangedOn',
                        name: "{{momCreateEdit_LastChangedOn_0409b66a_ct0j}}",
                        binding: 'momCreateEdit.lastChangedOn',
                        updateOn: 'blur',
                        valueConverter: new DateConverter('yyyy-MM-dd'),
                        defaultI18nValue: '最后修改时间',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momCreateEdit_LastChangedOn", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momProductionType',
                        name: "{{momProductionType_ef01a8c8_rjlm}}",
                        binding: 'momProductionType',
                        updateOn: 'change',
                        defaultI18nValue: '生产类型',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momProductionType", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momLineMethod',
                        name: "{{momLineMethod_59b60582_svhg}}",
                        binding: 'momLineMethod',
                        updateOn: 'change',
                        defaultI18nValue: '产线方式',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momLineMethod", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momLineState',
                        name: "{{momLineState_ff0258a7_8hy0}}",
                        binding: 'momLineState',
                        updateOn: 'change',
                        defaultI18nValue: '产线状态',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momLineState", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momLineType',
                        name: "{{momLineType_17ba2809_7puc}}",
                        binding: 'momLineType',
                        updateOn: 'change',
                        defaultI18nValue: '产线类型',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momLineType", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momStore.momStore_MomReservoirAreaName',
                        name: "{{momStore_MomStore_MomReservoirAreaName_23668c84_1630}}",
                        binding: 'momStore.momStore_MomReservoirAreaName',
                        updateOn: 'blur',
                        defaultI18nValue: '库区名称',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momStore_MomStore_MomReservoirAreaName", void 0);
                __decorate([
                    NgFormControl({
                        id: 'workshopCode',
                        name: "{{workshopCode_ddb0a2bf_ovnj}}",
                        binding: 'workshopCode',
                        updateOn: 'change',
                        defaultI18nValue: '车间编码',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "workshopCode", void 0);
                DataGridComponentViewmodelForm = __decorate([
                    Injectable(),
                    NgValidateForm({
                        formGroupName: '产线管理',
                        enableValidate: false
                    }),
                    Injectable()
                ], DataGridComponentViewmodelForm);
                return DataGridComponentViewmodelForm;
            }(Form));

            var DataGridComponentViewmodelUIState = /** @class */ (function (_super) {
                __extends(DataGridComponentViewmodelUIState, _super);
                function DataGridComponentViewmodelUIState() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                DataGridComponentViewmodelUIState = __decorate([
                    Injectable()
                ], DataGridComponentViewmodelUIState);
                return DataGridComponentViewmodelUIState;
            }(UIState));

            var ChangePage1Handler = /** @class */ (function (_super) {
                __extends(ChangePage1Handler, _super);
                function ChangePage1Handler(_CommandService1) {
                    var _this = _super.call(this) || this;
                    _this._CommandService1 = _CommandService1;
                    return _this;
                }
                ChangePage1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('execute', function (context) {
                        var args = [
                            '{COMMAND~/params/loadCommandName}',
                            '{COMMAND~/params/loadCommandFrameId}'
                        ];
                        return _this.invoke(_this._CommandService1, 'execute', args, context);
                    });
                };
                ChangePage1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'ChangePage1'
                    }),
                    __metadata("design:paramtypes", [CommandService])
                ], ChangePage1Handler);
                return ChangePage1Handler;
            }(CommandHandler));

            var DataGridComponent = /** @class */ (function (_super) {
                __extends(DataGridComponent, _super);
                function DataGridComponent(wizardSer, keybindingService, langService, route, router, rootElement, localizationService, frmI18nSettingService, focusInvalidService, farrisGridUtils, sanitizer, injector) {
                    var _this = _super.call(this, injector) || this;
                    _this.wizardSer = wizardSer;
                    _this.keybindingService = keybindingService;
                    _this.langService = langService;
                    _this.route = route;
                    _this.router = router;
                    _this.rootElement = rootElement;
                    _this.localizationService = localizationService;
                    _this.frmI18nSettingService = frmI18nSettingService;
                    _this.focusInvalidService = focusInvalidService;
                    _this.farrisGridUtils = farrisGridUtils;
                    _this.sanitizer = sanitizer;
                    _this.injector = injector;
                    _this.dataGridColumns = [];
                    _this.cls = 'f-struct-wrapper f-utils-fill-flex-column ';
                    _this.lang = "";
                    _this.size = {};
                    _this.enabledLanguageList = [];
                    _this.tabsToolbarStates = new BehaviorSubject({});
                    _this.tabsToolbarVisibleStates = new BehaviorSubject({});
                    _this.SectiondatagridsectionMainTitle = _this.langService.transform("Section/data-grid-section/mainTitle", _this.lang, "");
                    _this.SectiondatagridsectionSubTitle = _this.langService.transform("Section/data-grid-section/subTitle", _this.lang, "");
                    _this.dataGridlineNumberTitle = _this.langService.transform("DataGrid/dataGrid/lineNumberTitle", _this.lang, "");
                    _this.lang = localStorage.getItem('languageCode') || "zh-CHS";
                    _this.viewModel.verifycationChanged.subscribe(function (verifyInformations) {
                        _this.focusInvalidService.focusGridCell(verifyInformations, _this.dataGridDataGrid);
                    });
                    if (_this.frmI18nSettingService) {
                        var i18nSetting = _this.frmI18nSettingService.getSetting();
                        if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                            i18nSetting.languages.forEach(function (item) {
                                _this.enabledLanguageList.push({
                                    code: item.code,
                                    name: item.name
                                });
                            });
                        }
                        else {
                            console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                            _this.enabledLanguageList.push({ "code": "en", "name": "English" });
                            _this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
                        }
                    }
                    return _this;
                }
                DataGridComponent.prototype.ngOnInit = function () {
                    var _this = this;
                    if (this.keybindingService) {
                        this.viewModel.keybindingMap.forEach(function (keyBinding, method) {
                            _this.keybindingService.register(keyBinding, function () {
                                return _this.viewModel[method]();
                            });
                        });
                    }
                    this.dataGridColumns = [
                        [
                            {
                                id: 'momLineCode_f29e48f8_ekcs',
                                field: 'momLineCode',
                                width: 120,
                                title: this.langService.transform("momLineCode_f29e48f8_ekcs", this.lang, "产线编码"),
                                dataType: 'string',
                                align: 'left',
                                halign: 'left',
                                valign: 'middle',
                                isMultilingualField: false,
                                sortable: true,
                                footer: {
                                    options: {},
                                },
                                groupFooter: {
                                    options: {},
                                    formatter: { "type": "none" },
                                },
                                readonly: false,
                                visible: true,
                                allowGrouping: true,
                                filter: false,
                                formatter: {}
                            },
                            {
                                id: 'momLineName_9f47adb9_97jc',
                                field: 'momLineName',
                                width: 120,
                                title: this.langService.transform("momLineName_9f47adb9_97jc", this.lang, "产线名称"),
                                dataType: 'string',
                                align: 'left',
                                halign: 'left',
                                valign: 'middle',
                                isMultilingualField: false,
                                sortable: true,
                                footer: {
                                    options: {},
                                },
                                groupFooter: {
                                    options: {},
                                    formatter: { "type": "none" },
                                },
                                readonly: false,
                                visible: true,
                                allowGrouping: true,
                                filter: false,
                                formatter: {}
                            },
                            {
                                id: 'momStore_MomStore_MomReservoirAreaName_23668c84_1630',
                                field: 'momStore.momStore_MomReservoirAreaName',
                                width: 120,
                                title: this.langService.transform("momStore_MomStore_MomReservoirAreaName_23668c84_1630", this.lang, "库区名称"),
                                dataType: 'string',
                                align: 'left',
                                halign: 'left',
                                valign: 'middle',
                                isMultilingualField: false,
                                sortable: true,
                                footer: {
                                    options: {},
                                },
                                groupFooter: {
                                    options: {},
                                    formatter: { "type": "none" },
                                },
                                readonly: false,
                                visible: true,
                                allowGrouping: true,
                                filter: false,
                                formatter: {}
                            },
                            {
                                id: 'momWorkCenterName_MomWorkCenterName_MomWorkCenterName_c7d95c21_031m',
                                field: 'momWorkCenterName.momWorkCenterName_MomWorkCenterName',
                                width: 120,
                                title: this.langService.transform("momWorkCenterName_MomWorkCenterName_MomWorkCenterName_c7d95c21_031m", this.lang, "工作中心名称"),
                                dataType: 'string',
                                align: 'left',
                                halign: 'left',
                                valign: 'middle',
                                isMultilingualField: false,
                                sortable: true,
                                footer: {
                                    options: {},
                                },
                                groupFooter: {
                                    options: {},
                                    formatter: { "type": "none" },
                                },
                                readonly: false,
                                visible: true,
                                allowGrouping: true,
                                filter: false,
                                formatter: {}
                            },
                            {
                                id: 'momProductionType_ef01a8c8_rjlm',
                                field: 'momProductionType',
                                width: 120,
                                title: this.langService.transform("momProductionType_ef01a8c8_rjlm", this.lang, "生产类型"),
                                dataType: 'enum',
                                align: 'left',
                                halign: 'left',
                                valign: 'middle',
                                isMultilingualField: false,
                                sortable: true,
                                footer: {
                                    options: {},
                                },
                                groupFooter: {
                                    options: {},
                                    formatter: { "type": "none" },
                                },
                                readonly: false,
                                visible: true,
                                allowGrouping: true,
                                filter: false,
                                formatter: {
                                    "type": "enum",
                                    "options": {
                                        "valueField": "value",
                                        "textField": "name",
                                        "data": [
                                            {
                                                "value": "0",
                                                "name": this.langService.transform("GridField/momProductionType_ef01a8c8_rjlm/enumData/0", this.lang, "连续生产")
                                            },
                                            {
                                                "value": "1",
                                                "name": this.langService.transform("GridField/momProductionType_ef01a8c8_rjlm/enumData/1", this.lang, "不连续生产")
                                            }
                                        ]
                                    }
                                }
                            },
                            {
                                id: 'momLineMethod_59b60582_svhg',
                                field: 'momLineMethod',
                                width: 120,
                                title: this.langService.transform("momLineMethod_59b60582_svhg", this.lang, "产线方式"),
                                dataType: 'enum',
                                align: 'left',
                                halign: 'left',
                                valign: 'middle',
                                isMultilingualField: false,
                                sortable: true,
                                footer: {
                                    options: {},
                                },
                                groupFooter: {
                                    options: {},
                                    formatter: { "type": "none" },
                                },
                                readonly: false,
                                visible: true,
                                allowGrouping: true,
                                filter: false,
                                formatter: {
                                    "type": "enum",
                                    "options": {
                                        "valueField": "value",
                                        "textField": "name",
                                        "data": [
                                            {
                                                "value": "0",
                                                "name": this.langService.transform("GridField/momLineMethod_59b60582_svhg/enumData/0", this.lang, "手动")
                                            },
                                            {
                                                "value": "1",
                                                "name": this.langService.transform("GridField/momLineMethod_59b60582_svhg/enumData/1", this.lang, "自动")
                                            }
                                        ]
                                    }
                                }
                            },
                            {
                                id: 'momLineState_ff0258a7_8hy0',
                                field: 'momLineState',
                                width: 120,
                                title: this.langService.transform("momLineState_ff0258a7_8hy0", this.lang, "产线状态"),
                                dataType: 'enum',
                                align: 'left',
                                halign: 'left',
                                valign: 'middle',
                                isMultilingualField: false,
                                sortable: true,
                                footer: {
                                    options: {},
                                },
                                groupFooter: {
                                    options: {},
                                    formatter: { "type": "none" },
                                },
                                readonly: false,
                                visible: true,
                                allowGrouping: true,
                                filter: false,
                                formatter: {
                                    "type": "enum",
                                    "options": {
                                        "valueField": "value",
                                        "textField": "name",
                                        "data": [
                                            {
                                                "value": "1",
                                                "name": this.langService.transform("GridField/momLineState_ff0258a7_8hy0/enumData/1", this.lang, "运行中")
                                            },
                                            {
                                                "value": "2",
                                                "name": this.langService.transform("GridField/momLineState_ff0258a7_8hy0/enumData/2", this.lang, "已暂停")
                                            }
                                        ]
                                    }
                                }
                            },
                            {
                                id: 'momLineType_17ba2809_7puc',
                                field: 'momLineType',
                                width: 120,
                                title: this.langService.transform("momLineType_17ba2809_7puc", this.lang, "产线类型"),
                                dataType: 'enum',
                                align: 'left',
                                halign: 'left',
                                valign: 'middle',
                                isMultilingualField: false,
                                sortable: true,
                                footer: {
                                    options: {},
                                },
                                groupFooter: {
                                    options: {},
                                    formatter: { "type": "none" },
                                },
                                readonly: false,
                                visible: true,
                                allowGrouping: true,
                                filter: false,
                                formatter: {
                                    "type": "enum",
                                    "options": {
                                        "valueField": "value",
                                        "textField": "name",
                                        "data": [
                                            {
                                                "value": "1",
                                                "name": this.langService.transform("GridField/momLineType_17ba2809_7puc/enumData/1", this.lang, "备料设备")
                                            },
                                            {
                                                "value": "2",
                                                "name": this.langService.transform("GridField/momLineType_17ba2809_7puc/enumData/2", this.lang, "对接焊设备")
                                            },
                                            {
                                                "value": "3",
                                                "name": this.langService.transform("GridField/momLineType_17ba2809_7puc/enumData/3", this.lang, "弯管设备")
                                            },
                                            {
                                                "value": "4",
                                                "name": this.langService.transform("GridField/momLineType_17ba2809_7puc/enumData/4", this.lang, "装配设备")
                                            }
                                        ]
                                    }
                                }
                            },
                            {
                                id: 'workshopCode_ddb0a2bf_ovnj',
                                field: 'workshopCode',
                                width: 120,
                                title: this.langService.transform("workshopCode_ddb0a2bf_ovnj", this.lang, "车间编码"),
                                dataType: 'enum',
                                align: 'left',
                                halign: 'left',
                                valign: 'middle',
                                isMultilingualField: false,
                                sortable: true,
                                footer: {
                                    options: {},
                                },
                                groupFooter: {
                                    options: {},
                                    formatter: { "type": "none" },
                                },
                                readonly: false,
                                visible: true,
                                allowGrouping: true,
                                filter: false,
                                formatter: {
                                    "type": "enum",
                                    "options": {
                                        "valueField": "value",
                                        "textField": "name",
                                        "data": [
                                            {
                                                "value": "0",
                                                "name": this.langService.transform("GridField/workshopCode_ddb0a2bf_ovnj/enumData/0", this.lang, "A102")
                                            },
                                            {
                                                "value": "1",
                                                "name": this.langService.transform("GridField/workshopCode_ddb0a2bf_ovnj/enumData/1", this.lang, "A102_2")
                                            }
                                        ]
                                    }
                                }
                            },
                            {
                                id: 'momCreateEdit_CreatedBy_0409b66a_2fb7',
                                field: 'momCreateEdit.createdBy',
                                width: 120,
                                title: this.langService.transform("momCreateEdit_CreatedBy_0409b66a_2fb7", this.lang, "创建人"),
                                dataType: 'string',
                                align: 'left',
                                halign: 'left',
                                valign: 'middle',
                                isMultilingualField: false,
                                sortable: true,
                                footer: {
                                    options: {},
                                },
                                groupFooter: {
                                    options: {},
                                    formatter: { "type": "none" },
                                },
                                readonly: false,
                                visible: true,
                                allowGrouping: true,
                                filter: false,
                                formatter: {}
                            },
                            {
                                id: 'momCreateEdit_CreatedOn_0409b66a_tx89',
                                field: 'momCreateEdit.createdOn',
                                width: 120,
                                title: this.langService.transform("momCreateEdit_CreatedOn_0409b66a_tx89", this.lang, "创建时间"),
                                dataType: 'datetime',
                                align: 'left',
                                halign: 'left',
                                valign: 'middle',
                                isMultilingualField: false,
                                sortable: true,
                                footer: {
                                    options: {},
                                },
                                groupFooter: {
                                    options: {},
                                    formatter: { "type": "none" },
                                },
                                readonly: false,
                                visible: true,
                                allowGrouping: true,
                                filter: false,
                                formatter: { "type": "datetime", "options": { "format": "yyyy-MM-dd HH:mm:ss" } }
                            },
                            {
                                id: 'momCreateEdit_LastChangedBy_0409b66a_5uen',
                                field: 'momCreateEdit.lastChangedBy',
                                width: 120,
                                title: this.langService.transform("momCreateEdit_LastChangedBy_0409b66a_5uen", this.lang, "最后修改人"),
                                dataType: 'string',
                                align: 'left',
                                halign: 'left',
                                valign: 'middle',
                                isMultilingualField: false,
                                sortable: true,
                                footer: {
                                    options: {},
                                },
                                groupFooter: {
                                    options: {},
                                    formatter: { "type": "none" },
                                },
                                readonly: false,
                                visible: true,
                                allowGrouping: true,
                                filter: false,
                                formatter: {}
                            },
                            {
                                id: 'momCreateEdit_LastChangedOn_0409b66a_ct0j',
                                field: 'momCreateEdit.lastChangedOn',
                                width: 120,
                                title: this.langService.transform("momCreateEdit_LastChangedOn_0409b66a_ct0j", this.lang, "最后修改时间"),
                                dataType: 'datetime',
                                align: 'left',
                                halign: 'left',
                                valign: 'middle',
                                isMultilingualField: false,
                                sortable: true,
                                footer: {
                                    options: {},
                                },
                                groupFooter: {
                                    options: {},
                                    formatter: { "type": "none" },
                                },
                                readonly: false,
                                visible: true,
                                allowGrouping: true,
                                filter: false,
                                formatter: { "type": "datetime", "options": { "format": "yyyy-MM-dd HH:mm:ss" } }
                            }
                        ]
                    ];
                    this.viewModel.dataGridColumns = this.dataGridColumns;
                    this.viewModel.dataGridColumnsName = "dataGridColumns";
                    this.onFormLoad();
                };
                DataGridComponent.prototype.ngAfterViewInit = function () {
                };
                DataGridComponent.prototype.ngOnDestroy = function () {
                    // 增加表单的自我销毁
                    this.context.dispose && this.context.dispose();
                    this.context = null;
                    this.subscription = null;
                    this.declaration = null;
                    this.wizardSer = null;
                    this.keybindingService = null;
                    this.langService = null;
                    this.route = null;
                    this.router = null;
                    this.rootElement = null;
                    this.localizationService = null;
                    this.frmI18nSettingService = null;
                    this.focusInvalidService = null;
                    this.farrisGridUtils = null;
                    this.sanitizer = null;
                    this.injector = null;
                    this.enabledLanguageList = [];
                };
                DataGridComponent.prototype.handleSizeChange = function (size) {
                    this.size = size;
                };
                DataGridComponent.prototype.onFormLoad = function () {
                };
                __decorate([
                    ViewChild('dataGridDataGrid'),
                    __metadata("design:type", DatagridComponent)
                ], DataGridComponent.prototype, "dataGridDataGrid", void 0);
                __decorate([
                    HostBinding('class'),
                    __metadata("design:type", Object)
                ], DataGridComponent.prototype, "cls", void 0);
                DataGridComponent = __decorate([
                    Component({
                        selector: 'app-datagridcomponent',
                        templateUrl: './datagridcomponent.html',
                        styleUrls: ['./datagridcomponent.scss'],
                        providers: [
                            FARRIS_DEVKIT_FRAME_PROVIDERS,
                            FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
                            { provide: FRAME_ID, useValue: 'data-grid-component' },
                            { provide: BindingData, useClass: BindingData },
                            { provide: Repository, useExisting: DgYjylineManagementRepository },
                            LangService,
                            { provide: NAMESPACE, useValue: '' },
                            { provide: ServerSideToken, useClass: BefLookupRestService },
                            { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
                            { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
                            { provide: Form, useClass: DataGridComponentViewmodelForm },
                            { provide: UIState, useClass: DataGridComponentViewmodelUIState },
                            { provide: ViewModel, useClass: DataGridComponentViewmodel },
                            { provide: EXCEPTION_HANDLER, useValue: null },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: ChangePage1Handler, multi: true },
                        ]
                    }),
                    __metadata("design:paramtypes", [WizardService,
                        KeybindingService,
                        LangService,
                        ActivatedRoute,
                        Router,
                        ElementRef,
                        LocalizationService,
                        FrmI18nSettingService,
                        FocusInvalidService,
                        CommonUtils,
                        DomSanitizer,
                        Injector])
                ], DataGridComponent);
                return DataGridComponent;
            }(FrameComponent));

            var routes$1 = [
                {
                    path: '',
                    component: Modalcontainer7687dgyjylinemanagementfromtRootComponent,
                    children: [],
                    resolve: {
                        'translate': Modalcontainer7687dgyjylinemanagementfromtTranslateResolveService
                    }
                }
            ];
            var Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTRoutingModule = /** @class */ (function () {
                function Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTRoutingModule() {
                }
                Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTRoutingModule = __decorate([
                    NgModule({
                        imports: [
                            RouterModule.forChild(routes$1)
                        ],
                        exports: [
                            RouterModule
                        ]
                    })
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTRoutingModule);
                return Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTRoutingModule;
            }());

            var Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodel = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodel, _super);
                function Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodel() {
                    var _this = _super !== null && _super.apply(this, arguments) || this;
                    _this.bindingPath = '/';
                    _this.dom = {};
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodel = __decorate([
                    Injectable()
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodel);
                return Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodel;
            }(ViewModel));

            var Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm, _super);
                function Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgFormControl({
                        id: 'momLineCode_6bd0d227_ihes',
                        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momLineCode_6bd0d227_ihes}}",
                        binding: 'momLineCode',
                        updateOn: 'blur',
                        defaultI18nValue: '产线编码',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            },
                            {
                                type: 'matches',
                                constraints: [''],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm.prototype, "momLineCode", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momLineName_51b34e7a_2afc',
                        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momLineName_51b34e7a_2afc}}",
                        binding: 'momLineName',
                        updateOn: 'blur',
                        defaultI18nValue: '产线名称',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            },
                            {
                                type: 'matches',
                                constraints: [''],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm.prototype, "momLineName", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momProductionType_ac9bd51a_wah9',
                        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momProductionType_ac9bd51a_wah9}}",
                        binding: 'momProductionType',
                        updateOn: 'change',
                        defaultI18nValue: '生产类型',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm.prototype, "momProductionType", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m',
                        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m}}",
                        binding: 'momWorkCenterName.momWorkCenterName_MomWorkCenterName',
                        updateOn: 'blur',
                        defaultI18nValue: '工作中心名称',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm.prototype, "momWorkCenterName_MomWorkCenterName_MomWorkCenterName", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momLineMethod_8a1b0be4_srxe',
                        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momLineMethod_8a1b0be4_srxe}}",
                        binding: 'momLineMethod',
                        updateOn: 'change',
                        defaultI18nValue: '产线方式',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm.prototype, "momLineMethod", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momFeature_7d19d85e_0ib6',
                        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momFeature_7d19d85e_0ib6}}",
                        binding: 'momFeature',
                        updateOn: 'change',
                        defaultI18nValue: '产线特征信息',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm.prototype, "momFeature", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momIsSawing_20fd8fc7_uq8k',
                        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momIsSawing_20fd8fc7_uq8k}}",
                        binding: 'momIsSawing',
                        updateOn: 'change',
                        defaultI18nValue: '可同时锯切两根',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm.prototype, "momIsSawing", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momSawingOnelength_0d4d880b_lg0c',
                        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momSawingOnelength_0d4d880b_lg0c}}",
                        binding: 'momSawingOnelength',
                        updateOn: 'change',
                        defaultI18nValue: '是否锯切第一段可允许长度在0.5-1m',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm.prototype, "momSawingOnelength", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momProductionlinebpan_cb09f20b_kvbp',
                        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momProductionlinebpan_cb09f20b_kvbp}}",
                        binding: 'momProductionlinebpan',
                        updateOn: 'change',
                        defaultI18nValue: '产线所属跨',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm.prototype, "momProductionlinebpan", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momLineType_da218704_bniv',
                        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momLineType_da218704_bniv}}",
                        binding: 'momLineType',
                        updateOn: 'change',
                        defaultI18nValue: '产线类型',
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm.prototype, "momLineType", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph',
                        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph}}",
                        binding: 'momStore.momStore_MomReservoirAreaName',
                        updateOn: 'blur',
                        defaultI18nValue: '库区名称',
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm.prototype, "momStore_MomStore_MomReservoirAreaName", void 0);
                __decorate([
                    NgFormControl({
                        id: 'workshopCode_d271f54f_x8a2',
                        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_workshopCode_d271f54f_x8a2}}",
                        binding: 'workshopCode',
                        updateOn: 'change',
                        defaultI18nValue: '车间编码',
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm.prototype, "workshopCode", void 0);
                Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm = __decorate([
                    Injectable(),
                    NgValidateForm({
                        formGroupName: '产线管理',
                        enableValidate: true
                    }),
                    Injectable()
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm);
                return Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm;
            }(Form));

            var Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelUIState = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelUIState, _super);
                function Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelUIState() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelUIState = __decorate([
                    Injectable()
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelUIState);
                return Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelUIState;
            }(UIState));

            var Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent = /** @class */ (function (_super) {
                __extends(Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent, _super);
                function Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent(wizardSer, keybindingService, langService, route, router, rootElement, localizationService, frmI18nSettingService, focusInvalidService, componentManagerService, sanitizer, injector) {
                    var _this = _super.call(this, injector) || this;
                    _this.wizardSer = wizardSer;
                    _this.keybindingService = keybindingService;
                    _this.langService = langService;
                    _this.route = route;
                    _this.router = router;
                    _this.rootElement = rootElement;
                    _this.localizationService = localizationService;
                    _this.frmI18nSettingService = frmI18nSettingService;
                    _this.focusInvalidService = focusInvalidService;
                    _this.componentManagerService = componentManagerService;
                    _this.sanitizer = sanitizer;
                    _this.injector = injector;
                    _this.cls = 'f-struct-wrapper ';
                    _this.lang = "";
                    _this.size = {};
                    _this.enabledLanguageList = [];
                    _this.tabsToolbarStates = new BehaviorSubject({});
                    _this.tabsToolbarVisibleStates = new BehaviorSubject({});
                    _this.SectionbasicformsectionMainTitle = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_Section/basic-form-section/mainTitle", _this.lang, "基本信息");
                    _this.SectionbasicformsectionSubTitle = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_Section/basic-form-section/subTitle", _this.lang, "");
                    _this.LookupEditmomWorkCenterNameMomWorkCenterNameMomWorkCenterName41758bd7468mDialogTitle = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/dialogTitle", _this.lang, "");
                    _this.momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m_PlaceHolder = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/placeHolder", _this.lang, "");
                    _this.momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468mQuickSelect = {
                        "enable": false,
                        "showItemsCount": 10,
                        "showMore": true
                    };
                    _this.LookupEditmomStoreMomStoreMomReservoirAreaName8f1fd10ah4phDialogTitle = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/dialogTitle", _this.lang, "");
                    _this.momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph_PlaceHolder = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/placeHolder", _this.lang, "");
                    _this.momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4phQuickSelect = {
                        "enable": false,
                        "showItemsCount": 10,
                        "showMore": true
                    };
                    _this.momProductionType_ac9bd51a_wah9EnumData = [
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionType_ac9bd51a_wah9/enumData/0", _this.lang, "连续生产"),
                            "value": "0"
                        },
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionType_ac9bd51a_wah9/enumData/1", _this.lang, "不连续生产"),
                            "value": "1"
                        }
                    ];
                    _this.momProductionType_ac9bd51a_wah9_PlaceHolder = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionType_ac9bd51a_wah9/placeHolder", _this.lang, "");
                    _this.momLineMethod_8a1b0be4_srxeEnumData = [
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineMethod_8a1b0be4_srxe/enumData/0", _this.lang, "手动"),
                            "value": "0"
                        },
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineMethod_8a1b0be4_srxe/enumData/1", _this.lang, "自动"),
                            "value": "1"
                        }
                    ];
                    _this.momLineMethod_8a1b0be4_srxe_PlaceHolder = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineMethod_8a1b0be4_srxe/placeHolder", _this.lang, "");
                    _this.momLineType_da218704_bnivEnumData = [
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/1", _this.lang, "备料设备"),
                            "value": "1"
                        },
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/2", _this.lang, "对接焊设备"),
                            "value": "2"
                        },
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/3", _this.lang, "弯管设备"),
                            "value": "3"
                        },
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/4", _this.lang, "装配设备"),
                            "value": "4"
                        }
                    ];
                    _this.momLineType_da218704_bniv_PlaceHolder = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/placeHolder", _this.lang, "");
                    _this.momFeature_7d19d85e_0ib6EnumData = [
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/enumData/0", _this.lang, "没有特殊处理"),
                            "value": "0"
                        },
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/enumData/1", _this.lang, "代表在0.5-1M 时先切第一段"),
                            "value": "1"
                        },
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/enumData/2", _this.lang, "代表切完后再完全其他工序"),
                            "value": "2"
                        }
                    ];
                    _this.momFeature_7d19d85e_0ib6_PlaceHolder = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/placeHolder", _this.lang, "");
                    _this.momProductionlinebpan_cb09f20b_kvbpEnumData = [
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionlinebpan_cb09f20b_kvbp/enumData/0", _this.lang, "5跨"),
                            "value": "0"
                        },
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionlinebpan_cb09f20b_kvbp/enumData/1", _this.lang, "7跨"),
                            "value": "1"
                        }
                    ];
                    _this.momProductionlinebpan_cb09f20b_kvbp_PlaceHolder = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionlinebpan_cb09f20b_kvbp/placeHolder", _this.lang, "");
                    _this.momIsSawing_20fd8fc7_uq8kEnumData = [
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momIsSawing_20fd8fc7_uq8k/enumData/0", _this.lang, "是"),
                            "value": "0"
                        },
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momIsSawing_20fd8fc7_uq8k/enumData/1", _this.lang, "否"),
                            "value": "1"
                        }
                    ];
                    _this.momIsSawing_20fd8fc7_uq8k_PlaceHolder = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momIsSawing_20fd8fc7_uq8k/placeHolder", _this.lang, "");
                    _this.momSawingOnelength_0d4d880b_lg0cEnumData = [
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momSawingOnelength_0d4d880b_lg0c/enumData/0", _this.lang, "是"),
                            "value": "0"
                        },
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momSawingOnelength_0d4d880b_lg0c/enumData/1", _this.lang, "否"),
                            "value": "1"
                        }
                    ];
                    _this.momSawingOnelength_0d4d880b_lg0c_PlaceHolder = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momSawingOnelength_0d4d880b_lg0c/placeHolder", _this.lang, "");
                    _this.workshopCode_d271f54f_x8a2EnumData = [
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/workshopCode_d271f54f_x8a2/enumData/0", _this.lang, "A102"),
                            "value": "0"
                        },
                        {
                            "name": _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/workshopCode_d271f54f_x8a2/enumData/1", _this.lang, "A102_2"),
                            "value": "1"
                        }
                    ];
                    _this.workshopCode_d271f54f_x8a2_PlaceHolder = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/workshopCode_d271f54f_x8a2/placeHolder", _this.lang, "");
                    _this.momLineCode_6bd0d227_ihes_PlaceHolder = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momLineCode_6bd0d227_ihes/placeHolder", _this.lang, "");
                    _this.momLineName_51b34e7a_2afc_PlaceHolder = _this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momLineName_51b34e7a_2afc/placeHolder", _this.lang, "");
                    _this.lang = localStorage.getItem('languageCode') || "zh-CHS";
                    _this.viewModel.verifycationChanged.subscribe(function (verifyInformations) {
                        _this.focusInvalidService.focusInvalidInput(verifyInformations, _this.rootElement);
                    });
                    if (_this.frmI18nSettingService) {
                        var i18nSetting = _this.frmI18nSettingService.getSetting();
                        if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                            i18nSetting.languages.forEach(function (item) {
                                _this.enabledLanguageList.push({
                                    code: item.code,
                                    name: item.name
                                });
                            });
                        }
                        else {
                            console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                            _this.enabledLanguageList.push({ "code": "en", "name": "English" });
                            _this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
                        }
                    }
                    return _this;
                }
                Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent.prototype.ngOnInit = function () {
                    var _this = this;
                    if (this.keybindingService) {
                        this.viewModel.keybindingMap.forEach(function (keyBinding, method) {
                            _this.keybindingService.register(keyBinding, function () {
                                return _this.viewModel[method]();
                            });
                        });
                    }
                    this.onFormLoad();
                };
                Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent.prototype.ngAfterViewInit = function () {
                    this.componentManagerService.appendControl('momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m', this.momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m);
                    this.componentManagerService.appendControl('momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph', this.momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph);
                };
                Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent.prototype.ngOnDestroy = function () {
                    // 增加表单的自我销毁
                    this.context.dispose && this.context.dispose();
                    this.context = null;
                    this.subscription = null;
                    this.declaration = null;
                    this.wizardSer = null;
                    this.keybindingService = null;
                    this.langService = null;
                    this.route = null;
                    this.router = null;
                    this.rootElement = null;
                    this.localizationService = null;
                    this.frmI18nSettingService = null;
                    this.focusInvalidService = null;
                    this.sanitizer = null;
                    this.injector = null;
                    this.enabledLanguageList = [];
                };
                Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent.prototype.handleSizeChange = function (size) {
                    this.size = size;
                };
                Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent.prototype.onFormLoad = function () {
                };
                __decorate([
                    ViewChild('momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m'),
                    __metadata("design:type", LookupGridComponent)
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent.prototype, "momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m", void 0);
                __decorate([
                    ViewChild('momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph'),
                    __metadata("design:type", LookupGridComponent)
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent.prototype, "momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph", void 0);
                __decorate([
                    HostBinding('class'),
                    __metadata("design:type", Object)
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent.prototype, "cls", void 0);
                Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent = __decorate([
                    Component({
                        selector: 'app-basicformcomponent',
                        templateUrl: './basicformcomponent.html',
                        styleUrls: ['./basicformcomponent.scss'],
                        providers: [
                            FARRIS_DEVKIT_FRAME_PROVIDERS,
                            FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
                            { provide: FRAME_ID, useValue: 'DgYjylineManagementFromT-hs1l-component_dgyjylinemanagementfromt_basic-form-component' },
                            { provide: BindingData, useClass: BindingData },
                            { provide: Repository, useExisting: Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository },
                            Modalcontainer7687dgyjylinemanagementfromtLangService,
                            { provide: NAMESPACE, useValue: 'DgYjylineManagementFromT-hs1l-component_dgyjylinemanagementfromt' },
                            { provide: ServerSideToken, useClass: BefLookupRestService },
                            { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
                            { provide: Form, useClass: Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm },
                            { provide: UIState, useClass: Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelUIState },
                            { provide: ViewModel, useClass: Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodel },
                            { provide: EXCEPTION_HANDLER, useValue: null },
                        ]
                    }),
                    __metadata("design:paramtypes", [WizardService,
                        KeybindingService,
                        Modalcontainer7687dgyjylinemanagementfromtLangService,
                        ActivatedRoute,
                        Router,
                        ElementRef,
                        LocalizationService,
                        FrmI18nSettingService,
                        FocusInvalidService,
                        ComponentManagerService,
                        DomSanitizer,
                        Injector])
                ], Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent);
                return Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent;
            }(FrameComponent));

            var Modalcontainer7687dgyjylinemanagementfromtJitMissingTranslationHandler = /** @class */ (function () {
                function Modalcontainer7687dgyjylinemanagementfromtJitMissingTranslationHandler() {
                }
                Modalcontainer7687dgyjylinemanagementfromtJitMissingTranslationHandler.prototype.handle = function (params) {
                    return "JitI18nDefaultValue";
                };
                return Modalcontainer7687dgyjylinemanagementfromtJitMissingTranslationHandler;
            }());
            var ɵ0$5 = (createTranslateLoader$1), ɵ1$4 = localStorage.getItem('languageCode') || 'zh-CHS', ɵ2$3 = function () { return window.location.protocol + "//" + window.location.hostname + ":" + window.location.port; };
            var Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTModule = /** @class */ (function () {
                function Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTModule(trans) {
                    this.trans = trans;
                }
                Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTModule = __decorate([
                    NgModule({
                        exports: [
                            Modalcontainer7687dgyjylinemanagementfromtRootComponent
                        ],
                        bootstrap: [
                            Modalcontainer7687dgyjylinemanagementfromtRootComponent
                        ],
                        entryComponents: [
                            Modalcontainer7687dgyjylinemanagementfromtRootComponent
                        ],
                        declarations: [
                            Modalcontainer7687dgyjylinemanagementfromtLangPipe,
                            Modalcontainer7687dgyjylinemanagementfromtSafeHtmlPipe,
                            Modalcontainer7687dgyjylinemanagementfromtRootComponent,
                            Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent
                        ],
                        imports: [
                            CommonModule,
                            FormsModule,
                            ReactiveFormsModule,
                            LayoutModule,
                            KendoBindingModule,
                            FlexLayoutModule,
                            LoadingModule.forRoot(),
                            MessagerModule.forRoot(),
                            NotifyModule.forRoot(),
                            CommandServicesModule,
                            FResponseToolbarModule,
                            FarrisFormsModule,
                            FormMessageModule,
                            TranslateModule.forRoot({
                                loader: {
                                    provide: TranslateLoader,
                                    useFactory: ɵ0$5,
                                    deps: [HttpClient]
                                },
                                missingTranslationHandler: { provide: MissingTranslationHandler, useClass: Modalcontainer7687dgyjylinemanagementfromtJitMissingTranslationHandler }
                            }),
                            VerifyDetailModule,
                            FarrisTooltipModule,
                            GridModule,
                            DateInputsModule,
                            FarrisCommonModule,
                            DateHelperModule.forRoot(),
                            DropDownsModule,
                            ButtonsModule,
                            FarrisTabsModule,
                            FarrisTagModule,
                            FarrisSidebarModule,
                            UploadDialogMoudle,
                            InputsModule,
                            IntlModule,
                            LookupModule,
                            TreeTableModule,
                            FieldGroupModule,
                            FarrisSectionModule,
                            FarrisDatePickerModule,
                            FarrisTimeSpinnerModule,
                            WizardModule,
                            QuerySolutionModule,
                            FarrisButtonModule,
                            ListViewModule,
                            TimePickerModule,
                            AngularDraggableModule,
                            SplitterModule,
                            ListNavModule,
                            TextModule,
                            WFRuntimeModule,
                            MultiSelectModule,
                            InputGroupModule,
                            ComboListModule,
                            CloudPrintModule,
                            DatagridEditorsModule,
                            FarrisHtmlEditorModule,
                            ViewChangeModule,
                            ListFilterModule,
                            SimpleFilterModule,
                            AvatarModule,
                            UiFlowchartModule,
                            CalendarModule,
                            NumberSpinnerModule,
                            ComboLookupModule,
                            ScrollspyModule,
                            LanguageTextboxModule,
                            DynamicControlGroupModule,
                            FileListModule,
                            SwitchModule.forRoot(),
                            FarrisFooterModule,
                            BatchEditDialogModule,
                            DiscussionGroupModule,
                            NavModule,
                            TagsModule,
                            FfileuploadAdaptUnifileModule,
                            DatagridFilterRowModule.forRoot(),
                            DatagridSettingsModule.forRoot(),
                            DatagridModule.forRoot(EditorProviders.slice()),
                            EditorModule.forRoot('/platform/common/web/assets/tinymce/tinymce.min.js'),
                            FrmCommonModule.forRoot(),
                            FEHeaderFooterModule,
                            FEPageModalModule.forRoot(),
                            FeatureEditorModule,
                            FEScrollCollapsibleAreaModule,
                            Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTRoutingModule,
                        ],
                        providers: [
                            { provide: LOCALE_ID, useValue: ɵ1$4 },
                            Modalcontainer7687dgyjylinemanagementfromtTranslateResolveService,
                            FARRIS_DEVKIT_APP_PROVIDERS,
                            FrameworkVariableService,
                            FrmI18nSettingService,
                            FileViewerService,
                            { provide: FORM_PATH_TOKEN, useValue: '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgcxgl-front/dgyjylinemanagementfromt/' },
                            { provide: BE_SERVER_URI_TOKEN, useFactory: ɵ2$3 }
                        ]
                    }),
                    __metadata("design:paramtypes", [Modalcontainer7687dgyjylinemanagementfromtTranslateResolveService])
                ], Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTModule);
                return Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTModule;
            }());
            function createTranslateLoader$1(http) {
                return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgcxgl-front/dgyjylinemanagementfromt/i18n/', '.json');
            }

            var JitMissingTranslationHandler = /** @class */ (function () {
                function JitMissingTranslationHandler() {
                }
                JitMissingTranslationHandler.prototype.handle = function (params) {
                    return "JitI18nDefaultValue";
                };
                return JitMissingTranslationHandler;
            }());
            var ɵ0$6 = (createTranslateLoader$2), ɵ1$5 = localStorage.getItem('languageCode') || 'zh-CHS', ɵ2$4 = function () { return window.location.protocol + "//" + window.location.hostname + ":" + window.location.port; };
            var DgYjylineManagementFromZModule = /** @class */ (function () {
                function DgYjylineManagementFromZModule(trans) {
                    this.trans = trans;
                }
                DgYjylineManagementFromZModule = __decorate([
                    NgModule({
                        exports: [
                            RootComponent
                        ],
                        bootstrap: [
                            RootComponent
                        ],
                        entryComponents: [
                            RootComponent
                        ],
                        declarations: [
                            LangPipe,
                            SafeHtmlPipe,
                            RootComponent,
                            DataGridComponent
                        ],
                        imports: [
                            CommonModule,
                            FormsModule,
                            ReactiveFormsModule,
                            LayoutModule,
                            KendoBindingModule,
                            FlexLayoutModule,
                            LoadingModule.forRoot(),
                            MessagerModule.forRoot(),
                            NotifyModule.forRoot(),
                            CommandServicesModule,
                            FResponseToolbarModule,
                            FarrisFormsModule,
                            FormMessageModule,
                            TranslateModule.forRoot({
                                loader: {
                                    provide: TranslateLoader,
                                    useFactory: ɵ0$6,
                                    deps: [HttpClient]
                                },
                                missingTranslationHandler: { provide: MissingTranslationHandler, useClass: JitMissingTranslationHandler }
                            }),
                            VerifyDetailModule,
                            FarrisTooltipModule,
                            GridModule,
                            DateInputsModule,
                            FarrisCommonModule,
                            DateHelperModule.forRoot(),
                            DropDownsModule,
                            ButtonsModule,
                            FarrisTabsModule,
                            FarrisTagModule,
                            FarrisSidebarModule,
                            UploadDialogMoudle,
                            InputsModule,
                            IntlModule,
                            LookupModule,
                            TreeTableModule,
                            FieldGroupModule,
                            FarrisSectionModule,
                            FarrisDatePickerModule,
                            FarrisTimeSpinnerModule,
                            WizardModule,
                            QuerySolutionModule,
                            FarrisButtonModule,
                            ListViewModule,
                            TimePickerModule,
                            AngularDraggableModule,
                            SplitterModule,
                            ListNavModule,
                            TextModule,
                            WFRuntimeModule,
                            MultiSelectModule,
                            InputGroupModule,
                            ComboListModule,
                            CloudPrintModule,
                            DatagridEditorsModule,
                            FarrisHtmlEditorModule,
                            ViewChangeModule,
                            ListFilterModule,
                            SimpleFilterModule,
                            AvatarModule,
                            UiFlowchartModule,
                            CalendarModule,
                            NumberSpinnerModule,
                            ComboLookupModule,
                            ScrollspyModule,
                            LanguageTextboxModule,
                            DynamicControlGroupModule,
                            FileListModule,
                            SwitchModule.forRoot(),
                            FarrisFooterModule,
                            BatchEditDialogModule,
                            DiscussionGroupModule,
                            NavModule,
                            TagsModule,
                            FfileuploadAdaptUnifileModule,
                            DatagridFilterRowModule.forRoot(),
                            DatagridSettingsModule.forRoot(),
                            DatagridModule.forRoot(EditorProviders.slice()),
                            EditorModule.forRoot('/platform/common/web/assets/tinymce/tinymce.min.js'),
                            FrmCommonModule.forRoot(),
                            FEHeaderFooterModule,
                            FEPageModalModule.forRoot(),
                            FeatureEditorModule,
                            FEScrollCollapsibleAreaModule,
                            DgYjylineManagementFromZRoutingModule,
                            Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTModule,
                        ],
                        providers: [
                            { provide: LOCALE_ID, useValue: ɵ1$5 },
                            TranslateResolveService,
                            FARRIS_DEVKIT_APP_PROVIDERS,
                            FrameworkVariableService,
                            FrmI18nSettingService,
                            FileViewerService,
                            { provide: FORM_PATH_TOKEN, useValue: '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgcxgl-front/dgyjylinemanagementfromz/' },
                            { provide: BE_SERVER_URI_TOKEN, useFactory: ɵ2$4 }
                        ]
                    }),
                    __metadata("design:paramtypes", [TranslateResolveService])
                ], DgYjylineManagementFromZModule);
                return DgYjylineManagementFromZModule;
            }());
            function createTranslateLoader$2(http) {
                return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgcxgl-front/dgyjylinemanagementfromz/i18n/', '.json');
            }

            /**
             * @fileoverview This file was generated by the Angular template compiler. Do not edit.
             *
             * @suppress {suspiciousCode,uselessCode,missingProperties,missingOverride,checkTypes}
             * tslint:disable
             */ 
            var RouterModuleNgFactory = ɵcmf(RouterModule, [], function (_l) { return ɵmod([ɵmpd(512, ComponentFactoryResolver, ɵCodegenComponentFactoryResolver, [[8, [ɵEmptyOutletComponentNgFactory]], [3, ComponentFactoryResolver], NgModuleRef]), ɵmpd(1073742336, RouterModule, RouterModule, [[2, ɵangular_packages_router_router_a], [2, Router]])]); });
            var styles_ɵEmptyOutletComponent = [];
            var RenderType_ɵEmptyOutletComponent = ɵcrt({ encapsulation: 2, styles: styles_ɵEmptyOutletComponent, data: {} });
            function View_ɵEmptyOutletComponent_0(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 16777216, null, null, 1, "router-outlet", [], null, null, null, null, null)), ɵdid(1, 212992, null, 0, RouterOutlet, [ChildrenOutletContexts, ViewContainerRef, ComponentFactoryResolver, [8, null], ChangeDetectorRef], null, null)], function (_ck, _v) { _ck(_v, 1, 0); }, null); }
            function View_ɵEmptyOutletComponent_Host_0(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "ng-component", [], null, null, null, View_ɵEmptyOutletComponent_0, RenderType_ɵEmptyOutletComponent)), ɵdid(1, 49152, null, 0, ɵEmptyOutletComponent, [], null, null)], null, null); }
            var ɵEmptyOutletComponentNgFactory = ɵccf("ng-component", ɵEmptyOutletComponent, View_ɵEmptyOutletComponent_Host_0, {}, {}, []);

            /**
             * @fileoverview This file was generated by the Angular template compiler. Do not edit.
             *
             * @suppress {suspiciousCode,uselessCode,missingProperties,missingOverride,checkTypes}
             * tslint:disable
             */ 
            var styles = [""];

            /**
             * @fileoverview This file was generated by the Angular template compiler. Do not edit.
             *
             * @suppress {suspiciousCode,uselessCode,missingProperties,missingOverride,checkTypes}
             * tslint:disable
             */ 
            var styles$1 = [""];

            /**
             * @fileoverview This file was generated by the Angular template compiler. Do not edit.
             *
             * @suppress {suspiciousCode,uselessCode,missingProperties,missingOverride,checkTypes}
             * tslint:disable
             */ 
            var styles_DataGridComponent = [styles$1];
            var RenderType_DataGridComponent = ɵcrt({ encapsulation: 0, styles: styles_DataGridComponent, data: {} });
            function View_DataGridComponent_2(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "farris-datagrid", [["class", "f-component-grid"], ["datagridRef", ""], ["farris-grid-end-edit", ""], ["farris-remote-summary-command", ""], ["farris-use-binding-data", ""], ["id", "dataGrid"]], [[4, "position", null], [2, "f-datagrid-full", null], [2, "f-datagrid-auto-height", null]], [[null, "pageChanged"], [null, "scrollYLoad"], [null, "pageSizeChanged"], [null, "click"], [null, "selectChanged"], [null, "unSelect"], [null, "checkedChange"], [null, "filterChanged"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("click" === en)) {
                    var pd_0 = (ɵnov(_v, 4).onClick($event) !== false);
                    ad = (pd_0 && ad);
                } if (("pageChanged" === en)) {
                    var pd_1 = (ɵnov(_v, 7).pageChangedHandler($event) !== false);
                    ad = (pd_1 && ad);
                } if (("selectChanged" === en)) {
                    var pd_2 = (ɵnov(_v, 7).selectedRowChanged($event) !== false);
                    ad = (pd_2 && ad);
                } if (("unSelect" === en)) {
                    var pd_3 = (ɵnov(_v, 7).unSelected($event) !== false);
                    ad = (pd_3 && ad);
                } if (("checkedChange" === en)) {
                    var pd_4 = (ɵnov(_v, 7).checkedChanged($event) !== false);
                    ad = (pd_4 && ad);
                } if (("pageSizeChanged" === en)) {
                    var pd_5 = (ɵnov(_v, 7).pageSizeChanged($event) !== false);
                    ad = (pd_5 && ad);
                } if (("scrollYLoad" === en)) {
                    var pd_6 = (ɵnov(_v, 7).scrollY($event) !== false);
                    ad = (pd_6 && ad);
                } if (("filterChanged" === en)) {
                    var pd_7 = (ɵnov(_v, 7).filterChanged($event) !== false);
                    ad = (pd_7 && ad);
                } if (("pageChanged" === en)) {
                    var pd_8 = (_co.viewModel.ChangePage1($event) !== false);
                    ad = (pd_8 && ad);
                } if (("scrollYLoad" === en)) {
                    var pd_9 = (_co.viewModel.ChangePage1($event) !== false);
                    ad = (pd_9 && ad);
                } if (("pageSizeChanged" === en)) {
                    var pd_10 = (_co.viewModel.ChangePage1($event) !== false);
                    ad = (pd_10 && ad);
                } return ad; }, View_DatagridComponent_0, RenderType_DatagridComponent)), ɵprd(4608, null, DatagridSmartFilterService, DatagridSmartFilterService, []), ɵprd(512, null, DatagridFacadeService, DatagridFacadeService, [HttpClient]), ɵprd(512, null, DatagridService, DatagridService, []), ɵdid(4, 6275072, [[1, 4], ["dataGridDataGrid", 4]], 1, DatagridComponent, [ChangeDetectorRef, ElementRef, Injector, NgZone, DatagridFacadeService, DatagridService, ApplicationRef, DomSanitizer, Renderer2], { id: [0, "id"], autoHeight: [1, "autoHeight"], maxHeight: [2, "maxHeight"], showBorder: [3, "showBorder"], striped: [4, "striped"], headerWrap: [5, "headerWrap"], footerHeight: [6, "footerHeight"], footerDataFrom: [7, "footerDataFrom"], footerPosition: [8, "footerPosition"], rowHeight: [9, "rowHeight"], fit: [10, "fit"], fitColumns: [11, "fitColumns"], autoFitColumns: [12, "autoFitColumns"], scrollBarShowMode: [13, "scrollBarShowMode"], showLineNumber: [14, "showLineNumber"], lineNumberTitle: [15, "lineNumberTitle"], lineNumberWidth: [16, "lineNumberWidth"], lockPagination: [17, "lockPagination"], pagination: [18, "pagination"], pageList: [19, "pageList"], pageSize: [20, "pageSize"], showPageList: [21, "showPageList"], showGotoInput: [22, "showGotoInput"], multiSelect: [23, "multiSelect"], showCheckbox: [24, "showCheckbox"], showAllCheckbox: [25, "showAllCheckbox"], checkOnSelect: [26, "checkOnSelect"], selectOnCheck: [27, "selectOnCheck"], selectionMode: [28, "selectionMode"], keepSelect: [29, "keepSelect"], useBlankWhenDataIsEmpty: [30, "useBlankWhenDataIsEmpty"], emptyDataHeight: [31, "emptyDataHeight"], fields: [32, "fields"], nowrap: [33, "nowrap"], virtualized: [34, "virtualized"], virtualizedAsyncLoad: [35, "virtualizedAsyncLoad"], editMode: [36, "editMode"], enableEditCellStyle: [37, "enableEditCellStyle"], selectOnEditing: [38, "selectOnEditing"], enableDragColumn: [39, "enableDragColumn"], expandGroupRows: [40, "expandGroupRows"], groupSummaryPosition: [41, "groupSummaryPosition"], showGroupColumn: [42, "showGroupColumn"], showRowGroupPanel: [43, "showRowGroupPanel"], AutoColumnWidthUseDblclick: [44, "AutoColumnWidthUseDblclick"], mergeCell: [45, "mergeCell"], enableSimpleMode: [46, "enableSimpleMode"], enableScheme: [47, "enableScheme"], clearSelectionsWhenDataIsEmpty: [48, "clearSelectionsWhenDataIsEmpty"], enableContextMenu: [49, "enableContextMenu"], enableHighlightCell: [50, "enableHighlightCell"] }, { pageSizeChanged: "pageSizeChanged", pageChanged: "pageChanged", filterChanged: "filterChanged", selectChanged: "selectChanged", unSelect: "unSelect", scrollYLoad: "scrollYLoad", checkedChange: "checkedChange" }), ɵqud(603979776, 9, { dgColumns: 1 }), ɵpad(6, 5), ɵdid(7, 737280, null, 0, FarrisDatagridUseBindingDataDirective, [BindingData, ViewModel, DatagridComponent], null, null), ɵdid(8, 737280, null, 0, EditableDirective, [BindingData, ViewModel, DatagridComponent, DateTimeHelperService, Injector, RuntimeStateService, DialogService$1, NgZone], { gridEditable: [0, "gridEditable"], disableGroupOnEditing: [1, "disableGroupOnEditing"] }, null), ɵdid(9, 147456, null, 0, FarrisDataGridEndEditDirective, [AppContext, DatagridComponent], null, null), ɵdid(10, 16384, null, 0, FarrisDataGridRemoteSummaryDirective, [ViewModel, DatagridComponent], { remoteSummaryCommand: [0, "remoteSummaryCommand"] }, null), ɵdid(11, 4407296, null, 0, DatagridComponentRefDirective, [Injector, DatagridComponent, ElementRef, FrameContext], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_3 = "dataGrid"; var currVal_4 = false; var currVal_5 = 300; var currVal_6 = false; var currVal_7 = true; var currVal_8 = false; var currVal_9 = 29; var currVal_10 = "client"; var currVal_11 = "bottom"; var currVal_12 = 30; var currVal_13 = true; var currVal_14 = true; var currVal_15 = false; var currVal_16 = "auto"; var currVal_17 = false; var currVal_18 = _co.dataGridlineNumberTitle; var currVal_19 = 36; var currVal_20 = (_co.viewModel.stateMachine && _co.viewModel.stateMachine["editable"]); var currVal_21 = true; var currVal_22 = _ck(_v, 6, 0, 10, 20, 30, 50, 100); var currVal_23 = 20; var currVal_24 = false; var currVal_25 = false; var currVal_26 = true; var currVal_27 = true; var currVal_28 = true; var currVal_29 = false; var currVal_30 = false; var currVal_31 = "default"; var currVal_32 = true; var currVal_33 = false; var currVal_34 = 36; var currVal_35 = _co.viewModel.dataGridColumns; var currVal_36 = true; var currVal_37 = false; var currVal_38 = false; var currVal_39 = "cell"; var currVal_40 = false; var currVal_41 = false; var currVal_42 = false; var currVal_43 = true; var currVal_44 = "groupFooterRow"; var currVal_45 = true; var currVal_46 = false; var currVal_47 = true; var currVal_48 = false; var currVal_49 = false; var currVal_50 = false; var currVal_51 = true; var currVal_52 = false; var currVal_53 = false; _ck(_v, 4, 1, [currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21, currVal_22, currVal_23, currVal_24, currVal_25, currVal_26, currVal_27, currVal_28, currVal_29, currVal_30, currVal_31, currVal_32, currVal_33, currVal_34, currVal_35, currVal_36, currVal_37, currVal_38, currVal_39, currVal_40, currVal_41, currVal_42, currVal_43, currVal_44, currVal_45, currVal_46, currVal_47, currVal_48, currVal_49, currVal_50, currVal_51, currVal_52, currVal_53]); _ck(_v, 7, 0); var currVal_54 = (_co.viewModel.stateMachine && _co.viewModel.stateMachine["editable"]); var currVal_55 = true; _ck(_v, 8, 0, currVal_54, currVal_55); var currVal_56 = ""; _ck(_v, 10, 0, currVal_56); _ck(_v, 11, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 4).pos; var currVal_1 = ɵnov(_v, 4).hostCls; var currVal_2 = ɵnov(_v, 4).autoHeightCls; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2); }); }
            function View_DataGridComponent_1(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 12, "farris-section", [["class", "f-section-grid f-section-in-managelist"], ["id", "data-grid-section"], ["sectionRef", ""]], [[2, "f-section", null], [2, "f-section-maximize", null], [2, "f-section-fill", null], [2, "f-section-accordion", null], [2, "f-state-collapse", null], [2, "f-section-custom-accordion", null]], null, null, View_FarrisSectionComponent_0, RenderType_FarrisSectionComponent)), ɵdid(1, 245760, null, 7, FarrisSectionComponent, [[2, Injector]], { mainTitle: [0, "mainTitle"], subTitle: [1, "subTitle"], showHeader: [2, "showHeader"], enableMaximize: [3, "enableMaximize"], enableAccordion: [4, "enableAccordion"], fill: [5, "fill"], expandStatus: [6, "expandStatus"], index: [7, "index"] }, null), ɵqud(335544320, 2, { headerDirective: 0 }), ɵqud(335544320, 3, { headerTitleDirective: 0 }), ɵqud(335544320, 4, { headerContentDirective: 0 }), ɵqud(335544320, 5, { headerToolbarDirective: 0 }), ɵqud(335544320, 6, { extendDirective: 0 }), ɵqud(335544320, 7, { contentDirective: 0 }), ɵqud(335544320, 8, { viewChangeDirective: 0 }), ɵdid(9, 4407296, null, 0, SectionComponentRefDirective, [Injector, FarrisSectionComponent, ElementRef, FrameContext], null, null), (_l()(), ɵeld(10, 0, null, 0, 2, "div", [["class", "f-utils-fill"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_DataGridComponent_2)), ɵdid(12, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_6 = _co.SectiondatagridsectionMainTitle; var currVal_7 = _co.SectiondatagridsectionSubTitle; var currVal_8 = false; var currVal_9 = true; var currVal_10 = "default"; var currVal_11 = true; var currVal_12 = true; var currVal_13 = _co.index; _ck(_v, 1, 0, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13); _ck(_v, 9, 0); var currVal_14 = true; _ck(_v, 12, 0, currVal_14); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).baseCls; var currVal_1 = ɵnov(_v, 1).maxStatusCls; var currVal_2 = ɵnov(_v, 1).fillCls; var currVal_3 = ɵnov(_v, 1).enableAccordionCls; var currVal_4 = ɵnov(_v, 1).enableCollapseCls; var currVal_5 = ɵnov(_v, 1).enableCustomAccordionCls; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5); }); }
            function View_DataGridComponent_0(_l) { return ɵvid(0, [ɵqud(671088640, 1, { dataGridDataGrid: 0 }), (_l()(), ɵand(16777216, null, null, 1, null, View_DataGridComponent_1)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); }, null); }
            function View_DataGridComponent_Host_0(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 86, "app-datagridcomponent", [], [[8, "className", 0]], null, null, View_DataGridComponent_0, RenderType_DataGridComponent)), ɵprd(4608, null, ViewModel, DataGridComponentViewmodel, []), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(5120, null, COMMAND_HANDLERS_TOKEN, function (p0_0) { return [new ChangePage1Handler(p0_0)]; }, [CommandService]), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, GRID_SETTINGS_HTTP, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, Form, DataGridComponentViewmodelForm, []), ɵprd(4608, null, UIState, DataGridComponentViewmodelUIState, []), ɵprd(512, null, LangService, LangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(2048, null, Repository, null, [DgYjylineManagementRepository]), ɵprd(131584, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(512, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(512, null, FormControlService, FormControlService, []), ɵprd(512, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(512, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵdid(83, 4440064, null, 0, DataGridComponent, [WizardService, KeybindingService, LangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FocusInvalidService, CommonUtils, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "data-grid-component", []), ɵprd(256, null, NAMESPACE, "", []), ɵprd(256, null, EXCEPTION_HANDLER, null, [])], function (_ck, _v) { _ck(_v, 83, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 83).cls; _ck(_v, 0, 0, currVal_0); }); }
            var DataGridComponentNgFactory = ɵccf("app-datagridcomponent", DataGridComponent, View_DataGridComponent_Host_0, {}, {}, []);

            /**
             * @fileoverview This file was generated by the Angular template compiler. Do not edit.
             *
             * @suppress {suspiciousCode,uselessCode,missingProperties,missingOverride,checkTypes}
             * tslint:disable
             */ 
            var styles_RootComponent = [styles];
            var RenderType_RootComponent = ɵcrt({ encapsulation: 0, styles: styles_RootComponent, data: {} });
            function View_RootComponent_3(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-querysolution", [["farris-querysolution-event-bind", ""], ["id", "query-scheme-1"]], [[8, "className", 0]], [[null, "queryEmitter"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("queryEmitter" === en)) {
                    var pd_0 = (ɵnov(_v, 5).onQuery() !== false);
                    ad = (pd_0 && ad);
                } if (("queryEmitter" === en)) {
                    var pd_1 = (_co.viewModel.Filter1($event) !== false);
                    ad = (pd_1 && ad);
                } return ad; }, View_QuerySolutionComponent_0, RenderType_QuerySolutionComponent)), ɵprd(512, null, ConvertorService, ConvertorService, []), ɵprd(512, null, ɵa$2, ɵa$2, [HttpClient]), ɵprd(512, null, ɵb$2, ɵb$2, []), ɵdid(4, 770048, null, 0, QuerySolutionComponent, [NotifyService, ComponentFactoryResolver, Injector, BsModalService, ConvertorService, SolutionService, ɵa$2, ɵb$2, LocaleService], { fieldConfigs: [0, "fieldConfigs"], presetQuerySolutionName: [1, "presetQuerySolutionName"], presetFieldConfigs: [2, "presetFieldConfigs"], isDisabled: [3, "isDisabled"], formId: [4, "formId"], isFold: [5, "isFold"], isControlInline: [6, "isControlInline"], showCompleteLabel: [7, "showCompleteLabel"], enableInitQuery: [8, "enableInitQuery"], enableHistory: [9, "enableHistory"] }, { queryEmitter: "queryEmitter" }), ɵdid(5, 16384, null, 0, FarrisQuerySolutionEventBindDirective, [Injector, QuerySolutionComponent, FrameContext], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_1 = _co.fieldConfigsqueryscheme1; var currVal_2 = _co.QuerySolutionqueryscheme1; var currVal_3 = _co.presetFieldConfigsqueryscheme1; var currVal_4 = false; var currVal_5 = "DgYjylineManagementFromZ"; var currVal_6 = !true; var currVal_7 = true; var currVal_8 = false; var currVal_9 = false; var currVal_10 = false; _ck(_v, 4, 0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 4).cls; _ck(_v, 0, 0, currVal_0); }); }
            function View_RootComponent_2(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "farris-section", [["class", "f-section-scheme f-section-in-managelist"], ["id", "query-scheme-section"], ["sectionRef", ""]], [[2, "f-section", null], [2, "f-section-maximize", null], [2, "f-section-fill", null], [2, "f-section-accordion", null], [2, "f-state-collapse", null], [2, "f-section-custom-accordion", null]], null, null, View_FarrisSectionComponent_0, RenderType_FarrisSectionComponent)), ɵdid(1, 245760, null, 7, FarrisSectionComponent, [[2, Injector]], { mainTitle: [0, "mainTitle"], subTitle: [1, "subTitle"], showHeader: [2, "showHeader"], enableMaximize: [3, "enableMaximize"], enableAccordion: [4, "enableAccordion"], fill: [5, "fill"], expandStatus: [6, "expandStatus"], index: [7, "index"] }, null), ɵqud(335544320, 1, { headerDirective: 0 }), ɵqud(335544320, 2, { headerTitleDirective: 0 }), ɵqud(335544320, 3, { headerContentDirective: 0 }), ɵqud(335544320, 4, { headerToolbarDirective: 0 }), ɵqud(335544320, 5, { extendDirective: 0 }), ɵqud(335544320, 6, { contentDirective: 0 }), ɵqud(335544320, 7, { viewChangeDirective: 0 }), ɵdid(9, 4407296, null, 0, SectionComponentRefDirective, [Injector, FarrisSectionComponent, ElementRef, FrameContext], null, null), (_l()(), ɵand(16777216, null, 0, 1, null, View_RootComponent_3)), ɵdid(11, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_6 = _co.SectionqueryschemesectionMainTitle; var currVal_7 = _co.SectionqueryschemesectionSubTitle; var currVal_8 = false; var currVal_9 = false; var currVal_10 = "default"; var currVal_11 = false; var currVal_12 = true; var currVal_13 = _co.index; _ck(_v, 1, 0, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13); _ck(_v, 9, 0); var currVal_14 = true; _ck(_v, 11, 0, currVal_14); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).baseCls; var currVal_1 = ɵnov(_v, 1).maxStatusCls; var currVal_2 = ɵnov(_v, 1).fillCls; var currVal_3 = ɵnov(_v, 1).enableAccordionCls; var currVal_4 = ɵnov(_v, 1).enableCollapseCls; var currVal_5 = ɵnov(_v, 1).enableCustomAccordionCls; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5); }); }
            function View_RootComponent_6(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "div", [["class", "f-title"], ["id", "header-title-container"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 1, "span", [["class", "f-title-icon f-text-orna-manage"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 0, "i", [["class", "f-icon f-icon-page-title-administer"]], null, null, null, null, null)), (_l()(), ɵeld(3, 0, null, null, 2, "h4", [["class", "f-title-text"]], null, null, null, null, null)), (_l()(), ɵted(4, null, ["", ""])), ɵppd(5, 3)], null, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 4, 0, _ck(_v, 5, 0, ɵnov(_v.parent.parent.parent.parent, 0), "title", _co.lang, "\u4EA7\u7EBF\u7BA1\u7406\u9875\u9762")); _ck(_v, 4, 0, currVal_0); }); }
            function View_RootComponent_7(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "f-response-toolbar", [["class", "col-7 f-toolbar"], ["id", "page-header-toolbar"]], [[2, "f-response-toolbar", null], [2, "position-relative", null]], [[null, "rtClickEvent"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("rtClickEvent" === en)) {
                    var pd_0 = (_co.pageHeaderToolbarClickHandler($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_ResponseToolbarComponent_0, RenderType_ResponseToolbarComponent)), ɵdid(1, 13090816, [["responsebar", 4]], 0, ResponseToolbarComponent, [ElementRef, Renderer2, ChangeDetectorRef, LocaleService], { datas: [0, "datas"], btnState: [1, "btnState"], btnVisible: [2, "btnVisible"], buttonSize: [3, "buttonSize"], popDirection: [4, "popDirection"] }, { rtClickEvent: "rtClickEvent" })], function (_ck, _v) { var _co = _v.component; var currVal_2 = _co.pageHeaderToolbarToolbarItems; var currVal_3 = _co.pageHeaderToolbarToolbarItemsStates; var currVal_4 = _co.pageHeaderToolbarToolbarItemsVisibleStates; var currVal_5 = "default"; var currVal_6 = "default"; _ck(_v, 1, 0, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).frtCls; var currVal_1 = ɵnov(_v, 1).prCls; _ck(_v, 0, 0, currVal_0, currVal_1); }); }
            function View_RootComponent_5(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 4, "div", [["class", "f-page-header-base"], ["id", "header-nav"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_6)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_7)), ɵdid(4, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); var currVal_1 = true; _ck(_v, 4, 0, currVal_1); }, null); }
            function View_RootComponent_4(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 2, "div", [["class", "f-page-header"], ["id", "page-header"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_5)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); }, null); }
            function View_RootComponent_8(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 87, "div", [["class", "f-page-main"], ["id", "page-main"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 86, "app-datagridcomponent", [], [[8, "className", 0]], null, null, View_DataGridComponent_0, RenderType_DataGridComponent)), ɵprd(4608, null, ViewModel, DataGridComponentViewmodel, []), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(5120, null, COMMAND_HANDLERS_TOKEN, function (p0_0) { return [new ChangePage1Handler(p0_0)]; }, [CommandService]), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, GRID_SETTINGS_HTTP, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, Form, DataGridComponentViewmodelForm, []), ɵprd(4608, null, UIState, DataGridComponentViewmodelUIState, []), ɵprd(512, null, LangService, LangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(2048, null, Repository, null, [DgYjylineManagementRepository]), ɵprd(131584, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(512, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(512, null, FormControlService, FormControlService, []), ɵprd(512, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(512, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵdid(84, 4440064, null, 0, DataGridComponent, [WizardService, KeybindingService, LangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FocusInvalidService, CommonUtils, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "data-grid-component", []), ɵprd(256, null, NAMESPACE, "", []), ɵprd(256, null, EXCEPTION_HANDLER, null, [])], function (_ck, _v) { _ck(_v, 84, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 84).cls; _ck(_v, 1, 0, currVal_0); }); }
            function View_RootComponent_1(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 9, "div", [["class", "f-page f-page-is-managelist f-page-has-scheme"], ["id", "root-layout"]], [[2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "submit"], [null, "reset"]], function (_v, en, $event) { var ad = true; if (("submit" === en)) {
                    var pd_0 = (ɵnov(_v, 1).onSubmit($event) !== false);
                    ad = (pd_0 && ad);
                } if (("reset" === en)) {
                    var pd_1 = (ɵnov(_v, 1).onReset() !== false);
                    ad = (pd_1 && ad);
                } return ad; }, null, null)), ɵdid(1, 540672, null, 0, FormGroupDirective, [[8, null], [8, null]], { form: [0, "form"] }, null), ɵprd(2048, null, ControlContainer, null, [FormGroupDirective]), ɵdid(3, 16384, null, 0, NgControlStatusGroup, [[4, ControlContainer]], null, null), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_2)), ɵdid(5, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_4)), ɵdid(7, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_8)), ɵdid(9, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_7 = _co.viewModel.form; _ck(_v, 1, 0, currVal_7); var currVal_8 = true; _ck(_v, 5, 0, currVal_8); var currVal_9 = true; _ck(_v, 7, 0, currVal_9); var currVal_10 = true; _ck(_v, 9, 0, currVal_10); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 3).ngClassUntouched; var currVal_1 = ɵnov(_v, 3).ngClassTouched; var currVal_2 = ɵnov(_v, 3).ngClassPristine; var currVal_3 = ɵnov(_v, 3).ngClassDirty; var currVal_4 = ɵnov(_v, 3).ngClassValid; var currVal_5 = ɵnov(_v, 3).ngClassInvalid; var currVal_6 = ɵnov(_v, 3).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }); }
            function View_RootComponent_0(_l) { return ɵvid(0, [ɵpid(0, LangPipe, [TranslateService, HttpClient]), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_1)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); }, null); }
            function View_RootComponent_Host_0(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 124, "app-rootcomponent", [], [[8, "className", 0]], null, null, View_RootComponent_0, RenderType_RootComponent)), ɵprd(135680, null, DgYjylineManagementRepository, DgYjylineManagementRepository, [Injector]), ɵprd(6144, null, Repository, null, [DgYjylineManagementRepository]), ɵprd(135680, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, ViewModel, RootViewmodel, []), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(135680, null, AppContext, AppContext, [[2, Injector], [2, AppContextManager], [3, AppContext]]), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, DgYjylineManagementFromZFrmControllerService, DgYjylineManagementFromZFrmControllerService, [CommandService, FrameContext, BeActionService, FormMessageService]), ɵprd(5120, null, COMMAND_HANDLERS_TOKEN, function (p0_0, p0_1, p1_0, p1_1, p2_0, p2_1, p3_0, p3_1, p4_0, p4_1, p4_2, p5_0, p5_1, p5_2, p6_0, p6_1, p7_0, p7_1, p8_0, p8_1, p9_0, p10_0, p11_0, p12_0, p12_1, p12_2, p14_0) { return [new Load1Handler(p0_0, p0_1), new Search1Handler(p1_0, p1_1), new RemoveRows1Handler(p2_0, p2_1), new Add1Handler(p3_0, p3_1), new View1Handler(p4_0, p4_1, p4_2), new Edit1Handler(p5_0, p5_1, p5_2), new Remove1Handler(p6_0, p6_1), new Filter1Handler(p7_0, p7_1), new rootviewmodelRemoveRows1Handler(p8_0, p8_1), new rootviewmodelopenDialog1Handler(p9_0), new rootviewmodelopenDialog2Handler(p10_0), new rootviewmodelselectOpenTk1Handler(p11_0), new rootviewmodelbeforeDelete1Handler(p12_0, p12_1, p12_2), new method1Handler(), new rootviewmodelzdyDeletDate1Handler(p14_0)]; }, [ChangeItemService, ListDataService, ListDataService, FilterService, DataGridService, ListDataService, NavigationMiddlewareService, NavigationService, NavigationMiddlewareService, DataCheckService, NavigationService, NavigationMiddlewareService, DataCheckService, NavigationService, DataGridService, ListDataService, ChangeItemService, ListDataService, DataGridService, ListDataService, DialogService, DialogService, DgYjylineManagementFromZFrmControllerService, DataGridService, ListDataService, DgYjylineManagementFromZFrmControllerService, DgYjylineManagementFromZFrmControllerService]), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(4608, null, FormControlService, FormControlService, []), ɵprd(4608, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(4608, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, WFSubmiteService, WFSubmiteService, [Injector, ComponentFactoryResolver, BsModalService, [2, I18nService$1]]), ɵprd(4608, null, WFFlowchartService, WFFlowchartService, [MessagerService, Injector, ComponentFactoryResolver, BsModalService]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, CloudprintService, CloudprintService, [ɵa$1, ComponentFactoryResolver, ɵb$1, ɵc$1, Injector, ApplicationRef, NotifyService, AppService, [2, ɵl], BsModalService]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, FrameworkSessionService, FrameworkSessionService, [[2, SessionService]]), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, ComponentManagerService, ComponentManagerService, []), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(5120, null, RESOLVER_TOKEN, function (p0_0) { return [new EntityDependencyResolver(p0_0), new StateDependencyResolver(), new CommentDependencyResolver()]; }, [Repository]), ɵprd(4608, null, ResolverRegistry, ResolverRegistry, [Injector, [2, RESOLVER_TOKEN]]), ɵprd(4608, null, ResolveService, ResolveService, [Injector, ResolverRegistry]), ɵprd(4608, null, ExpressionExecutor, ExpressionExecutor, []), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, Form, RootViewmodelForm, []), ɵprd(4608, null, UIState, RootViewmodelUIState, []), ɵprd(4608, null, UriService, UriService, [BE_SERVER_URI_TOKEN]), ɵprd(4608, null, DgYjylineManagementProxy, DgYjylineManagementProxy, [HttpClient, UriService]), ɵprd(4608, null, Declaration, EventDeclaration, []), ɵprd(6144, null, TranslateToken, null, [LangService]), ɵprd(4608, null, ExpressionResult, ExpressionResult, [Injector]), ɵprd(5120, null, LISTENER_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p0_4, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2, p3_3, p4_0, p4_1, p4_2, p4_3) { return [new UIStateChangeListener(p0_0, p0_1, p0_2, p0_3, p0_4), new RepositoryChangeListener(p1_0, p1_1, p1_2), new BindingDataChangeListener(p2_0, p2_1, p2_2), new StateMachineChangeListener(p3_0, p3_1, p3_2, p3_3), new ExpressionResultChangeListener(p4_0, p4_1, p4_2, p4_3)]; }, [Injector, UIState, NAMESPACE, FRAME_ID, BindingData, Injector, Repository, NAMESPACE, Injector, BindingData, NAMESPACE, Injector, [2, StateMachine], NAMESPACE, FRAME_ID, Injector, ExpressionResult, NAMESPACE, FRAME_ID]), ɵprd(5120, null, EFFECTOR_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2, p3_3, p4_0, p4_1, p4_2, p4_3, p5_0, p5_1, p5_2, p5_3, p5_4, p6_0, p6_1, p6_2, p6_3, p6_4, p7_0, p7_1, p7_2, p7_3, p7_4, p7_5) { return [new RepositoryEffector(p0_0, p0_1, p0_2, p0_3), new UIStateEffector(p1_0, p1_1, p1_2), new ReadonlyEffector(p2_0, p2_1, p2_2), new DependencyEffector(p3_0, p3_1, p3_2, p3_3), new RelativeEffector(p4_0, p4_1, p4_2, p4_3), new ValidateEffector(p5_0, p5_1, p5_2, p5_3, p5_4), new RequiredEffector(p6_0, p6_1, p6_2, p6_3, p6_4), new VisibleEffector(p7_0, p7_1, p7_2, p7_3, p7_4, p7_5)]; }, [Injector, Repository, NAMESPACE, BindingData, Injector, UIState, NAMESPACE, Injector, NAMESPACE, FrameContext, Injector, Repository, NAMESPACE, BindingData, Injector, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN, NAMESPACE, Injector, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN, NAMESPACE, FrameContext, Injector, Repository, NAMESPACE, FrameContext, [2, ViewRuleRegistry], Injector, NAMESPACE, FrameContext, Repository, [2, FormElementRegistry], [2, ViewRuleRegistry]]), ɵprd(4608, null, ListenerRegistry, ListenerRegistry, [[2, LISTENER_TOKEN], [2, Injector]]), ɵprd(4608, null, Listeners, Listeners, [[2, ListenerRegistry]]), ɵprd(4608, null, EffectorRegistry, EffectorRegistry, [Injector, [2, EFFECTOR_TOKEN]]), ɵprd(4608, null, EffectorFactory, EffectorFactory, [Injector, EffectorRegistry]), ɵprd(4608, null, ExpressionRegistry, ExpressionRegistry, [Injector, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, [2, TranslateToken]]), ɵprd(4608, null, ExpressionEventEmitter, ExpressionEventEmitter, [Listeners]), ɵprd(4608, null, ExpressionManager, ExpressionManager, [Injector, ResolveService, ExpressionExecutor, ExpressionRegistry, ExpressionResult, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN]), ɵprd(4608, null, ExpressionResultFactory, ExpressionResultFactory, [Injector, ExpressionRegistry, ExpressionManager, ExpressionResult]), ɵprd(5120, null, EVENT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p0_4, p0_5, p0_6, p1_0, p1_1, p1_2, p1_3, p1_4, p1_5, p1_6, p2_0, p2_1, p2_2, p2_3, p2_4, p2_5, p2_6, p3_0, p3_1, p3_2, p3_3, p3_4, p3_5, p3_6, p4_0, p4_1, p4_2, p4_3, p4_4, p4_5, p4_6, p5_0, p5_1, p5_2, p5_3, p5_4, p5_5, p5_6, p6_0, p6_1, p6_2, p6_3, p6_4, p6_5, p6_6, p7_0, p7_1, p7_2, p7_3, p7_4, p7_5, p7_6, p8_0, p8_1, p8_2, p8_3, p8_4, p8_5, p8_6, p9_0, p9_1, p9_2, p9_3, p9_4, p9_5, p9_6, p10_0, p10_1, p10_2, p10_3, p10_4, p10_5, p10_6) { return [new RepositoryAddEntityEventHandler(p0_0, p0_1, p0_2, p0_3, p0_4, p0_5, p0_6), new RepositoryRemoveEntityEventHandler(p1_0, p1_1, p1_2, p1_3, p1_4, p1_5, p1_6), new EntityValueChangedEventHandler(p2_0, p2_1, p2_2, p2_3, p2_4, p2_5, p2_6), new StateValueChangedEventHandler(p3_0, p3_1, p3_2, p3_3, p3_4, p3_5, p3_6), new RepositoryLoadEventHandler(p4_0, p4_1, p4_2, p4_3, p4_4, p4_5, p4_6), new EntityUpdateEventHandler(p5_0, p5_1, p5_2, p5_3, p5_4, p5_5, p5_6), new BindingDataAppendObjectEventHandler(p6_0, p6_1, p6_2, p6_3, p6_4, p6_5, p6_6), new BindingDataValueChangeEventHandler(p7_0, p7_1, p7_2, p7_3, p7_4, p7_5, p7_6), new BindingDataRemoveObjectEventHandler(p8_0, p8_1, p8_2, p8_3, p8_4, p8_5, p8_6), new BindingDataLoadEventHandler(p9_0, p9_1, p9_2, p9_3, p9_4, p9_5, p9_6), new BindingDataSelectionChangedEventHandler(p10_0, p10_1, p10_2, p10_3, p10_4, p10_5, p10_6)]; }, [Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult]), ɵprd(4608, null, EventHandlerRegistry, EventHandlerRegistry, [[2, EVENT_HANDLER_TOKEN]]), ɵprd(4608, null, ExpressionEngineImpl, ExpressionEngineImpl, [Injector, ExpressionRegistry, ExpressionEventEmitter, ResolverRegistry, EventHandlerRegistry, ResolveService]), ɵprd(4608, null, EXCEPTION_HANDLER, ExceptionHandler, [FormErrorService, [2, LanguageService], AppContext]), ɵprd(4608, null, BACK_END_MESSAGE_HANDLER_TOKEN, BackEndMessageHandler, [Injector, FrameContext, TranslateToken]), ɵprd(512, null, LangService, LangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(512, null, VerifyDetailService, VerifyDetailService, [ComponentFactoryResolver, Injector, ApplicationRef]), ɵprd(512, null, StateMachine, RootViewmodelStateMachine, []), ɵdid(116, 4440064, null, 0, RootComponent, [WizardService, KeybindingService, LangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FrameworkService, ApplicationParamService, VerifyDetailService, StateMachine, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "root-component", []), ɵprd(256, null, NAMESPACE, "", []), ɵprd(256, null, ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, false, []), ɵprd(256, null, PARAM_TYPE_TRANSFORM_TOKEN, false, []), ɵprd(256, null, FORM_ID, "a3d99d4c-5b16-4368-98a6-801fd0379a6c", []), ɵprd(256, null, BE_SESSION_HANDLING_STRATEGY_TOKEN, "SeparatedSession", []), ɵprd(256, null, FARRIS_FORM_COMPONENTS, ɵ0$4, []), ɵprd(256, null, CHANGE_SET_POLICY_TOKEN, "valid", [])], function (_ck, _v) { _ck(_v, 116, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 116).cls; _ck(_v, 0, 0, currVal_0); }); }
            var RootComponentNgFactory = ɵccf("app-rootcomponent", RootComponent, View_RootComponent_Host_0, {}, {}, []);

            /**
             * @fileoverview This file was generated by the Angular template compiler. Do not edit.
             *
             * @suppress {suspiciousCode,uselessCode,missingProperties,missingOverride,checkTypes}
             * tslint:disable
             */ 
            var styles$2 = [""];

            /**
             * @fileoverview This file was generated by the Angular template compiler. Do not edit.
             *
             * @suppress {suspiciousCode,uselessCode,missingProperties,missingOverride,checkTypes}
             * tslint:disable
             */ 
            var styles$3 = [""];

            /**
             * @fileoverview This file was generated by the Angular template compiler. Do not edit.
             *
             * @suppress {suspiciousCode,uselessCode,missingProperties,missingOverride,checkTypes}
             * tslint:disable
             */ 
            var styles_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent = [styles$3];
            var RenderType_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent = ɵcrt({ encapsulation: 0, styles: styles_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent, data: {} });
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_4(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_5(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "input", [["class", "form-control"], ["formControlName", "momLineCode"], ["id", "momLineCode_6bd0d227_ihes"], ["input-end-edit", ""], ["maxlength", "255"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
                    var pd_0 = (ɵnov(_v, 1)._handleInput($event.target.value) !== false);
                    ad = (pd_0 && ad);
                } if (("blur" === en)) {
                    var pd_1 = (ɵnov(_v, 1).onTouched() !== false);
                    ad = (pd_1 && ad);
                } if (("compositionstart" === en)) {
                    var pd_2 = (ɵnov(_v, 1)._compositionStart() !== false);
                    ad = (pd_2 && ad);
                } if (("compositionend" === en)) {
                    var pd_3 = (ɵnov(_v, 1)._compositionEnd($event.target.value) !== false);
                    ad = (pd_3 && ad);
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3)], function (_ck, _v) { var currVal_10 = "255"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "momLineCode"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = !_co.viewModel.stateMachine["editable"]; var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momLineCode_6bd0d227_ihes/placeHolder", _co.lang, "")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_6(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momLineCode"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momLineCode"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_3(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momLineCode_6bd0d227_ihes"]], [[8, "title", 0], [4, "width", null]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_4)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_5)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_6)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_4 = true; _ck(_v, 8, 0, currVal_4); var currVal_6 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_6); var currVal_8 = _co.viewModel.form.getCardControlErrors("momLineCode"); _ck(_v, 16, 0, currVal_8); var currVal_9 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_9); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momLineCode_6bd0d227_ihes", _co.lang, "\u4EA7\u7EBF\u7F16\u7801")), ""); var currVal_3 = "150px"; _ck(_v, 5, 0, currVal_2, currVal_3); var currVal_5 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momLineCode_6bd0d227_ihes", _co.lang, "\u4EA7\u7EBF\u7F16\u7801")); _ck(_v, 10, 0, currVal_5); var currVal_7 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_8(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_9(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "input", [["class", "form-control"], ["formControlName", "momLineName"], ["id", "momLineName_51b34e7a_2afc"], ["input-end-edit", ""], ["maxlength", "255"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
                    var pd_0 = (ɵnov(_v, 1)._handleInput($event.target.value) !== false);
                    ad = (pd_0 && ad);
                } if (("blur" === en)) {
                    var pd_1 = (ɵnov(_v, 1).onTouched() !== false);
                    ad = (pd_1 && ad);
                } if (("compositionstart" === en)) {
                    var pd_2 = (ɵnov(_v, 1)._compositionStart() !== false);
                    ad = (pd_2 && ad);
                } if (("compositionend" === en)) {
                    var pd_3 = (ɵnov(_v, 1)._compositionEnd($event.target.value) !== false);
                    ad = (pd_3 && ad);
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3)], function (_ck, _v) { var currVal_10 = "255"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "momLineName"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = !_co.viewModel.stateMachine["editable"]; var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momLineName_51b34e7a_2afc/placeHolder", _co.lang, "")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_10(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momLineName"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momLineName"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_7(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momLineName_51b34e7a_2afc"]], [[8, "title", 0], [4, "width", null]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_8)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_9)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_10)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_4 = true; _ck(_v, 8, 0, currVal_4); var currVal_6 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_6); var currVal_8 = _co.viewModel.form.getCardControlErrors("momLineName"); _ck(_v, 16, 0, currVal_8); var currVal_9 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_9); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momLineName_51b34e7a_2afc", _co.lang, "\u4EA7\u7EBF\u540D\u79F0")), ""); var currVal_3 = "150px"; _ck(_v, 5, 0, currVal_2, currVal_3); var currVal_5 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momLineName_51b34e7a_2afc", _co.lang, "\u4EA7\u7EBF\u540D\u79F0")); _ck(_v, 10, 0, currVal_5); var currVal_7 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_12(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_13(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 15, "farris-combo-lookup", [["comboLookupRef", ""], ["formControlName", "momWorkCenterName_MomWorkCenterName_MomWorkCenterName"], ["id", "momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m"], ["input-end-edit", ""]], [[2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], null, null, View_ComboLookupComponent_0, RenderType_ComboLookupComponent)), ɵprd(4608, null, LookupUtils, LookupUtils, [CommonUtils, RuntimeStateService, NgZone]), ɵprd(512, null, ComboService, ComboService, [HttpClient, LoadingService, Injector]), ɵdid(3, 4440064, null, 0, ComboLookupComponent, [ElementRef, ChangeDetectorRef, DOCUMENT, Renderer2, ComboService, Injector], { disabled: [0, "disabled"], readonly: [1, "readonly"], editable: [2, "editable"], placeholder: [3, "placeholder"], autoWidth: [4, "autoWidth"], enableClear: [5, "enableClear"], mapFields: [6, "mapFields"], nosearch: [7, "nosearch"], context: [8, "context"], idField: [9, "idField"], valueField: [10, "valueField"], textField: [11, "textField"], multiSelect: [12, "multiSelect"], uri: [13, "uri"], treeToList: [14, "treeToList"], navTreeToList: [15, "navTreeToList"], showHeader: [16, "showHeader"], displayType: [17, "displayType"], loadTreeDataType: [18, "loadTreeDataType"], enableFullTree: [19, "enableFullTree"] }, null), ɵppd(4, 3), ɵpod(5, { "id": 0, "momWorkCenterName": 1 }), ɵpod(6, { "enableExtendLoadMethod": 0 }), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [ComboLookupComponent]), ɵdid(8, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"], isDisabled: [1, "isDisabled"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(10, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(11, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(12, 4407296, null, 0, ComboLookupComponentRefDirective, [Injector, ComboLookupComponent, ElementRef, FrameContext], null, null), ɵdid(13, 81920, null, 0, ComboLookupDataMappingDirective, [[2, ViewModel], [6, ComboLookupComponent]], { mapfields: [0, "mapfields"] }, null), ɵpod(14, { "id": 0, "momWorkCenterName": 1 }), ɵdid(15, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_7 = false; var currVal_8 = !_co.viewModel.stateMachine["editable"]; var currVal_9 = false; var currVal_10 = ɵinlineInterpolate(1, "", ɵunv(_v, 3, 3, _ck(_v, 4, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/placeHolder", _co.lang, "")), ""); var currVal_11 = true; var currVal_12 = true; var currVal_13 = _ck(_v, 5, 0, "momWorkCenterName.momWorkCenterName", "momWorkCenterName.momWorkCenterName_MomWorkCenterName"); var currVal_14 = false; var currVal_15 = _ck(_v, 6, 0, true); var currVal_16 = "id"; var currVal_17 = "momWorkCenterName"; var currVal_18 = "momWorkCenterName"; var currVal_19 = false; var currVal_20 = "DgYjylineManagement.momWorkCenterName_MomWorkCenterName_MomWorkCenterName"; var currVal_21 = false; var currVal_22 = false; var currVal_23 = true; var currVal_24 = "LOOKUPLIST"; var currVal_25 = "default"; var currVal_26 = false; _ck(_v, 3, 1, [currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21, currVal_22, currVal_23, currVal_24, currVal_25, currVal_26]); var currVal_27 = "momWorkCenterName_MomWorkCenterName_MomWorkCenterName"; var currVal_28 = false; _ck(_v, 8, 0, currVal_27, currVal_28); _ck(_v, 11, 0); _ck(_v, 12, 0); var currVal_29 = _ck(_v, 14, 0, "momWorkCenterName.momWorkCenterName", "momWorkCenterName.momWorkCenterName_MomWorkCenterName"); _ck(_v, 13, 0, currVal_29); var currVal_30 = (0 - 1); _ck(_v, 15, 0, currVal_30); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 10).ngClassUntouched; var currVal_1 = ɵnov(_v, 10).ngClassTouched; var currVal_2 = ɵnov(_v, 10).ngClassPristine; var currVal_3 = ɵnov(_v, 10).ngClassDirty; var currVal_4 = ɵnov(_v, 10).ngClassValid; var currVal_5 = ɵnov(_v, 10).ngClassInvalid; var currVal_6 = ɵnov(_v, 10).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_14(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momWorkCenterName_MomWorkCenterName_MomWorkCenterName"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momWorkCenterName_MomWorkCenterName_MomWorkCenterName"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_11(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m"]], [[8, "title", 0], [4, "width", null]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_12)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_13)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_14)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_4 = true; _ck(_v, 8, 0, currVal_4); var currVal_6 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_6); var currVal_8 = _co.viewModel.form.getCardControlErrors("momWorkCenterName_MomWorkCenterName_MomWorkCenterName"); _ck(_v, 16, 0, currVal_8); var currVal_9 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_9); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m", _co.lang, "\u5DE5\u4F5C\u4E2D\u5FC3\u540D\u79F0")), ""); var currVal_3 = "150px"; _ck(_v, 5, 0, currVal_2, currVal_3); var currVal_5 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m", _co.lang, "\u5DE5\u4F5C\u4E2D\u5FC3\u540D\u79F0")); _ck(_v, 10, 0, currVal_5); var currVal_7 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_16(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_17(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "farris-combo-list", [["comboListRef", ""], ["formControlName", "momProductionType"], ["id", "momProductionType_ac9bd51a_wah9"], ["input-end-edit", ""]], [[2, "f-combo-list", null], [2, "f-combo-list--tag", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "keydown"], [null, "keydown.esc"]], function (_v, en, $event) { var ad = true; if (("keydown" === en)) {
                    var pd_0 = (ɵnov(_v, 2).registerKeyboardEvent($event) !== false);
                    ad = (pd_0 && ad);
                } if (("keydown.esc" === en)) {
                    var pd_1 = (ɵnov(_v, 2).escHandlerEvent($event) !== false);
                    ad = (pd_1 && ad);
                } return ad; }, View_ComboListComponent_0, RenderType_ComboListComponent)), ɵprd(512, null, ComboService, ComboService, [HttpClient, LoadingService, Injector]), ɵdid(2, 4964352, null, 0, ComboListComponent, [ElementRef, ChangeDetectorRef, DOCUMENT, Renderer2, ComboService, Injector], { disabled: [0, "disabled"], readonly: [1, "readonly"], editable: [2, "editable"], placeholder: [3, "placeholder"], autoWidth: [4, "autoWidth"], enableClear: [5, "enableClear"], nosearch: [6, "nosearch"], data: [7, "data"], idField: [8, "idField"], valueField: [9, "valueField"], textField: [10, "textField"], multiSelect: [11, "multiSelect"], enableCancelSelected: [12, "enableCancelSelected"] }, null), ɵppd(3, 3), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [ComboListComponent]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"], isDisabled: [1, "isDisabled"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4407296, null, 0, ComboListComponentRefDirective, [Injector, ComboListComponent, ElementRef, FrameContext], null, null), ɵdid(10, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_9 = false; var currVal_10 = !_co.viewModel.stateMachine["editable"]; var currVal_11 = false; var currVal_12 = ɵinlineInterpolate(1, "", ɵunv(_v, 2, 3, _ck(_v, 3, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionType_ac9bd51a_wah9/placeHolder", _co.lang, "")), ""); var currVal_13 = true; var currVal_14 = false; var currVal_15 = false; var currVal_16 = _co.momProductionType_ac9bd51a_wah9EnumData; var currVal_17 = "value"; var currVal_18 = "value"; var currVal_19 = "name"; var currVal_20 = false; var currVal_21 = false; _ck(_v, 2, 1, [currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21]); var currVal_22 = "momProductionType"; var currVal_23 = false; _ck(_v, 5, 0, currVal_22, currVal_23); _ck(_v, 8, 0); _ck(_v, 9, 0); var currVal_24 = (0 - 1); _ck(_v, 10, 0, currVal_24); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 2).cls; var currVal_1 = ɵnov(_v, 2).clsTag; var currVal_2 = ɵnov(_v, 7).ngClassUntouched; var currVal_3 = ɵnov(_v, 7).ngClassTouched; var currVal_4 = ɵnov(_v, 7).ngClassPristine; var currVal_5 = ɵnov(_v, 7).ngClassDirty; var currVal_6 = ɵnov(_v, 7).ngClassValid; var currVal_7 = ɵnov(_v, 7).ngClassInvalid; var currVal_8 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_18(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momProductionType"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"], data: [3, "data"], textField: [4, "textField"], valueField: [5, "valueField"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "enum"; var currVal_11 = _co.momProductionType_ac9bd51a_wah9EnumData; var currVal_12 = "name"; var currVal_13 = "value"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13); var currVal_14 = "momProductionType"; _ck(_v, 3, 0, currVal_14); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_15(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momProductionType_ac9bd51a_wah9"]], [[8, "title", 0], [4, "width", null]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_16)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_17)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_18)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_4 = true; _ck(_v, 8, 0, currVal_4); var currVal_6 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_6); var currVal_8 = _co.viewModel.form.getCardControlErrors("momProductionType"); _ck(_v, 16, 0, currVal_8); var currVal_9 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_9); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momProductionType_ac9bd51a_wah9", _co.lang, "\u751F\u4EA7\u7C7B\u578B")), ""); var currVal_3 = "150px"; _ck(_v, 5, 0, currVal_2, currVal_3); var currVal_5 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momProductionType_ac9bd51a_wah9", _co.lang, "\u751F\u4EA7\u7C7B\u578B")); _ck(_v, 10, 0, currVal_5); var currVal_7 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_20(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_21(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "farris-combo-list", [["comboListRef", ""], ["formControlName", "momLineMethod"], ["id", "momLineMethod_8a1b0be4_srxe"], ["input-end-edit", ""]], [[2, "f-combo-list", null], [2, "f-combo-list--tag", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "keydown"], [null, "keydown.esc"]], function (_v, en, $event) { var ad = true; if (("keydown" === en)) {
                    var pd_0 = (ɵnov(_v, 2).registerKeyboardEvent($event) !== false);
                    ad = (pd_0 && ad);
                } if (("keydown.esc" === en)) {
                    var pd_1 = (ɵnov(_v, 2).escHandlerEvent($event) !== false);
                    ad = (pd_1 && ad);
                } return ad; }, View_ComboListComponent_0, RenderType_ComboListComponent)), ɵprd(512, null, ComboService, ComboService, [HttpClient, LoadingService, Injector]), ɵdid(2, 4964352, null, 0, ComboListComponent, [ElementRef, ChangeDetectorRef, DOCUMENT, Renderer2, ComboService, Injector], { disabled: [0, "disabled"], readonly: [1, "readonly"], editable: [2, "editable"], placeholder: [3, "placeholder"], autoWidth: [4, "autoWidth"], enableClear: [5, "enableClear"], nosearch: [6, "nosearch"], data: [7, "data"], idField: [8, "idField"], valueField: [9, "valueField"], textField: [10, "textField"], multiSelect: [11, "multiSelect"], enableCancelSelected: [12, "enableCancelSelected"] }, null), ɵppd(3, 3), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [ComboListComponent]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"], isDisabled: [1, "isDisabled"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4407296, null, 0, ComboListComponentRefDirective, [Injector, ComboListComponent, ElementRef, FrameContext], null, null), ɵdid(10, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_9 = false; var currVal_10 = !_co.viewModel.stateMachine["editable"]; var currVal_11 = false; var currVal_12 = ɵinlineInterpolate(1, "", ɵunv(_v, 2, 3, _ck(_v, 3, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineMethod_8a1b0be4_srxe/placeHolder", _co.lang, "")), ""); var currVal_13 = true; var currVal_14 = false; var currVal_15 = false; var currVal_16 = _co.momLineMethod_8a1b0be4_srxeEnumData; var currVal_17 = "value"; var currVal_18 = "value"; var currVal_19 = "name"; var currVal_20 = false; var currVal_21 = false; _ck(_v, 2, 1, [currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21]); var currVal_22 = "momLineMethod"; var currVal_23 = false; _ck(_v, 5, 0, currVal_22, currVal_23); _ck(_v, 8, 0); _ck(_v, 9, 0); var currVal_24 = (0 - 1); _ck(_v, 10, 0, currVal_24); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 2).cls; var currVal_1 = ɵnov(_v, 2).clsTag; var currVal_2 = ɵnov(_v, 7).ngClassUntouched; var currVal_3 = ɵnov(_v, 7).ngClassTouched; var currVal_4 = ɵnov(_v, 7).ngClassPristine; var currVal_5 = ɵnov(_v, 7).ngClassDirty; var currVal_6 = ɵnov(_v, 7).ngClassValid; var currVal_7 = ɵnov(_v, 7).ngClassInvalid; var currVal_8 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_22(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momLineMethod"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"], data: [3, "data"], textField: [4, "textField"], valueField: [5, "valueField"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "enum"; var currVal_11 = _co.momLineMethod_8a1b0be4_srxeEnumData; var currVal_12 = "name"; var currVal_13 = "value"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13); var currVal_14 = "momLineMethod"; _ck(_v, 3, 0, currVal_14); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_19(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momLineMethod_8a1b0be4_srxe"]], [[8, "title", 0], [4, "width", null]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_20)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_21)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_22)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_4 = true; _ck(_v, 8, 0, currVal_4); var currVal_6 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_6); var currVal_8 = _co.viewModel.form.getCardControlErrors("momLineMethod"); _ck(_v, 16, 0, currVal_8); var currVal_9 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_9); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momLineMethod_8a1b0be4_srxe", _co.lang, "\u4EA7\u7EBF\u65B9\u5F0F")), ""); var currVal_3 = "150px"; _ck(_v, 5, 0, currVal_2, currVal_3); var currVal_5 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momLineMethod_8a1b0be4_srxe", _co.lang, "\u4EA7\u7EBF\u65B9\u5F0F")); _ck(_v, 10, 0, currVal_5); var currVal_7 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_24(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_25(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "farris-combo-list", [["comboListRef", ""], ["formControlName", "momLineType"], ["id", "momLineType_da218704_bniv"], ["input-end-edit", ""]], [[2, "f-combo-list", null], [2, "f-combo-list--tag", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "keydown"], [null, "keydown.esc"]], function (_v, en, $event) { var ad = true; if (("keydown" === en)) {
                    var pd_0 = (ɵnov(_v, 2).registerKeyboardEvent($event) !== false);
                    ad = (pd_0 && ad);
                } if (("keydown.esc" === en)) {
                    var pd_1 = (ɵnov(_v, 2).escHandlerEvent($event) !== false);
                    ad = (pd_1 && ad);
                } return ad; }, View_ComboListComponent_0, RenderType_ComboListComponent)), ɵprd(512, null, ComboService, ComboService, [HttpClient, LoadingService, Injector]), ɵdid(2, 4964352, null, 0, ComboListComponent, [ElementRef, ChangeDetectorRef, DOCUMENT, Renderer2, ComboService, Injector], { disabled: [0, "disabled"], readonly: [1, "readonly"], editable: [2, "editable"], placeholder: [3, "placeholder"], autoWidth: [4, "autoWidth"], enableClear: [5, "enableClear"], nosearch: [6, "nosearch"], data: [7, "data"], idField: [8, "idField"], valueField: [9, "valueField"], textField: [10, "textField"], multiSelect: [11, "multiSelect"], enableCancelSelected: [12, "enableCancelSelected"] }, null), ɵppd(3, 3), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [ComboListComponent]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"], isDisabled: [1, "isDisabled"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4407296, null, 0, ComboListComponentRefDirective, [Injector, ComboListComponent, ElementRef, FrameContext], null, null), ɵdid(10, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_9 = false; var currVal_10 = !_co.viewModel.stateMachine["editable"]; var currVal_11 = false; var currVal_12 = ɵinlineInterpolate(1, "", ɵunv(_v, 2, 3, _ck(_v, 3, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/placeHolder", _co.lang, "")), ""); var currVal_13 = true; var currVal_14 = true; var currVal_15 = false; var currVal_16 = _co.momLineType_da218704_bnivEnumData; var currVal_17 = "value"; var currVal_18 = "value"; var currVal_19 = "name"; var currVal_20 = false; var currVal_21 = false; _ck(_v, 2, 1, [currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21]); var currVal_22 = "momLineType"; var currVal_23 = false; _ck(_v, 5, 0, currVal_22, currVal_23); _ck(_v, 8, 0); _ck(_v, 9, 0); var currVal_24 = (0 - 1); _ck(_v, 10, 0, currVal_24); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 2).cls; var currVal_1 = ɵnov(_v, 2).clsTag; var currVal_2 = ɵnov(_v, 7).ngClassUntouched; var currVal_3 = ɵnov(_v, 7).ngClassTouched; var currVal_4 = ɵnov(_v, 7).ngClassPristine; var currVal_5 = ɵnov(_v, 7).ngClassDirty; var currVal_6 = ɵnov(_v, 7).ngClassValid; var currVal_7 = ɵnov(_v, 7).ngClassInvalid; var currVal_8 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_26(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momLineType"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"], data: [3, "data"], textField: [4, "textField"], valueField: [5, "valueField"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "enum"; var currVal_11 = _co.momLineType_da218704_bnivEnumData; var currVal_12 = "name"; var currVal_13 = "value"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13); var currVal_14 = "momLineType"; _ck(_v, 3, 0, currVal_14); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_23(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momLineType_da218704_bniv"]], [[8, "title", 0], [4, "width", null]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_24)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_25)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_26)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_4 = false; _ck(_v, 8, 0, currVal_4); var currVal_6 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_6); var currVal_8 = _co.viewModel.form.getCardControlErrors("momLineType"); _ck(_v, 16, 0, currVal_8); var currVal_9 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_9); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momLineType_da218704_bniv", _co.lang, "\u4EA7\u7EBF\u7C7B\u578B")), ""); var currVal_3 = "150px"; _ck(_v, 5, 0, currVal_2, currVal_3); var currVal_5 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momLineType_da218704_bniv", _co.lang, "\u4EA7\u7EBF\u7C7B\u578B")); _ck(_v, 10, 0, currVal_5); var currVal_7 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_28(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_29(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "farris-combo-list", [["comboListRef", ""], ["formControlName", "momFeature"], ["id", "momFeature_7d19d85e_0ib6"], ["input-end-edit", ""]], [[2, "f-combo-list", null], [2, "f-combo-list--tag", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "keydown"], [null, "keydown.esc"]], function (_v, en, $event) { var ad = true; if (("keydown" === en)) {
                    var pd_0 = (ɵnov(_v, 2).registerKeyboardEvent($event) !== false);
                    ad = (pd_0 && ad);
                } if (("keydown.esc" === en)) {
                    var pd_1 = (ɵnov(_v, 2).escHandlerEvent($event) !== false);
                    ad = (pd_1 && ad);
                } return ad; }, View_ComboListComponent_0, RenderType_ComboListComponent)), ɵprd(512, null, ComboService, ComboService, [HttpClient, LoadingService, Injector]), ɵdid(2, 4964352, null, 0, ComboListComponent, [ElementRef, ChangeDetectorRef, DOCUMENT, Renderer2, ComboService, Injector], { disabled: [0, "disabled"], readonly: [1, "readonly"], editable: [2, "editable"], placeholder: [3, "placeholder"], autoWidth: [4, "autoWidth"], enableClear: [5, "enableClear"], nosearch: [6, "nosearch"], data: [7, "data"], idField: [8, "idField"], valueField: [9, "valueField"], textField: [10, "textField"], multiSelect: [11, "multiSelect"], enableCancelSelected: [12, "enableCancelSelected"] }, null), ɵppd(3, 3), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [ComboListComponent]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"], isDisabled: [1, "isDisabled"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4407296, null, 0, ComboListComponentRefDirective, [Injector, ComboListComponent, ElementRef, FrameContext], null, null), ɵdid(10, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_9 = false; var currVal_10 = !_co.viewModel.stateMachine["editable"]; var currVal_11 = false; var currVal_12 = ɵinlineInterpolate(1, "", ɵunv(_v, 2, 3, _ck(_v, 3, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/placeHolder", _co.lang, "")), ""); var currVal_13 = true; var currVal_14 = false; var currVal_15 = false; var currVal_16 = _co.momFeature_7d19d85e_0ib6EnumData; var currVal_17 = "value"; var currVal_18 = "value"; var currVal_19 = "name"; var currVal_20 = false; var currVal_21 = false; _ck(_v, 2, 1, [currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21]); var currVal_22 = "momFeature"; var currVal_23 = false; _ck(_v, 5, 0, currVal_22, currVal_23); _ck(_v, 8, 0); _ck(_v, 9, 0); var currVal_24 = (0 - 1); _ck(_v, 10, 0, currVal_24); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 2).cls; var currVal_1 = ɵnov(_v, 2).clsTag; var currVal_2 = ɵnov(_v, 7).ngClassUntouched; var currVal_3 = ɵnov(_v, 7).ngClassTouched; var currVal_4 = ɵnov(_v, 7).ngClassPristine; var currVal_5 = ɵnov(_v, 7).ngClassDirty; var currVal_6 = ɵnov(_v, 7).ngClassValid; var currVal_7 = ɵnov(_v, 7).ngClassInvalid; var currVal_8 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_30(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momFeature"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"], data: [3, "data"], textField: [4, "textField"], valueField: [5, "valueField"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "enum"; var currVal_11 = _co.momFeature_7d19d85e_0ib6EnumData; var currVal_12 = "name"; var currVal_13 = "value"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13); var currVal_14 = "momFeature"; _ck(_v, 3, 0, currVal_14); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_27(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momFeature_7d19d85e_0ib6"]], [[8, "title", 0], [4, "width", null]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_28)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_29)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_30)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_4 = true; _ck(_v, 8, 0, currVal_4); var currVal_6 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_6); var currVal_8 = _co.viewModel.form.getCardControlErrors("momFeature"); _ck(_v, 16, 0, currVal_8); var currVal_9 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_9); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momFeature_7d19d85e_0ib6", _co.lang, "\u4EA7\u7EBF\u7279\u5F81\u4FE1\u606F")), ""); var currVal_3 = "150px"; _ck(_v, 5, 0, currVal_2, currVal_3); var currVal_5 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momFeature_7d19d85e_0ib6", _co.lang, "\u4EA7\u7EBF\u7279\u5F81\u4FE1\u606F")); _ck(_v, 10, 0, currVal_5); var currVal_7 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_32(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_33(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "farris-combo-list", [["comboListRef", ""], ["formControlName", "momProductionlinebpan"], ["id", "momProductionlinebpan_cb09f20b_kvbp"], ["input-end-edit", ""]], [[2, "f-combo-list", null], [2, "f-combo-list--tag", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "keydown"], [null, "keydown.esc"]], function (_v, en, $event) { var ad = true; if (("keydown" === en)) {
                    var pd_0 = (ɵnov(_v, 2).registerKeyboardEvent($event) !== false);
                    ad = (pd_0 && ad);
                } if (("keydown.esc" === en)) {
                    var pd_1 = (ɵnov(_v, 2).escHandlerEvent($event) !== false);
                    ad = (pd_1 && ad);
                } return ad; }, View_ComboListComponent_0, RenderType_ComboListComponent)), ɵprd(512, null, ComboService, ComboService, [HttpClient, LoadingService, Injector]), ɵdid(2, 4964352, null, 0, ComboListComponent, [ElementRef, ChangeDetectorRef, DOCUMENT, Renderer2, ComboService, Injector], { disabled: [0, "disabled"], readonly: [1, "readonly"], editable: [2, "editable"], placeholder: [3, "placeholder"], autoWidth: [4, "autoWidth"], enableClear: [5, "enableClear"], nosearch: [6, "nosearch"], data: [7, "data"], idField: [8, "idField"], valueField: [9, "valueField"], textField: [10, "textField"], multiSelect: [11, "multiSelect"], enableCancelSelected: [12, "enableCancelSelected"] }, null), ɵppd(3, 3), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [ComboListComponent]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"], isDisabled: [1, "isDisabled"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4407296, null, 0, ComboListComponentRefDirective, [Injector, ComboListComponent, ElementRef, FrameContext], null, null), ɵdid(10, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_9 = false; var currVal_10 = !_co.viewModel.stateMachine["editable"]; var currVal_11 = false; var currVal_12 = ɵinlineInterpolate(1, "", ɵunv(_v, 2, 3, _ck(_v, 3, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionlinebpan_cb09f20b_kvbp/placeHolder", _co.lang, "")), ""); var currVal_13 = true; var currVal_14 = false; var currVal_15 = false; var currVal_16 = _co.momProductionlinebpan_cb09f20b_kvbpEnumData; var currVal_17 = "value"; var currVal_18 = "value"; var currVal_19 = "name"; var currVal_20 = false; var currVal_21 = false; _ck(_v, 2, 1, [currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21]); var currVal_22 = "momProductionlinebpan"; var currVal_23 = false; _ck(_v, 5, 0, currVal_22, currVal_23); _ck(_v, 8, 0); _ck(_v, 9, 0); var currVal_24 = (0 - 1); _ck(_v, 10, 0, currVal_24); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 2).cls; var currVal_1 = ɵnov(_v, 2).clsTag; var currVal_2 = ɵnov(_v, 7).ngClassUntouched; var currVal_3 = ɵnov(_v, 7).ngClassTouched; var currVal_4 = ɵnov(_v, 7).ngClassPristine; var currVal_5 = ɵnov(_v, 7).ngClassDirty; var currVal_6 = ɵnov(_v, 7).ngClassValid; var currVal_7 = ɵnov(_v, 7).ngClassInvalid; var currVal_8 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_34(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momProductionlinebpan"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"], data: [3, "data"], textField: [4, "textField"], valueField: [5, "valueField"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "enum"; var currVal_11 = _co.momProductionlinebpan_cb09f20b_kvbpEnumData; var currVal_12 = "name"; var currVal_13 = "value"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13); var currVal_14 = "momProductionlinebpan"; _ck(_v, 3, 0, currVal_14); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_31(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momProductionlinebpan_cb09f20b_kvbp"]], [[8, "title", 0], [4, "width", null]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_32)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_33)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_34)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_4 = true; _ck(_v, 8, 0, currVal_4); var currVal_6 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_6); var currVal_8 = _co.viewModel.form.getCardControlErrors("momProductionlinebpan"); _ck(_v, 16, 0, currVal_8); var currVal_9 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_9); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momProductionlinebpan_cb09f20b_kvbp", _co.lang, "\u4EA7\u7EBF\u6240\u5C5E\u8DE8")), ""); var currVal_3 = "150px"; _ck(_v, 5, 0, currVal_2, currVal_3); var currVal_5 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momProductionlinebpan_cb09f20b_kvbp", _co.lang, "\u4EA7\u7EBF\u6240\u5C5E\u8DE8")); _ck(_v, 10, 0, currVal_5); var currVal_7 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_36(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_37(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "farris-combo-list", [["comboListRef", ""], ["formControlName", "momIsSawing"], ["id", "momIsSawing_20fd8fc7_uq8k"], ["input-end-edit", ""]], [[2, "f-combo-list", null], [2, "f-combo-list--tag", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "keydown"], [null, "keydown.esc"]], function (_v, en, $event) { var ad = true; if (("keydown" === en)) {
                    var pd_0 = (ɵnov(_v, 2).registerKeyboardEvent($event) !== false);
                    ad = (pd_0 && ad);
                } if (("keydown.esc" === en)) {
                    var pd_1 = (ɵnov(_v, 2).escHandlerEvent($event) !== false);
                    ad = (pd_1 && ad);
                } return ad; }, View_ComboListComponent_0, RenderType_ComboListComponent)), ɵprd(512, null, ComboService, ComboService, [HttpClient, LoadingService, Injector]), ɵdid(2, 4964352, null, 0, ComboListComponent, [ElementRef, ChangeDetectorRef, DOCUMENT, Renderer2, ComboService, Injector], { disabled: [0, "disabled"], readonly: [1, "readonly"], editable: [2, "editable"], placeholder: [3, "placeholder"], autoWidth: [4, "autoWidth"], enableClear: [5, "enableClear"], nosearch: [6, "nosearch"], data: [7, "data"], idField: [8, "idField"], valueField: [9, "valueField"], textField: [10, "textField"], multiSelect: [11, "multiSelect"], enableCancelSelected: [12, "enableCancelSelected"] }, null), ɵppd(3, 3), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [ComboListComponent]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"], isDisabled: [1, "isDisabled"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4407296, null, 0, ComboListComponentRefDirective, [Injector, ComboListComponent, ElementRef, FrameContext], null, null), ɵdid(10, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_9 = false; var currVal_10 = !_co.viewModel.stateMachine["editable"]; var currVal_11 = false; var currVal_12 = ɵinlineInterpolate(1, "", ɵunv(_v, 2, 3, _ck(_v, 3, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momIsSawing_20fd8fc7_uq8k/placeHolder", _co.lang, "")), ""); var currVal_13 = true; var currVal_14 = false; var currVal_15 = false; var currVal_16 = _co.momIsSawing_20fd8fc7_uq8kEnumData; var currVal_17 = "value"; var currVal_18 = "value"; var currVal_19 = "name"; var currVal_20 = false; var currVal_21 = false; _ck(_v, 2, 1, [currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21]); var currVal_22 = "momIsSawing"; var currVal_23 = false; _ck(_v, 5, 0, currVal_22, currVal_23); _ck(_v, 8, 0); _ck(_v, 9, 0); var currVal_24 = (0 - 1); _ck(_v, 10, 0, currVal_24); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 2).cls; var currVal_1 = ɵnov(_v, 2).clsTag; var currVal_2 = ɵnov(_v, 7).ngClassUntouched; var currVal_3 = ɵnov(_v, 7).ngClassTouched; var currVal_4 = ɵnov(_v, 7).ngClassPristine; var currVal_5 = ɵnov(_v, 7).ngClassDirty; var currVal_6 = ɵnov(_v, 7).ngClassValid; var currVal_7 = ɵnov(_v, 7).ngClassInvalid; var currVal_8 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_38(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momIsSawing"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"], data: [3, "data"], textField: [4, "textField"], valueField: [5, "valueField"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "enum"; var currVal_11 = _co.momIsSawing_20fd8fc7_uq8kEnumData; var currVal_12 = "name"; var currVal_13 = "value"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13); var currVal_14 = "momIsSawing"; _ck(_v, 3, 0, currVal_14); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_35(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momIsSawing_20fd8fc7_uq8k"]], [[8, "title", 0], [4, "width", null]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_36)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_37)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_38)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_4 = true; _ck(_v, 8, 0, currVal_4); var currVal_6 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_6); var currVal_8 = _co.viewModel.form.getCardControlErrors("momIsSawing"); _ck(_v, 16, 0, currVal_8); var currVal_9 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_9); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momIsSawing_20fd8fc7_uq8k", _co.lang, "\u53EF\u540C\u65F6\u952F\u5207\u4E24\u6839")), ""); var currVal_3 = "150px"; _ck(_v, 5, 0, currVal_2, currVal_3); var currVal_5 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momIsSawing_20fd8fc7_uq8k", _co.lang, "\u53EF\u540C\u65F6\u952F\u5207\u4E24\u6839")); _ck(_v, 10, 0, currVal_5); var currVal_7 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_40(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_41(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "farris-combo-list", [["comboListRef", ""], ["formControlName", "momSawingOnelength"], ["id", "momSawingOnelength_0d4d880b_lg0c"], ["input-end-edit", ""]], [[2, "f-combo-list", null], [2, "f-combo-list--tag", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "keydown"], [null, "keydown.esc"]], function (_v, en, $event) { var ad = true; if (("keydown" === en)) {
                    var pd_0 = (ɵnov(_v, 2).registerKeyboardEvent($event) !== false);
                    ad = (pd_0 && ad);
                } if (("keydown.esc" === en)) {
                    var pd_1 = (ɵnov(_v, 2).escHandlerEvent($event) !== false);
                    ad = (pd_1 && ad);
                } return ad; }, View_ComboListComponent_0, RenderType_ComboListComponent)), ɵprd(512, null, ComboService, ComboService, [HttpClient, LoadingService, Injector]), ɵdid(2, 4964352, null, 0, ComboListComponent, [ElementRef, ChangeDetectorRef, DOCUMENT, Renderer2, ComboService, Injector], { disabled: [0, "disabled"], readonly: [1, "readonly"], editable: [2, "editable"], placeholder: [3, "placeholder"], autoWidth: [4, "autoWidth"], enableClear: [5, "enableClear"], nosearch: [6, "nosearch"], data: [7, "data"], idField: [8, "idField"], valueField: [9, "valueField"], textField: [10, "textField"], multiSelect: [11, "multiSelect"], enableCancelSelected: [12, "enableCancelSelected"] }, null), ɵppd(3, 3), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [ComboListComponent]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"], isDisabled: [1, "isDisabled"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4407296, null, 0, ComboListComponentRefDirective, [Injector, ComboListComponent, ElementRef, FrameContext], null, null), ɵdid(10, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_9 = false; var currVal_10 = !_co.viewModel.stateMachine["editable"]; var currVal_11 = false; var currVal_12 = ɵinlineInterpolate(1, "", ɵunv(_v, 2, 3, _ck(_v, 3, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momSawingOnelength_0d4d880b_lg0c/placeHolder", _co.lang, "")), ""); var currVal_13 = true; var currVal_14 = false; var currVal_15 = false; var currVal_16 = _co.momSawingOnelength_0d4d880b_lg0cEnumData; var currVal_17 = "value"; var currVal_18 = "value"; var currVal_19 = "name"; var currVal_20 = false; var currVal_21 = false; _ck(_v, 2, 1, [currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21]); var currVal_22 = "momSawingOnelength"; var currVal_23 = false; _ck(_v, 5, 0, currVal_22, currVal_23); _ck(_v, 8, 0); _ck(_v, 9, 0); var currVal_24 = (0 - 1); _ck(_v, 10, 0, currVal_24); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 2).cls; var currVal_1 = ɵnov(_v, 2).clsTag; var currVal_2 = ɵnov(_v, 7).ngClassUntouched; var currVal_3 = ɵnov(_v, 7).ngClassTouched; var currVal_4 = ɵnov(_v, 7).ngClassPristine; var currVal_5 = ɵnov(_v, 7).ngClassDirty; var currVal_6 = ɵnov(_v, 7).ngClassValid; var currVal_7 = ɵnov(_v, 7).ngClassInvalid; var currVal_8 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_42(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momSawingOnelength"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"], data: [3, "data"], textField: [4, "textField"], valueField: [5, "valueField"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "enum"; var currVal_11 = _co.momSawingOnelength_0d4d880b_lg0cEnumData; var currVal_12 = "name"; var currVal_13 = "value"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13); var currVal_14 = "momSawingOnelength"; _ck(_v, 3, 0, currVal_14); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_39(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momSawingOnelength_0d4d880b_lg0c"]], [[8, "title", 0], [4, "width", null]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_40)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_41)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_42)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_4 = true; _ck(_v, 8, 0, currVal_4); var currVal_6 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_6); var currVal_8 = _co.viewModel.form.getCardControlErrors("momSawingOnelength"); _ck(_v, 16, 0, currVal_8); var currVal_9 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_9); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momSawingOnelength_0d4d880b_lg0c", _co.lang, "\u662F\u5426\u952F\u5207\u7B2C\u4E00\u6BB5\u53EF\u5141\u8BB8\u957F\u5EA6\u57280.5-1m")), ""); var currVal_3 = "250px"; _ck(_v, 5, 0, currVal_2, currVal_3); var currVal_5 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momSawingOnelength_0d4d880b_lg0c", _co.lang, "\u662F\u5426\u952F\u5207\u7B2C\u4E00\u6BB5\u53EF\u5141\u8BB8\u957F\u5EA6\u57280.5-1m")); _ck(_v, 10, 0, currVal_5); var currVal_7 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_44(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_45(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 15, "farris-combo-lookup", [["comboLookupRef", ""], ["formControlName", "momStore_MomStore_MomReservoirAreaName"], ["id", "momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph"], ["input-end-edit", ""]], [[2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], null, null, View_ComboLookupComponent_0, RenderType_ComboLookupComponent)), ɵprd(4608, null, LookupUtils, LookupUtils, [CommonUtils, RuntimeStateService, NgZone]), ɵprd(512, null, ComboService, ComboService, [HttpClient, LoadingService, Injector]), ɵdid(3, 4440064, null, 0, ComboLookupComponent, [ElementRef, ChangeDetectorRef, DOCUMENT, Renderer2, ComboService, Injector], { disabled: [0, "disabled"], readonly: [1, "readonly"], editable: [2, "editable"], placeholder: [3, "placeholder"], autoWidth: [4, "autoWidth"], enableClear: [5, "enableClear"], mapFields: [6, "mapFields"], nosearch: [7, "nosearch"], context: [8, "context"], idField: [9, "idField"], valueField: [10, "valueField"], textField: [11, "textField"], multiSelect: [12, "multiSelect"], uri: [13, "uri"], treeToList: [14, "treeToList"], navTreeToList: [15, "navTreeToList"], showHeader: [16, "showHeader"], displayType: [17, "displayType"], loadTreeDataType: [18, "loadTreeDataType"], enableFullTree: [19, "enableFullTree"] }, null), ɵppd(4, 3), ɵpod(5, { "id": 0, "momReservoirAreaName": 1 }), ɵpod(6, { "enableExtendLoadMethod": 0 }), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [ComboLookupComponent]), ɵdid(8, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"], isDisabled: [1, "isDisabled"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(10, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(11, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(12, 4407296, null, 0, ComboLookupComponentRefDirective, [Injector, ComboLookupComponent, ElementRef, FrameContext], null, null), ɵdid(13, 81920, null, 0, ComboLookupDataMappingDirective, [[2, ViewModel], [6, ComboLookupComponent]], { mapfields: [0, "mapfields"] }, null), ɵpod(14, { "id": 0, "momReservoirAreaName": 1 }), ɵdid(15, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_7 = false; var currVal_8 = !_co.viewModel.stateMachine["editable"]; var currVal_9 = true; var currVal_10 = ɵinlineInterpolate(1, "", ɵunv(_v, 3, 3, _ck(_v, 4, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/placeHolder", _co.lang, "")), ""); var currVal_11 = true; var currVal_12 = true; var currVal_13 = _ck(_v, 5, 0, "momStore.momStore", "momStore.momStore_MomReservoirAreaName"); var currVal_14 = false; var currVal_15 = _ck(_v, 6, 0, true); var currVal_16 = "id"; var currVal_17 = "id"; var currVal_18 = "momReservoirAreaName"; var currVal_19 = false; var currVal_20 = "DgYjylineManagement.momStore_MomStore_MomReservoirAreaName"; var currVal_21 = false; var currVal_22 = false; var currVal_23 = true; var currVal_24 = "LOOKUPLIST"; var currVal_25 = "default"; var currVal_26 = false; _ck(_v, 3, 1, [currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21, currVal_22, currVal_23, currVal_24, currVal_25, currVal_26]); var currVal_27 = "momStore_MomStore_MomReservoirAreaName"; var currVal_28 = false; _ck(_v, 8, 0, currVal_27, currVal_28); _ck(_v, 11, 0); _ck(_v, 12, 0); var currVal_29 = _ck(_v, 14, 0, "momStore.momStore", "momStore.momStore_MomReservoirAreaName"); _ck(_v, 13, 0, currVal_29); var currVal_30 = (0 - 1); _ck(_v, 15, 0, currVal_30); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 10).ngClassUntouched; var currVal_1 = ɵnov(_v, 10).ngClassTouched; var currVal_2 = ɵnov(_v, 10).ngClassPristine; var currVal_3 = ɵnov(_v, 10).ngClassDirty; var currVal_4 = ɵnov(_v, 10).ngClassValid; var currVal_5 = ɵnov(_v, 10).ngClassInvalid; var currVal_6 = ɵnov(_v, 10).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_46(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momStore_MomStore_MomReservoirAreaName"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momStore_MomStore_MomReservoirAreaName"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_43(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_44)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_45)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_46)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = false; _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momStore_MomStore_MomReservoirAreaName"); _ck(_v, 16, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph", _co.lang, "\u5E93\u533A\u540D\u79F0")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph", _co.lang, "\u5E93\u533A\u540D\u79F0")); _ck(_v, 10, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_6); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_48(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_49(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "farris-combo-list", [["comboListRef", ""], ["formControlName", "workshopCode"], ["id", "workshopCode_d271f54f_x8a2"], ["input-end-edit", ""]], [[2, "f-combo-list", null], [2, "f-combo-list--tag", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "keydown"], [null, "keydown.esc"]], function (_v, en, $event) { var ad = true; if (("keydown" === en)) {
                    var pd_0 = (ɵnov(_v, 2).registerKeyboardEvent($event) !== false);
                    ad = (pd_0 && ad);
                } if (("keydown.esc" === en)) {
                    var pd_1 = (ɵnov(_v, 2).escHandlerEvent($event) !== false);
                    ad = (pd_1 && ad);
                } return ad; }, View_ComboListComponent_0, RenderType_ComboListComponent)), ɵprd(512, null, ComboService, ComboService, [HttpClient, LoadingService, Injector]), ɵdid(2, 4964352, null, 0, ComboListComponent, [ElementRef, ChangeDetectorRef, DOCUMENT, Renderer2, ComboService, Injector], { disabled: [0, "disabled"], readonly: [1, "readonly"], editable: [2, "editable"], placeholder: [3, "placeholder"], autoWidth: [4, "autoWidth"], enableClear: [5, "enableClear"], nosearch: [6, "nosearch"], data: [7, "data"], idField: [8, "idField"], valueField: [9, "valueField"], textField: [10, "textField"], multiSelect: [11, "multiSelect"], enableCancelSelected: [12, "enableCancelSelected"] }, null), ɵppd(3, 3), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [ComboListComponent]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"], isDisabled: [1, "isDisabled"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4407296, null, 0, ComboListComponentRefDirective, [Injector, ComboListComponent, ElementRef, FrameContext], null, null), ɵdid(10, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_9 = false; var currVal_10 = !_co.viewModel.stateMachine["editable"]; var currVal_11 = false; var currVal_12 = ɵinlineInterpolate(1, "", ɵunv(_v, 2, 3, _ck(_v, 3, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_EnumField/workshopCode_d271f54f_x8a2/placeHolder", _co.lang, "")), ""); var currVal_13 = true; var currVal_14 = false; var currVal_15 = false; var currVal_16 = _co.workshopCode_d271f54f_x8a2EnumData; var currVal_17 = "value"; var currVal_18 = "value"; var currVal_19 = "name"; var currVal_20 = false; var currVal_21 = false; _ck(_v, 2, 1, [currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21]); var currVal_22 = "workshopCode"; var currVal_23 = false; _ck(_v, 5, 0, currVal_22, currVal_23); _ck(_v, 8, 0); _ck(_v, 9, 0); var currVal_24 = (0 - 1); _ck(_v, 10, 0, currVal_24); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 2).cls; var currVal_1 = ɵnov(_v, 2).clsTag; var currVal_2 = ɵnov(_v, 7).ngClassUntouched; var currVal_3 = ɵnov(_v, 7).ngClassTouched; var currVal_4 = ɵnov(_v, 7).ngClassPristine; var currVal_5 = ɵnov(_v, 7).ngClassDirty; var currVal_6 = ɵnov(_v, 7).ngClassValid; var currVal_7 = ɵnov(_v, 7).ngClassInvalid; var currVal_8 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_50(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "workshopCode"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"], data: [3, "data"], textField: [4, "textField"], valueField: [5, "valueField"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "enum"; var currVal_11 = _co.workshopCode_d271f54f_x8a2EnumData; var currVal_12 = "name"; var currVal_13 = "value"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13); var currVal_14 = "workshopCode"; _ck(_v, 3, 0, currVal_14); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_47(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "workshopCode_d271f54f_x8a2"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_48)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_49)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_50)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = false; _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("workshopCode"); _ck(_v, 16, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_workshopCode_d271f54f_x8a2", _co.lang, "\u8F66\u95F4\u7F16\u7801")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_7687_dgyjylinemanagementfromt_workshopCode_d271f54f_x8a2", _co.lang, "\u8F66\u95F4\u7F16\u7801")); _ck(_v, 10, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_6); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_2(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 27, "div", [["class", "f-form-layout farris-form farris-form-controls-inline"], ["id", "basic-form-layout"]], [[2, "farris-form-controls-inline", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "submit"], [null, "reset"]], function (_v, en, $event) { var ad = true; if (("submit" === en)) {
                    var pd_0 = (ɵnov(_v, 1).onSubmit($event) !== false);
                    ad = (pd_0 && ad);
                } if (("reset" === en)) {
                    var pd_1 = (ɵnov(_v, 1).onReset() !== false);
                    ad = (pd_1 && ad);
                } return ad; }, null, null)), ɵdid(1, 540672, null, 0, FormGroupDirective, [[8, null], [8, null]], { form: [0, "form"] }, null), ɵprd(2048, null, ControlContainer, null, [FormGroupDirective]), ɵdid(3, 16384, null, 0, NgControlStatusGroup, [[4, ControlContainer]], null, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_3)), ɵdid(5, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_7)), ɵdid(7, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_11)), ɵdid(9, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_15)), ɵdid(11, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_19)), ɵdid(13, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_23)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_27)), ɵdid(17, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_31)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_35)), ɵdid(21, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_39)), ɵdid(23, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_43)), ɵdid(25, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_47)), ɵdid(27, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = _co.viewModel.form; _ck(_v, 1, 0, currVal_8); var currVal_9 = true; _ck(_v, 5, 0, currVal_9); var currVal_10 = true; _ck(_v, 7, 0, currVal_10); var currVal_11 = true; _ck(_v, 9, 0, currVal_11); var currVal_12 = true; _ck(_v, 11, 0, currVal_12); var currVal_13 = true; _ck(_v, 13, 0, currVal_13); var currVal_14 = true; _ck(_v, 15, 0, currVal_14); var currVal_15 = true; _ck(_v, 17, 0, currVal_15); var currVal_16 = true; _ck(_v, 19, 0, currVal_16); var currVal_17 = true; _ck(_v, 21, 0, currVal_17); var currVal_18 = true; _ck(_v, 23, 0, currVal_18); var currVal_19 = true; _ck(_v, 25, 0, currVal_19); var currVal_20 = true; _ck(_v, 27, 0, currVal_20); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ((_co.lang === "zh-CHS") || (_co.lang === "zh-CHT")); var currVal_1 = ɵnov(_v, 3).ngClassUntouched; var currVal_2 = ɵnov(_v, 3).ngClassTouched; var currVal_3 = ɵnov(_v, 3).ngClassPristine; var currVal_4 = ɵnov(_v, 3).ngClassDirty; var currVal_5 = ɵnov(_v, 3).ngClassValid; var currVal_6 = ɵnov(_v, 3).ngClassInvalid; var currVal_7 = ɵnov(_v, 3).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_1(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "farris-section", [["class", "f-section-form f-section-in-mainsubcard"], ["id", "basic-form-section"], ["sectionRef", ""]], [[2, "f-section", null], [2, "f-section-maximize", null], [2, "f-section-fill", null], [2, "f-section-accordion", null], [2, "f-state-collapse", null], [2, "f-section-custom-accordion", null]], null, null, View_FarrisSectionComponent_0, RenderType_FarrisSectionComponent)), ɵdid(1, 245760, null, 7, FarrisSectionComponent, [[2, Injector]], { mainTitle: [0, "mainTitle"], subTitle: [1, "subTitle"], showHeader: [2, "showHeader"], enableMaximize: [3, "enableMaximize"], fill: [4, "fill"], expandStatus: [5, "expandStatus"], index: [6, "index"] }, null), ɵqud(335544320, 3, { headerDirective: 0 }), ɵqud(335544320, 4, { headerTitleDirective: 0 }), ɵqud(335544320, 5, { headerContentDirective: 0 }), ɵqud(335544320, 6, { headerToolbarDirective: 0 }), ɵqud(335544320, 7, { extendDirective: 0 }), ɵqud(335544320, 8, { contentDirective: 0 }), ɵqud(335544320, 9, { viewChangeDirective: 0 }), ɵdid(9, 4407296, null, 0, SectionComponentRefDirective, [Injector, FarrisSectionComponent, ElementRef, FrameContext], null, null), (_l()(), ɵand(16777216, null, 0, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_2)), ɵdid(11, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_6 = _co.SectionbasicformsectionMainTitle; var currVal_7 = _co.SectionbasicformsectionSubTitle; var currVal_8 = true; var currVal_9 = false; var currVal_10 = false; var currVal_11 = true; var currVal_12 = _co.index; _ck(_v, 1, 0, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12); _ck(_v, 9, 0); var currVal_13 = true; _ck(_v, 11, 0, currVal_13); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).baseCls; var currVal_1 = ɵnov(_v, 1).maxStatusCls; var currVal_2 = ɵnov(_v, 1).fillCls; var currVal_3 = ɵnov(_v, 1).enableAccordionCls; var currVal_4 = ɵnov(_v, 1).enableCollapseCls; var currVal_5 = ɵnov(_v, 1).enableCustomAccordionCls; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_0(_l) { return ɵvid(0, [ɵpid(0, Modalcontainer7687dgyjylinemanagementfromtLangPipe, [TranslateService, HttpClient]), ɵqud(402653184, 1, { momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m: 0 }), ɵqud(402653184, 2, { momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph: 0 }), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_1)), ɵdid(4, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 4, 0, currVal_0); }, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_Host_0(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 84, "app-basicformcomponent", [], [[8, "className", 0]], null, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_0, RenderType_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent)), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, ViewModel, Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodel, []), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, Form, Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm, []), ɵprd(4608, null, UIState, Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelUIState, []), ɵprd(512, null, Modalcontainer7687dgyjylinemanagementfromtLangService, Modalcontainer7687dgyjylinemanagementfromtLangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(2048, null, Repository, null, [Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository]), ɵprd(131584, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(512, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(512, null, FormControlService, FormControlService, []), ɵprd(512, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(512, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵdid(81, 4440064, null, 0, Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent, [WizardService, KeybindingService, Modalcontainer7687dgyjylinemanagementfromtLangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FocusInvalidService, ComponentManagerService, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "DgYjylineManagementFromT-hs1l-component_dgyjylinemanagementfromt_basic-form-component", []), ɵprd(256, null, NAMESPACE, "DgYjylineManagementFromT-hs1l-component_dgyjylinemanagementfromt", []), ɵprd(256, null, EXCEPTION_HANDLER, null, [])], function (_ck, _v) { _ck(_v, 81, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 81).cls; _ck(_v, 0, 0, currVal_0); }); }
            var Modalcontainer7687dgyjylinemanagementfromtBasicFormComponentNgFactory = ɵccf("app-basicformcomponent", Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_Host_0, {}, {}, []);

            /**
             * @fileoverview This file was generated by the Angular template compiler. Do not edit.
             *
             * @suppress {suspiciousCode,uselessCode,missingProperties,missingOverride,checkTypes}
             * tslint:disable
             */ 
            var styles_Modalcontainer7687dgyjylinemanagementfromtRootComponent = [styles$2];
            var RenderType_Modalcontainer7687dgyjylinemanagementfromtRootComponent = ɵcrt({ encapsulation: 0, styles: styles_Modalcontainer7687dgyjylinemanagementfromtRootComponent, data: {} });
            function View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_4(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 12, "div", [["class", "f-title"], ["id", "header-title-container"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 1, "span", [["class", "f-title-icon f-text-orna-bill"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 0, "i", [["class", "f-icon f-icon-page-title-record"]], null, null, null, null, null)), (_l()(), ɵeld(3, 0, null, null, 2, "h4", [["class", "f-title-text"]], null, null, null, null, null)), (_l()(), ɵted(4, null, ["", ""])), ɵppd(5, 3), (_l()(), ɵeld(6, 0, null, null, 6, "div", [["class", "f-title-pagination"]], null, null, null, null, null)), (_l()(), ɵeld(7, 0, null, null, 2, "span", [["class", "f-icon f-icon-arrow-w"]], null, [[null, "click"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("click" === en)) {
                    var pd_0 = ((_co.viewModel.stateMachine["canEdit"] && _co.viewModel.ChangeItem1()) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, null, null)), ɵdid(8, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(9, { "f-state-disabled": 0 }), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "f-icon f-icon-arrow-e"]], null, [[null, "click"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("click" === en)) {
                    var pd_0 = ((_co.viewModel.stateMachine["canEdit"] && _co.viewModel.ChangeItem2()) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, null, null)), ɵdid(11, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(12, { "f-state-disabled": 0 })], function (_ck, _v) { var _co = _v.component; var currVal_1 = "f-icon f-icon-arrow-w"; var currVal_2 = _ck(_v, 9, 0, !_co.viewModel.stateMachine["canEdit"]); _ck(_v, 8, 0, currVal_1, currVal_2); var currVal_3 = "f-icon f-icon-arrow-e"; var currVal_4 = _ck(_v, 12, 0, !_co.viewModel.stateMachine["canEdit"]); _ck(_v, 11, 0, currVal_3, currVal_4); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 4, 0, _ck(_v, 5, 0, ɵnov(_v.parent.parent.parent.parent, 0), "title", _co.lang, "\u4EA7\u7EBF\u7BA1\u7406\u7EF4\u62A4")); _ck(_v, 4, 0, currVal_0); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_5(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "f-response-toolbar", [["class", "col-7 f-toolbar"], ["id", "page-header-toolbar"]], [[2, "f-response-toolbar", null], [2, "position-relative", null]], [[null, "rtClickEvent"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("rtClickEvent" === en)) {
                    var pd_0 = (_co.pageHeaderToolbarClickHandler($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_ResponseToolbarComponent_0, RenderType_ResponseToolbarComponent)), ɵdid(1, 13090816, [["responsebar", 4]], 0, ResponseToolbarComponent, [ElementRef, Renderer2, ChangeDetectorRef, LocaleService], { datas: [0, "datas"], btnState: [1, "btnState"], btnVisible: [2, "btnVisible"], buttonSize: [3, "buttonSize"], popDirection: [4, "popDirection"] }, { rtClickEvent: "rtClickEvent" })], function (_ck, _v) { var _co = _v.component; var currVal_2 = _co.pageHeaderToolbarToolbarItems; var currVal_3 = _co.pageHeaderToolbarToolbarItemsStates; var currVal_4 = _co.pageHeaderToolbarToolbarItemsVisibleStates; var currVal_5 = "default"; var currVal_6 = "default"; _ck(_v, 1, 0, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).frtCls; var currVal_1 = ɵnov(_v, 1).prCls; _ck(_v, 0, 0, currVal_0, currVal_1); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_3(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 4, "div", [["class", "f-page-header-base"], ["id", "header-nav"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_4)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_5)), ɵdid(4, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); var currVal_1 = true; _ck(_v, 4, 0, currVal_1); }, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_2(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 2, "div", [["class", "f-page-header"], ["id", "page-header"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_3)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); }, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_7(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 85, "div", [["class", "f-struct-like-card"], ["id", "like-card-container"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 84, "app-basicformcomponent", [], [[8, "className", 0]], null, null, View_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent_0, RenderType_Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent)), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, ViewModel, Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodel, []), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, Form, Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm, []), ɵprd(4608, null, UIState, Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelUIState, []), ɵprd(512, null, Modalcontainer7687dgyjylinemanagementfromtLangService, Modalcontainer7687dgyjylinemanagementfromtLangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(2048, null, Repository, null, [Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository]), ɵprd(131584, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(512, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(512, null, FormControlService, FormControlService, []), ɵprd(512, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(512, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵdid(82, 4440064, null, 0, Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent, [WizardService, KeybindingService, Modalcontainer7687dgyjylinemanagementfromtLangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FocusInvalidService, ComponentManagerService, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "DgYjylineManagementFromT-hs1l-component_dgyjylinemanagementfromt_basic-form-component", []), ɵprd(256, null, NAMESPACE, "DgYjylineManagementFromT-hs1l-component_dgyjylinemanagementfromt", []), ɵprd(256, null, EXCEPTION_HANDLER, null, [])], function (_ck, _v) { _ck(_v, 82, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 82).cls; _ck(_v, 1, 0, currVal_0); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_6(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 2, "div", [["class", "f-page-main"], ["id", "main-container"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_7)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); }, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_1(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 7, "div", [["class", "f-page f-page-card f-page-is-mainsubcard"], ["id", "root-layout"]], [[2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "submit"], [null, "reset"]], function (_v, en, $event) { var ad = true; if (("submit" === en)) {
                    var pd_0 = (ɵnov(_v, 1).onSubmit($event) !== false);
                    ad = (pd_0 && ad);
                } if (("reset" === en)) {
                    var pd_1 = (ɵnov(_v, 1).onReset() !== false);
                    ad = (pd_1 && ad);
                } return ad; }, null, null)), ɵdid(1, 540672, null, 0, FormGroupDirective, [[8, null], [8, null]], { form: [0, "form"] }, null), ɵprd(2048, null, ControlContainer, null, [FormGroupDirective]), ɵdid(3, 16384, null, 0, NgControlStatusGroup, [[4, ControlContainer]], null, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_2)), ɵdid(5, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_6)), ɵdid(7, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_7 = _co.viewModel.form; _ck(_v, 1, 0, currVal_7); var currVal_8 = true; _ck(_v, 5, 0, currVal_8); var currVal_9 = true; _ck(_v, 7, 0, currVal_9); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 3).ngClassUntouched; var currVal_1 = ɵnov(_v, 3).ngClassTouched; var currVal_2 = ɵnov(_v, 3).ngClassPristine; var currVal_3 = ɵnov(_v, 3).ngClassDirty; var currVal_4 = ɵnov(_v, 3).ngClassValid; var currVal_5 = ɵnov(_v, 3).ngClassInvalid; var currVal_6 = ɵnov(_v, 3).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }); }
            function View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_0(_l) { return ɵvid(0, [ɵpid(0, Modalcontainer7687dgyjylinemanagementfromtLangPipe, [TranslateService, HttpClient]), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_1)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); }, null); }
            function View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_Host_0(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 118, "app-dgyjylinemanagementfromths1lcomponentdgyjylinemanagementfromtrootcomponent", [], [[8, "className", 0]], null, null, View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_0, RenderType_Modalcontainer7687dgyjylinemanagementfromtRootComponent)), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(135680, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(4608, null, ViewModel, Modalcontainer7687dgyjylinemanagementfromtRootViewmodel, []), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(135680, null, Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository, Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository, [Injector]), ɵprd(6144, null, Repository, null, [Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, DgYjylineManagementFromTFrmControllerService, DgYjylineManagementFromTFrmControllerService, [CommandService, FrameContext]), ɵprd(5120, null, COMMAND_HANDLERS_TOKEN, function (p0_0, p0_1, p1_0, p1_1, p2_0, p2_1, p3_0, p3_1, p4_0, p4_1, p5_0, p5_1, p6_0, p6_1, p6_2, p6_3, p7_0, p7_1, p7_2, p7_3, p7_4, p8_0, p8_1, p8_2, p8_3, p9_0, p9_1, p9_2, p9_3, p10_0, p10_1, p11_0, p11_1, p11_2, p11_3, p11_4, p13_0) { return [new Modalcontainer7687dgyjylinemanagementfromtLoad1Handler(p0_0, p0_1), new Modalcontainer7687dgyjylinemanagementfromtLoadAndAdd1Handler(p1_0, p1_1), new Modalcontainer7687dgyjylinemanagementfromtLoadAndView1Handler(p2_0, p2_1), new Modalcontainer7687dgyjylinemanagementfromtLoadAndEdit1Handler(p3_0, p3_1), new Modalcontainer7687dgyjylinemanagementfromtAdd1Handler(p4_0, p4_1), new Modalcontainer7687dgyjylinemanagementfromtEdit1Handler(p5_0, p5_1), new Modalcontainer7687dgyjylinemanagementfromtSave1Handler(p6_0, p6_1, p6_2, p6_3), new Modalcontainer7687dgyjylinemanagementfromtCancel1Handler(p7_0, p7_1, p7_2, p7_3, p7_4), new Modalcontainer7687dgyjylinemanagementfromtChangeItem1Handler(p8_0, p8_1, p8_2, p8_3), new Modalcontainer7687dgyjylinemanagementfromtChangeItem2Handler(p9_0, p9_1, p9_2, p9_3), new Modalcontainer7687dgyjylinemanagementfromtrootviewmodelClose1Handler(p10_0, p10_1), new Modalcontainer7687dgyjylinemanagementfromtrootviewmodelSaveAndClose1Handler(p11_0, p11_1, p11_2, p11_3, p11_4), new Modalcontainer7687dgyjylinemanagementfromtmethod1Handler(), new Modalcontainer7687dgyjylinemanagementfromtrootviewmodelbeforeSave1Handler(p13_0)]; }, [NavigationMiddlewareService, CommandService, CardDataService, StateMachineService, CardDataService, StateMachineService, CardDataService, StateMachineService, CardDataService, StateMachineService, CardDataService, StateMachineService, ValidationService, EndEditService, CardDataService, StateMachineService, ValidationService, EndEditService, PaginationService, CardDataService, StateMachineService, ChangeItemService, PaginationService, CardDataService, StateMachineService, ChangeItemService, PaginationService, CardDataService, StateMachineService, EndEditService, NavigationService, ValidationService, ListDataService, EndEditService, NavigationService, StateMachineService, DgYjylineManagementFromTFrmControllerService]), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(4608, null, FormControlService, FormControlService, []), ɵprd(4608, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(4608, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, WFSubmiteService, WFSubmiteService, [Injector, ComponentFactoryResolver, BsModalService, [2, I18nService$1]]), ɵprd(4608, null, WFFlowchartService, WFFlowchartService, [MessagerService, Injector, ComponentFactoryResolver, BsModalService]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, CloudprintService, CloudprintService, [ɵa$1, ComponentFactoryResolver, ɵb$1, ɵc$1, Injector, ApplicationRef, NotifyService, AppService, [2, ɵl], BsModalService]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, FrameworkSessionService, FrameworkSessionService, [[2, SessionService]]), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(5120, null, RESOLVER_TOKEN, function (p0_0) { return [new EntityDependencyResolver(p0_0), new StateDependencyResolver(), new CommentDependencyResolver()]; }, [Repository]), ɵprd(4608, null, ResolverRegistry, ResolverRegistry, [Injector, [2, RESOLVER_TOKEN]]), ɵprd(4608, null, ResolveService, ResolveService, [Injector, ResolverRegistry]), ɵprd(4608, null, ExpressionExecutor, ExpressionExecutor, []), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, Form, Modalcontainer7687dgyjylinemanagementfromtRootViewmodelForm, []), ɵprd(4608, null, UIState, Modalcontainer7687dgyjylinemanagementfromtRootViewmodelUIState, []), ɵprd(4608, null, UriService, UriService, [BE_SERVER_URI_TOKEN]), ɵprd(4608, null, Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementProxy, Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementProxy, [HttpClient, UriService]), ɵprd(4608, null, Declaration, Modalcontainer7687dgyjylinemanagementfromtEventDeclaration, []), ɵprd(6144, null, TranslateToken, null, [Modalcontainer7687dgyjylinemanagementfromtLangService]), ɵprd(4608, null, ExpressionResult, ExpressionResult, [Injector]), ɵprd(5120, null, LISTENER_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p0_4, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2, p3_3, p4_0, p4_1, p4_2, p4_3) { return [new UIStateChangeListener(p0_0, p0_1, p0_2, p0_3, p0_4), new RepositoryChangeListener(p1_0, p1_1, p1_2), new BindingDataChangeListener(p2_0, p2_1, p2_2), new StateMachineChangeListener(p3_0, p3_1, p3_2, p3_3), new ExpressionResultChangeListener(p4_0, p4_1, p4_2, p4_3)]; }, [Injector, UIState, NAMESPACE, FRAME_ID, BindingData, Injector, Repository, NAMESPACE, Injector, BindingData, NAMESPACE, Injector, [2, StateMachine], NAMESPACE, FRAME_ID, Injector, ExpressionResult, NAMESPACE, FRAME_ID]), ɵprd(5120, null, EFFECTOR_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2, p3_3, p4_0, p4_1, p4_2, p4_3, p5_0, p5_1, p5_2, p5_3, p5_4, p6_0, p6_1, p6_2, p6_3, p6_4, p7_0, p7_1, p7_2, p7_3, p7_4, p7_5) { return [new RepositoryEffector(p0_0, p0_1, p0_2, p0_3), new UIStateEffector(p1_0, p1_1, p1_2), new ReadonlyEffector(p2_0, p2_1, p2_2), new DependencyEffector(p3_0, p3_1, p3_2, p3_3), new RelativeEffector(p4_0, p4_1, p4_2, p4_3), new ValidateEffector(p5_0, p5_1, p5_2, p5_3, p5_4), new RequiredEffector(p6_0, p6_1, p6_2, p6_3, p6_4), new VisibleEffector(p7_0, p7_1, p7_2, p7_3, p7_4, p7_5)]; }, [Injector, Repository, NAMESPACE, BindingData, Injector, UIState, NAMESPACE, Injector, NAMESPACE, FrameContext, Injector, Repository, NAMESPACE, BindingData, Injector, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN, NAMESPACE, Injector, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN, NAMESPACE, FrameContext, Injector, Repository, NAMESPACE, FrameContext, [2, ViewRuleRegistry], Injector, NAMESPACE, FrameContext, Repository, [2, FormElementRegistry], [2, ViewRuleRegistry]]), ɵprd(4608, null, ListenerRegistry, ListenerRegistry, [[2, LISTENER_TOKEN], [2, Injector]]), ɵprd(4608, null, Listeners, Listeners, [[2, ListenerRegistry]]), ɵprd(4608, null, EffectorRegistry, EffectorRegistry, [Injector, [2, EFFECTOR_TOKEN]]), ɵprd(4608, null, EffectorFactory, EffectorFactory, [Injector, EffectorRegistry]), ɵprd(4608, null, ExpressionRegistry, ExpressionRegistry, [Injector, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, [2, TranslateToken]]), ɵprd(4608, null, ExpressionEventEmitter, ExpressionEventEmitter, [Listeners]), ɵprd(4608, null, ExpressionManager, ExpressionManager, [Injector, ResolveService, ExpressionExecutor, ExpressionRegistry, ExpressionResult, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN]), ɵprd(4608, null, ExpressionResultFactory, ExpressionResultFactory, [Injector, ExpressionRegistry, ExpressionManager, ExpressionResult]), ɵprd(5120, null, EVENT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p0_4, p0_5, p0_6, p1_0, p1_1, p1_2, p1_3, p1_4, p1_5, p1_6, p2_0, p2_1, p2_2, p2_3, p2_4, p2_5, p2_6, p3_0, p3_1, p3_2, p3_3, p3_4, p3_5, p3_6, p4_0, p4_1, p4_2, p4_3, p4_4, p4_5, p4_6, p5_0, p5_1, p5_2, p5_3, p5_4, p5_5, p5_6, p6_0, p6_1, p6_2, p6_3, p6_4, p6_5, p6_6, p7_0, p7_1, p7_2, p7_3, p7_4, p7_5, p7_6, p8_0, p8_1, p8_2, p8_3, p8_4, p8_5, p8_6, p9_0, p9_1, p9_2, p9_3, p9_4, p9_5, p9_6, p10_0, p10_1, p10_2, p10_3, p10_4, p10_5, p10_6) { return [new RepositoryAddEntityEventHandler(p0_0, p0_1, p0_2, p0_3, p0_4, p0_5, p0_6), new RepositoryRemoveEntityEventHandler(p1_0, p1_1, p1_2, p1_3, p1_4, p1_5, p1_6), new EntityValueChangedEventHandler(p2_0, p2_1, p2_2, p2_3, p2_4, p2_5, p2_6), new StateValueChangedEventHandler(p3_0, p3_1, p3_2, p3_3, p3_4, p3_5, p3_6), new RepositoryLoadEventHandler(p4_0, p4_1, p4_2, p4_3, p4_4, p4_5, p4_6), new EntityUpdateEventHandler(p5_0, p5_1, p5_2, p5_3, p5_4, p5_5, p5_6), new BindingDataAppendObjectEventHandler(p6_0, p6_1, p6_2, p6_3, p6_4, p6_5, p6_6), new BindingDataValueChangeEventHandler(p7_0, p7_1, p7_2, p7_3, p7_4, p7_5, p7_6), new BindingDataRemoveObjectEventHandler(p8_0, p8_1, p8_2, p8_3, p8_4, p8_5, p8_6), new BindingDataLoadEventHandler(p9_0, p9_1, p9_2, p9_3, p9_4, p9_5, p9_6), new BindingDataSelectionChangedEventHandler(p10_0, p10_1, p10_2, p10_3, p10_4, p10_5, p10_6)]; }, [Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult]), ɵprd(4608, null, EventHandlerRegistry, EventHandlerRegistry, [[2, EVENT_HANDLER_TOKEN]]), ɵprd(4608, null, ExpressionEngineImpl, ExpressionEngineImpl, [Injector, ExpressionRegistry, ExpressionEventEmitter, ResolverRegistry, EventHandlerRegistry, ResolveService]), ɵprd(4608, null, BACK_END_MESSAGE_HANDLER_TOKEN, BackEndMessageHandler, [Injector, FrameContext, TranslateToken]), ɵprd(512, null, Modalcontainer7687dgyjylinemanagementfromtLangService, Modalcontainer7687dgyjylinemanagementfromtLangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(512, null, VerifyDetailService, VerifyDetailService, [ComponentFactoryResolver, Injector, ApplicationRef]), ɵprd(512, null, StateMachine, Modalcontainer7687dgyjylinemanagementfromtRootViewmodelStateMachine, []), ɵdid(113, 4440064, null, 0, Modalcontainer7687dgyjylinemanagementfromtRootComponent, [WizardService, KeybindingService, Modalcontainer7687dgyjylinemanagementfromtLangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FrameworkService, ApplicationParamService, VerifyDetailService, StateMachine, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "DgYjylineManagementFromT-hs1l-component_dgyjylinemanagementfromt_root-component", []), ɵprd(256, null, NAMESPACE, "DgYjylineManagementFromT-hs1l-component_dgyjylinemanagementfromt", []), ɵprd(256, null, ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, false, []), ɵprd(256, null, EXCEPTION_HANDLER, null, []), ɵprd(256, null, CHANGE_SET_POLICY_TOKEN, "valid", [])], function (_ck, _v) { _ck(_v, 113, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 113).cls; _ck(_v, 0, 0, currVal_0); }); }
            var Modalcontainer7687dgyjylinemanagementfromtRootComponentNgFactory = ɵccf("app-dgyjylinemanagementfromths1lcomponentdgyjylinemanagementfromtrootcomponent", Modalcontainer7687dgyjylinemanagementfromtRootComponent, View_Modalcontainer7687dgyjylinemanagementfromtRootComponent_Host_0, {}, {}, []);

            // This service is based on the `ng2-cookies` package which sadly is not a service and does
            // not use `DOCUMENT` injection and therefore doesn't work well with AoT production builds.
            // Package: https://github.com/BCJTI/ng2-cookies
            var CookieService = (function () {
                /**
                 * @param {?} document
                 * @param {?} platformId
                 */
                function CookieService(document, platformId) {
                    this.document = document;
                    this.platformId = platformId;
                    this.documentIsAccessible = isPlatformBrowser(this.platformId);
                }
                /**
                 * @param {?} name Cookie name
                 * @return {?}
                 */
                CookieService.prototype.check = function (name) {
                    if (!this.documentIsAccessible) {
                        return false;
                    }
                    name = encodeURIComponent(name);
                    var /** @type {?} */ regExp = this.getCookieRegExp(name);
                    var /** @type {?} */ exists = regExp.test(this.document.cookie);
                    return exists;
                };
                /**
                 * @param {?} name Cookie name
                 * @return {?}
                 */
                CookieService.prototype.get = function (name) {
                    if (this.documentIsAccessible && this.check(name)) {
                        name = encodeURIComponent(name);
                        var /** @type {?} */ regExp = this.getCookieRegExp(name);
                        var /** @type {?} */ result = regExp.exec(this.document.cookie);
                        return decodeURIComponent(result[1]);
                    }
                    else {
                        return '';
                    }
                };
                /**
                 * @return {?}
                 */
                CookieService.prototype.getAll = function () {
                    if (!this.documentIsAccessible) {
                        return {};
                    }
                    var /** @type {?} */ cookies = {};
                    var /** @type {?} */ document = this.document;
                    if (document.cookie && document.cookie !== '') {
                        var /** @type {?} */ split = document.cookie.split(';');
                        for (var /** @type {?} */ i = 0; i < split.length; i += 1) {
                            var /** @type {?} */ currentCookie = split[i].split('=');
                            currentCookie[0] = currentCookie[0].replace(/^ /, '');
                            cookies[decodeURIComponent(currentCookie[0])] = decodeURIComponent(currentCookie[1]);
                        }
                    }
                    return cookies;
                };
                /**
                 * @param {?} name     Cookie name
                 * @param {?} value    Cookie value
                 * @param {?=} expires  Number of days until the cookies expires or an actual `Date`
                 * @param {?=} path     Cookie path
                 * @param {?=} domain   Cookie domain
                 * @param {?=} secure   Secure flag
                 * @param {?=} sameSite OWASP samesite token `Lax`, `None`, or `Strict`. Defaults to `None`
                 * @return {?}
                 */
                CookieService.prototype.set = function (name, value, expires, path, domain, secure, sameSite) {
                    if (sameSite === void 0) { sameSite = 'None'; }
                    if (!this.documentIsAccessible) {
                        return;
                    }
                    var /** @type {?} */ cookieString = encodeURIComponent(name) + '=' + encodeURIComponent(value) + ';';
                    if (expires) {
                        if (typeof expires === 'number') {
                            var /** @type {?} */ dateExpires = new Date(new Date().getTime() + expires * 1000 * 60 * 60 * 24);
                            cookieString += 'expires=' + dateExpires.toUTCString() + ';';
                        }
                        else {
                            cookieString += 'expires=' + expires.toUTCString() + ';';
                        }
                    }
                    if (path) {
                        cookieString += 'path=' + path + ';';
                    }
                    if (domain) {
                        cookieString += 'domain=' + domain + ';';
                    }
                    if (secure) {
                        cookieString += 'secure;';
                    }
                    cookieString += 'sameSite=' + sameSite + ';';
                    this.document.cookie = cookieString;
                };
                /**
                 * @param {?} name   Cookie name
                 * @param {?=} path   Cookie path
                 * @param {?=} domain Cookie domain
                 * @return {?}
                 */
                CookieService.prototype.delete = function (name, path, domain) {
                    if (!this.documentIsAccessible) {
                        return;
                    }
                    this.set(name, '', new Date('Thu, 01 Jan 1970 00:00:01 GMT'), path, domain, undefined, 'Lax');
                };
                /**
                 * @param {?=} path   Cookie path
                 * @param {?=} domain Cookie domain
                 * @return {?}
                 */
                CookieService.prototype.deleteAll = function (path, domain) {
                    if (!this.documentIsAccessible) {
                        return;
                    }
                    var /** @type {?} */ cookies = this.getAll();
                    for (var /** @type {?} */ cookieName in cookies) {
                        if (cookies.hasOwnProperty(cookieName)) {
                            this.delete(cookieName, path, domain);
                        }
                    }
                };
                /**
                 * @param {?} name Cookie name
                 * @return {?}
                 */
                CookieService.prototype.getCookieRegExp = function (name) {
                    var /** @type {?} */ escapedName = name.replace(/([\[\]\{\}\(\)\|\=\;\+\?\,\.\*\^\$])/ig, '\\$1');
                    return new RegExp('(?:^' + escapedName + '|;\\s*' + escapedName + ')=(.*?)(?:;|$)', 'g');
                };
                return CookieService;
            }());
            CookieService.decorators = [
                { type: Injectable },
            ];
            /**
             * @nocollapse
             */
            CookieService.ctorParameters = function () { return [
                { type: undefined, decorators: [{ type: Inject, args: [DOCUMENT,] },] },
                { type: InjectionToken, decorators: [{ type: Inject, args: [PLATFORM_ID,] },] },
            ]; };

            /**
             * @fileoverview This file was generated by the Angular template compiler. Do not edit.
             *
             * @suppress {suspiciousCode,uselessCode,missingProperties,missingOverride,checkTypes}
             * tslint:disable
             */ 
            var DgYjylineManagementFromZModuleNgFactory = exports('DgYjylineManagementFromZModuleNgFactory', ɵcmf(DgYjylineManagementFromZModule, [RootComponent], function (_l) { return ɵmod([ɵmpd(512, ComponentFactoryResolver, ɵCodegenComponentFactoryResolver, [[8, [LoadingComponentNgFactory, TooltipComponentNgFactory, ModalBackdropComponentNgFactory, ModalContainerComponentNgFactory, MessagerComponentNgFactory, NotifyContainerComponentNgFactory, PopoverContainerComponentNgFactory, SingleListComponentNgFactory, PopupComponentNgFactory, ɵbNgFactory, ɵiNgFactory, ɵwNgFactory, ɵbfNgFactory, ɵcNgFactory, ɵeNgFactory, ɵbbNgFactory, ɵbcNgFactory, FileListComponentNgFactory, WfApprovalLogsComponentNgFactory, TimePickerPanelComponentNgFactory, CalendarComponentNgFactory, FarrisContextMenuComponentNgFactory, SearchPanelComponentNgFactory, SearchFieldPanelComponentNgFactory, DataTableComponentNgFactory, TreeTableComponentNgFactory, LookupLeftComponentNgFactory, LookupTabsComponentNgFactory, LookupQuickSelectPanelComponentNgFactory, LookupAdvancedLayoutComponentNgFactory, LookupFilterBarComponentNgFactory, FilterPanelComponentNgFactory, NgbTooltipWindowNgFactory, ɵaNgFactory, UIFlowchartComponentNgFactory, ɵEmptyOutletComponentNgFactory, LanguageTextPanelComponentNgFactory, EnumEditorComponentNgFactory, FilterEditorComponentNgFactory, SortEditorComponentNgFactory, ɵlNgFactory, DatagridTextboxComponentNgFactory, DatagridTextareaComponentNgFactory, ɵaNgFactory$1, ɵbNgFactory$1, ɵcNgFactory$1, ɵdNgFactory, ɵeNgFactory$1, ɵfNgFactory, ɵgNgFactory, ɵhNgFactory, ɵiNgFactory$1, ɵjNgFactory, ɵkNgFactory, DatagridEnumEditorComponentNgFactory, DatagridSortEditorComponentNgFactory, DatagridFilterEditorComponentNgFactory, TaskExecuteComponentNgFactory, TaskAssigninfoComponentNgFactory, ProcessSelectorComponentNgFactory, AssigneeInfoComponentNgFactory, TaskCommentComponentNgFactory, CommentManageComponentNgFactory, VerifyDetailComponentNgFactory, StringFilterCellComponentNgFactory, NumericFilterCellComponentNgFactory, BooleanFilterCellComponentNgFactory, DateFilterCellComponentNgFactory, StringFilterMenuComponentNgFactory, NumericFilterMenuComponentNgFactory, DateFilterMenuComponentNgFactory, BooleanFilterMenuComponentNgFactory, FileUploadComponentNgFactory, UploadDialogComponentNgFactory, ɵbNgFactory$2, QueryConditionComponentNgFactory, OrganizationSelectorComponentNgFactory, GridOrganizationSelectorComponentNgFactory, ɵcNgFactory$2, ɵeNgFactory$2, ProcessSelectorComponentNgFactory$1, WfWorkitemHandleComponentNgFactory, UserHelperComponentNgFactory, TaskAssignComponentNgFactory, TaskSignaddComponentNgFactory, TaskTransferComponentNgFactory, ɵaNgFactory$2, FilterRowComponentNgFactory, FilterTextboxComponentNgFactory, FilterCheckboxComponentNgFactory, ConditionEditorComponentNgFactory, FilterDatalistComponentNgFactory, FilterRowPanelComponentNgFactory, FilterRowEditorComponentNgFactory, FilterSelectComponentNgFactory, ɵdNgFactory$1, ɵfNgFactory$1, ɵgNgFactory$1, ɵhNgFactory$1, ɵiNgFactory$2, ɵbNgFactory$3, ɵcNgFactory$3, ɵdNgFactory$2, ɵeNgFactory$3, ɵfNgFactory$2, ɵgNgFactory$2, ɵhNgFactory$2, BatchEditDialogComponentNgFactory, ResultConfirmComponentNgFactory, DiscussionPersonnelComponentNgFactory, MultiDownloadInfoComponentNgFactory, PreviewTextboxComponentNgFactory, PreviewComboListComponentNgFactory, DatagridSettingsComponentNgFactory, SimpleColumnsComponentNgFactory, NewSchemeComponentNgFactory, SchemeListComponentNgFactory, NewHeaderFormComponentNgFactory, SetColumnsComponentNgFactory, PreviewMultiHeadersComponentNgFactory, FEPageModalComponentNgFactory, FEModalBackdropComponentNgFactory, ɵaNgFactory$3, FeatureEditorComponentNgFactory, RootComponentNgFactory, Modalcontainer7687dgyjylinemanagementfromtRootComponentNgFactory]], [3, ComponentFactoryResolver], NgModuleRef]), ɵmpd(4608, NgLocalization, NgLocaleLocalization, [LOCALE_ID, [2, ɵangular_packages_common_common_a]]), ɵmpd(4608, ɵangular_packages_forms_forms_j, ɵangular_packages_forms_forms_j, []), ɵmpd(4608, FormBuilder, FormBuilder, []), ɵmpd(4608, CommonUtils, CommonUtils, []), ɵmpd(4608, RuntimeStateService, RuntimeStateService, [CommonUtils]), ɵmpd(4608, IdService, IdService, []), ɵmpd(4608, OverLayHiddenService, OverLayHiddenService, []), ɵmpd(4608, DialogService$1, DialogService$1, []), ɵmpd(135680, GridComponent, GridComponent, [BrowserSupportService, SelectionService, ElementRef, GroupInfoService, GroupsService, ChangeNotificationService, DetailsService, EditService$1, FilterService$1, PDFService, ResponsiveService, Renderer2, ExcelService, NgZone, ScrollSyncService, DomEventsService, ColumnResizingService, ChangeDetectorRef, ColumnReorderService, ColumnInfoService, NavigationService$1, SortService, LocalizationService$1]), ɵmpd(4608, DateTimeHelperService, DateTimeHelperService, []), ɵmpd(4608, NumberHelperService, NumberHelperService, []), ɵmpd(4608, FarrisKendoGridFormatService, FarrisKendoGridFormatService, [DateTimeHelperService, NumberHelperService]), ɵmpd(4608, FarrisTreetableFormatService, FarrisTreetableFormatService, []), ɵmpd(4608, LocaleService, LocaleService, [LOCALE_ID, CommonUtils, [2, FARRIS_LOCAL_CUSTOM_DATA]]), ɵmpd(4608, AttentionService, AttentionService, [RendererFactory2, NgZone]), ɵmpd(4608, PositioningService, PositioningService, [RendererFactory2, PLATFORM_ID]), ɵmpd(4608, ComponentLoaderFactory, ComponentLoaderFactory, [ComponentFactoryResolver, NgZone, Injector, PositioningService, ApplicationRef]), ɵmpd(4608, BsModalService, BsModalService, [RendererFactory2, ComponentLoaderFactory, NgZone]), ɵmpd(4608, NotifyService, NotifyService, [ComponentFactoryResolver, Injector, ApplicationRef]), ɵmpd(4608, PaginationService$1, PaginationService$1, []), ɵmpd(4608, PopoverConfig, PopoverConfig, []), ɵmpd(4608, MessagerService, MessagerService, [BsModalService, Injector]), ɵmpd(4608, ColumnFormatService, ColumnFormatService, [DateTimeHelperService, NumberHelperService]), ɵmpd(4608, HttpXsrfTokenExtractor, ɵangular_packages_common_http_http_g, [DOCUMENT, PLATFORM_ID, ɵangular_packages_common_http_http_e]), ɵmpd(4608, ɵangular_packages_common_http_http_h, ɵangular_packages_common_http_http_h, [HttpXsrfTokenExtractor, ɵangular_packages_common_http_http_f]), ɵmpd(5120, HTTP_INTERCEPTORS, function (p0_0) { return [p0_0]; }, [ɵangular_packages_common_http_http_h]), ɵmpd(4608, LoadingService, LoadingService, [ApplicationRef, ComponentFactoryResolver, Injector]), ɵmpd(4608, ComboLocaleService, ComboLocaleService, [LocaleService]), ɵmpd(4608, PopupService, PopupService, [ApplicationRef, ComponentFactoryResolver, Injector, [2, POPUP_CONTAINER]]), ɵmpd(4608, ɵj, ɵj, []), ɵmpd(4608, ɵs, ɵs, []), ɵmpd(4608, ɵn, ɵn, []), ɵmpd(4608, ɵu, ɵu, []), ɵmpd(4608, ɵv, ɵv, [ɵu]), ɵmpd(4608, SessionService, SessionService, []), ɵmpd(4608, HttpService, HttpService, [HttpClient, SessionService]), ɵmpd(4608, ɵo, ɵo, []), ɵmpd(4608, ɵz, ɵz, []), ɵmpd(4608, ɵd, ɵd, [HttpService, HttpClient, ɵz]), ɵmpd(4608, ɵa$4, ɵa$4, [HttpService, HttpClient]), ɵmpd(4608, ɵy, ɵy, []), ɵmpd(4608, ɵa$1, ɵa$1, [HttpClient]), ɵmpd(4608, ɵb$1, ɵb$1, [HttpClient]), ɵmpd(4608, ɵc$1, ɵc$1, [HttpClient]), ɵmpd(4608, FrameworkVariableService, FrameworkVariableService, []), ɵmpd(4608, CookieService, CookieService, [DOCUMENT, PLATFORM_ID]), ɵmpd(4608, LanguageService$1, LanguageService$1, [CookieService]), ɵmpd(4608, FrmI18nSettingService, FrmI18nSettingService, [FrameworkVariableService, LanguageService$1, HttpService]), ɵmpd(4608, AppService, AppService, [HttpService, SessionService, [2, FrmI18nSettingService]]), ɵmpd(4608, CloudprintService, CloudprintService, [ɵa$1, ComponentFactoryResolver, ɵb$1, ɵc$1, Injector, ApplicationRef, NotifyService, AppService, [2, ɵl], BsModalService]), ɵmpd(4608, WindowContainerService, WindowContainerService, []), ɵmpd(4608, WindowService, WindowService, [ComponentFactoryResolver, WindowContainerService]), ɵmpd(4608, WfApprovalLogsService, WfApprovalLogsService, [MessagerService, Injector, ComponentFactoryResolver, BsModalService]), ɵmpd(4608, NgbDropdownConfig, NgbDropdownConfig, []), ɵmpd(4608, FarrisContextMenuService, FarrisContextMenuService, [ComponentFactoryResolver, Injector]), ɵmpd(4608, TreetableService, TreetableService, []), ɵmpd(4608, ResizeService, ResizeService, []), ɵmpd(4608, TTHotkeys, TTHotkeys, [EventManager]), ɵmpd(4608, QuerySolutionService, QuerySolutionService, []), ɵmpd(4608, FilterService$2, FilterService$2, []), ɵmpd(4608, ConvertorService$1, ConvertorService$1, []), ɵmpd(4608, SolutionService$1, SolutionService$1, []), ɵmpd(4608, ErrorHandler, ɵt, []), ɵmpd(4608, ValidatorMessagerService, ValidatorMessagerService, []), ɵmpd(4608, NgbTooltipConfig, NgbTooltipConfig, []), ɵmpd(4608, TabService, TabService, [[2, TabConfig]]), ɵmpd(4608, UiFlowchartService, UiFlowchartService, [HttpService]), ɵmpd(4608, WFFlowchartService, WFFlowchartService, [MessagerService, Injector, ComponentFactoryResolver, BsModalService]), ɵmpd(4608, TaskService, TaskService, [HttpService, MessagerService]), ɵmpd(4608, I18nService$2, I18nService$2, []), ɵmpd(4608, CacheStorageAbstract, CacheMemoryStorage, []), ɵmpd(4608, CacheService, CacheService, [[2, CacheStorageAbstract]]), ɵmpd(4608, FrmEventBus, FrmEventBus, []), ɵmpd(4608, FuncsService, FuncsService, [[2, FrameworkVariableService]]), ɵmpd(4608, FrameworkService, FrameworkService, [HttpService, Router, CacheService, SessionService, FrmEventBus, FuncsService, LoadingService$1, [2, AppService], [2, FrmI18nSettingService]]), ɵmpd(4608, WfTaskHandlerService, WfTaskHandlerService, [WfApprovalLogsService, WFFlowchartService, Injector, ComponentFactoryResolver, BsModalService, TaskService, NotifyService, I18nService$2, FrameworkService, ApplicationRef]), ɵmpd(4608, AppContextManager, AppContextManager, []), ɵmpd(135680, AppContext, AppContext, [[2, Injector], [2, AppContextManager], [3, AppContext]]), ɵmpd(4608, FormLoadingService, FormLoadingService, [LoadingService, [2, HideEventService], [2, AppContext]]), ɵmpd(4608, LanguageService, LanguageService, [[2, LOCALE_ID]]), ɵmpd(4608, FormMessageService, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵmpd(4608, FormNotifyService, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵmpd(4608, FormErrorService, FormErrorService, [FormMessageService, [2, LanguageService]]), ɵmpd(4608, WizardService, WizardService, []), ɵmpd(4608, FormWizardService, FormWizardService, [WizardService]), ɵmpd(4608, CheckService, CheckService, []), ɵmpd(4608, DataCheckService, DataCheckService, [FormMessageService, FormNotifyService, [2, LanguageService]]), ɵmpd(4608, FrameEventBus, FrameEventBus, []), ɵmpd(4608, EventService, EventService, [FrameEventBus]), ɵmpd(4608, ComponentManagerService, ComponentManagerService, []), ɵmpd(4608, FilterService, FilterService, []), ɵmpd(4608, KeybindingService, KeybindingService, []), ɵmpd(4608, QuerystringService, QuerystringService, []), ɵmpd(4608, RuntimeFrameworkService, RuntimeFrameworkService, []), ɵmpd(4608, ParamService, ParamService, [QuerystringService, RuntimeFrameworkService]), ɵmpd(4608, MenuStateService, MenuStateService, []), ɵmpd(4608, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵmpd(4608, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵmpd(4608, RouterParamService, RouterParamService, []), ɵmpd(4608, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵmpd(4608, ApplicationParamService, ApplicationParamService, [[2, ParamService], [2, RuntimeFrameworkService]]), ɵmpd(4608, FilterConditionService, FilterConditionService, []), ɵmpd(4608, UserSettingsToken, UserSettingsService, [Injector, [2, FrmI18nSettingService]]), ɵmpd(4608, VerifyDetailService, VerifyDetailService, [ComponentFactoryResolver, Injector, ApplicationRef]), ɵmpd(4608, IntlService, CldrIntlService, [LOCALE_ID]), ɵmpd(4608, DOMService, DOMService, []), ɵmpd(4608, CenturyViewService, CenturyViewService, []), ɵmpd(4608, DecadeViewService, DecadeViewService, []), ɵmpd(4608, MonthViewService, MonthViewService, [IntlService]), ɵmpd(4608, YearViewService, YearViewService, [IntlService]), ɵmpd(4608, WeekNamesService, WeekNamesService, [IntlService]), ɵmpd(135680, ResizeBatchService, ResizeBatchService, [NgZone]), ɵmpd(4608, NavigationService$2, NavigationService$2, [BusViewService]), ɵmpd(4608, DOMService$1, DOMService$1, []), ɵmpd(4608, HoursService, HoursService, [IntlService]), ɵmpd(4608, MinutesService, MinutesService, [IntlService]), ɵmpd(4608, SecondsService, SecondsService, [IntlService]), ɵmpd(4608, DayPeriodService, DayPeriodService, [IntlService]), ɵmpd(4608, UploadService, UploadService, [HttpService, HttpClient]), ɵmpd(4608, DownloadService, DownloadService, []), ɵmpd(4608, UploadDialogService, UploadDialogService, [BsModalService, ComponentFactoryResolver, Injector]), ɵmpd(4608, SolutionService, SolutionService, [NotifyService]), ɵmpd(4608, ConvertorService, ConvertorService, []), ɵmpd(4608, StateService, StateService, [NotifyService, LocaleService]), ɵmpd(4608, BasePathService, BasePathService, []), ɵmpd(4608, GSPFrameworkCommonService, GSPFrameworkCommonService, []), ɵmpd(4608, TaskCommentService, TaskCommentService, [HttpService]), ɵmpd(4608, TaskCommentUIState, TaskCommentUIState, []), ɵmpd(4608, TaskCommentViewModel, TaskCommentViewModel, [TaskCommentUIState, HttpService]), ɵmpd(4608, I18nService$3, I18nService$3, []), ɵmpd(4608, TaskCommentRepository, TaskCommentRepository, []), ɵmpd(4608, TaskService$1, TaskService$1, [HttpService]), ɵmpd(4608, UserService, UserService, [HttpClient, HttpService, SessionService]), ɵmpd(4608, I18nService$1, I18nService$1, []), ɵmpd(4608, WFSubmiteService, WFSubmiteService, [Injector, ComponentFactoryResolver, BsModalService, [2, I18nService$1]]), ɵmpd(4608, CloudPrintAttachmentService, CloudPrintAttachmentService, [ɵa$1, ComponentFactoryResolver, Injector, ApplicationRef, NotifyService, AppService, BsModalService, HttpClient, CloudprintService]), ɵmpd(4608, ɵe, ɵe, [HttpClient]), ɵmpd(4608, ViewChangeService, ViewChangeService, []), ɵmpd(4608, ViewChangeManageService, ViewChangeManageService, []), ɵmpd(4608, ConvertorService$2, ConvertorService$2, []), ɵmpd(4608, SolutionService$2, SolutionService$2, []), ɵmpd(4608, QuerySolutionService$1, QuerySolutionService$1, []), ɵmpd(135680, FarrisScrollSpyService, FarrisScrollSpyService, [NgZone]), ɵmpd(4608, DiscussionListService, DiscussionListService, []), ɵmpd(4608, FFileUploadAdaptUnifileConfigService, FFileUploadAdaptUnifileConfigService, [[2, FFileUploadAdaptUnifileConfigToken]]), ɵmpd(4608, UploadServerService, FfileuploadAdaptUnifileService, [UploadService, FFileUploadAdaptUnifileConfigService, [2, Injector]]), ɵmpd(4608, FFileUploaderService, FFileUploaderService, [[2, UploadServerService], [2, Injector]]), ɵmpd(4608, FileViewerService, FileViewerService, [BsModalService, ComponentFactoryResolver, Injector, ɵa$4, MessagerService, CloudprintService, AppService]), ɵmpd(4608, FfilepreviewAdaptUnifileService, FfilepreviewAdaptUnifileService, [FileViewerService, FFileUploadAdaptUnifileConfigService, [2, DownloadService], [2, Injector]]), ɵmpd(4608, EditorService, EditorService, []), ɵmpd(4608, I18nService, I18nService, [[2, LOCALE_ID]]), ɵmpd(4608, FEScrollCollapsibleAreaService, FEScrollCollapsibleAreaService, []), ɵmpd(4608, GRID_SETTINGS_SERVICE, DatagridSettingsService, [Injector, BsModalService, MessagerService, IdService, LocaleService]), ɵmpd(4608, WindowVariableService, WindowVariableService, []), ɵmpd(4608, TabEntityService, TabEntityService, []), ɵmpd(4608, FEPageModalService, FEPageModalService, [RendererFactory2, [2, ComponentLoaderFactory], Injector, NgZone]), ɵmpd(4608, EventBus, EventBus, []), ɵmpd(4608, Subscription, Subscription, []), ɵmpd(4608, RestfulService, RestfulService, [HttpClient]), ɵmpd(5120, VARIABLE_PARSERS, function () { return [new FrameIdVariableParser(), new ɵa$5(), new EventParamVariableParser(), new DataVariableParser(), new UIStateVariableParser(), new StateMachineVariableParser(), new CommandVariableParser(), new FrameIdVariableParser(), new ɵa$5(), new EventParamVariableParser(), new DataVariableParser(), new UIStateVariableParser(), new StateMachineVariableParser(), new CommandVariableParser()]; }, []), ɵmpd(4608, VariableParseService, VariableParseService, [VARIABLE_PARSERS]), ɵmpd(5120, BE_SERVER_URI_TOKEN, ɵ2$4, []), ɵmpd(1073742336, CommonModule, CommonModule, []), ɵmpd(1073742336, ɵangular_packages_forms_forms_bc, ɵangular_packages_forms_forms_bc, []), ɵmpd(1073742336, FormsModule, FormsModule, []), ɵmpd(1073742336, ReactiveFormsModule, ReactiveFormsModule, []), ɵmpd(1073742336, PanelBarModule, PanelBarModule, []), ɵmpd(1073742336, SplitterModule$1, SplitterModule$1, []), ɵmpd(1073742336, TabStripModule, TabStripModule, []), ɵmpd(1073742336, LayoutModule, LayoutModule, []), ɵmpd(1073742336, FarrisCommonModule, FarrisCommonModule, []), ɵmpd(1073742336, KendoBindingModule, KendoBindingModule, []), ɵmpd(1073742336, FlexLayoutModule, FlexLayoutModule, []), ɵmpd(1073742336, LocaleModule, LocaleModule, []), ɵmpd(1073742336, LoadingModule, LoadingModule, []), ɵmpd(1073742336, PerfectScrollbarModule, PerfectScrollbarModule, []), ɵmpd(1073742336, AngularDraggableModule, AngularDraggableModule, []), ɵmpd(1073742336, FAreaResponseModule, FAreaResponseModule, []), ɵmpd(1073742336, FarrisTooltipModule, FarrisTooltipModule, []), ɵmpd(1073742336, ModalModule, ModalModule, []), ɵmpd(1073742336, MessagerModule, MessagerModule, []), ɵmpd(1073742336, NotifyModule, NotifyModule, []), ɵmpd(1073742336, PaginationModule, PaginationModule, []), ɵmpd(1073742336, PopoverModule, PopoverModule, []), ɵmpd(1073742336, InputGroupModule, InputGroupModule, []), ɵmpd(1073742336, DateHelperModule, DateHelperModule, []), ɵmpd(1073742336, NumberHelperModule, NumberHelperModule, []), ɵmpd(1073742336, DataColumnModule, DataColumnModule, []), ɵmpd(1073742336, FarrisFormsModule, FarrisFormsModule, []), ɵmpd(1073742336, DataTableModule, DataTableModule, []), ɵmpd(1073742336, FarrisDialogModule, FarrisDialogModule, []), ɵmpd(1073742336, HttpClientXsrfModule, HttpClientXsrfModule, []), ɵmpd(1073742336, HttpClientModule, HttpClientModule, []), ɵmpd(1073742336, DatalistModule, DatalistModule, []), ɵmpd(1073742336, ComboListModule, ComboListModule, []), ɵmpd(1073742336, ButtonModule, ButtonModule, []), ɵmpd(1073742336, ButtonGroupModule, ButtonGroupModule, []), ɵmpd(1073742336, PopupModule, PopupModule, []), ɵmpd(1073742336, ListModule, ListModule, []), ɵmpd(1073742336, SplitButtonModule, SplitButtonModule, []), ɵmpd(1073742336, DropDownButtonModule, DropDownButtonModule, []), ɵmpd(1073742336, ButtonsModule, ButtonsModule, []), ɵmpd(1073742336, ɵf, ɵf, []), ɵmpd(1073742336, ɵh, ɵh, []), ɵmpd(1073742336, ɵbe, ɵbe, []), ɵmpd(1073742336, ɵg, ɵg, []), ɵmpd(1073742336, ɵt$1, ɵt$1, []), ɵmpd(1073742336, ɵbg, ɵbg, []), ɵmpd(1073742336, ɵbh, ɵbh, []), ɵmpd(1073742336, FileListModule, FileListModule, []), ɵmpd(1073742336, WfApprovalLogsModule, WfApprovalLogsModule, []), ɵmpd(1073742336, LayoutModule$1, LayoutModule$1, []), ɵmpd(1073742336, FDropdownDirectiveTypeModule, FDropdownDirectiveTypeModule, []), ɵmpd(1073742336, NgbDropdownModule, NgbDropdownModule, []), ɵmpd(1073742336, FarrisSectionModule, FarrisSectionModule, []), ɵmpd(1073742336, NgxPaginationModule, NgxPaginationModule, []), ɵmpd(1073742336, ScrollbarModule, ScrollbarModule, []), ɵmpd(1073742336, TimePickerModule, TimePickerModule, []), ɵmpd(1073742336, FarrisDatePickerModule, FarrisDatePickerModule, []), ɵmpd(1073742336, FarrisContextMenuModule, FarrisContextMenuModule, []), ɵmpd(1073742336, TreeTableModule, TreeTableModule, []), ɵmpd(1073742336, SwitchModule, SwitchModule, []), ɵmpd(1073742336, NumberSpinnerModule, NumberSpinnerModule, []), ɵmpd(1073742336, SearchBoxModule, SearchBoxModule, []), ɵmpd(1073742336, LookupModule, LookupModule, []), ɵmpd(1073742336, FilterConditionModule, FilterConditionModule, []), ɵmpd(1073742336, FilterPanelModule, FilterPanelModule, []), ɵmpd(1073742336, FarrisSidebarModule, FarrisSidebarModule, []), ɵmpd(1073742336, SimpleFilterModule, SimpleFilterModule, []), ɵmpd(1073742336, DatagridSmartFilterModule, DatagridSmartFilterModule, []), ɵmpd(1073742336, DatagridModule, DatagridModule, []), ɵmpd(1073742336, NgbTooltipModule, NgbTooltipModule, []), ɵmpd(1073742336, FarrisTabsModule, FarrisTabsModule, []), ɵmpd(1073742336, SplitterModule, SplitterModule, []), ɵmpd(1073742336, UiFlowchartModule, UiFlowchartModule, []), ɵmpd(1073742336, RouterModule, RouterModule, [[2, ɵangular_packages_router_router_a], [2, Router]]), ɵmpd(1073742336, CommonSharedModule, CommonSharedModule, []), ɵmpd(1073742336, TaskImplApiModule, TaskImplApiModule, []), ɵmpd(1073742336, WfSignModule, WfSignModule, []), ɵmpd(1073742336, AvatarModule, AvatarModule, []), ɵmpd(1073742336, ComboLookupModule, ComboLookupModule, []), ɵmpd(1073742336, LanguageTextboxModule, LanguageTextboxModule, []), ɵmpd(1073742336, EnumEditorModule, EnumEditorModule, []), ɵmpd(1073742336, FilterModule, FilterModule, []), ɵmpd(1073742336, SorterModule, SorterModule, []), ɵmpd(1073742336, DatagridEditorsModule, DatagridEditorsModule, []), ɵmpd(1073742336, WfTaskHandlerModule, WfTaskHandlerModule, []), ɵmpd(512, WorkFlowMessageService, WorkFlowMessageService, []), ɵmpd(512, WorkFlowMessage, WorkFlowMessage, [Injector, WorkFlowMessageService]), ɵmpd(1073742336, CommandServicesModule, CommandServicesModule, [WorkFlowMessage]), ɵmpd(1073742336, FResponseToolbarModule, FResponseToolbarModule, []), ɵmpd(1073742336, FormMessageModule, FormMessageModule, []), ɵmpd(1073742336, TranslateModule, TranslateModule, []), ɵmpd(1073742336, VerifyDetailModule, VerifyDetailModule, []), ɵmpd(1073742336, SharedModule, SharedModule, []), ɵmpd(1073742336, DragAndDropModule, DragAndDropModule, []), ɵmpd(1073742336, GroupModule, GroupModule, []), ɵmpd(1073742336, EventsModule, EventsModule, []), ɵmpd(1073742336, NumericTextBoxModule, NumericTextBoxModule, []), ɵmpd(1073742336, IntlModule, IntlModule, []), ɵmpd(1073742336, EventsModule$1, EventsModule$1, []), ɵmpd(1073742336, DateInputModule, DateInputModule, []), ɵmpd(1073742336, CalendarCommonModule, CalendarCommonModule, []), ɵmpd(1073742336, TemplatesModule, TemplatesModule, []), ɵmpd(1073742336, VirtualizationModule, VirtualizationModule, []), ɵmpd(1073742336, CalendarModule$1, CalendarModule$1, []), ɵmpd(1073742336, DatePickerModule, DatePickerModule, []), ɵmpd(1073742336, BodyModule, BodyModule, []), ɵmpd(1073742336, ResizeSensorModule, ResizeSensorModule, []), ɵmpd(1073742336, SharedDirectivesModule, SharedDirectivesModule, []), ɵmpd(1073742336, SharedModule$1, SharedModule$1, []), ɵmpd(1073742336, DropDownListModule, DropDownListModule, []), ɵmpd(1073742336, AutoCompleteModule, AutoCompleteModule, []), ɵmpd(1073742336, TextBoxModule, TextBoxModule, []), ɵmpd(1073742336, DraggableModule, DraggableModule, []), ɵmpd(1073742336, SliderModule, SliderModule, []), ɵmpd(1073742336, SwitchModule$1, SwitchModule$1, []), ɵmpd(1073742336, MaskedTextBoxModule, MaskedTextBoxModule, []), ɵmpd(1073742336, InputsModule, InputsModule, []), ɵmpd(1073742336, SharedFilterModule, SharedFilterModule, []), ɵmpd(1073742336, RowFilterModule, RowFilterModule, []), ɵmpd(1073742336, FilterMenuModule, FilterMenuModule, []), ɵmpd(1073742336, ColumnMenuModule, ColumnMenuModule, []), ɵmpd(1073742336, HeaderModule, HeaderModule, []), ɵmpd(1073742336, FooterModule, FooterModule, []), ɵmpd(1073742336, PagerModule, PagerModule, []), ɵmpd(1073742336, GridModule, GridModule, []), ɵmpd(1073742336, MultiViewCalendarModule, MultiViewCalendarModule, []), ɵmpd(1073742336, CalendarsModule, CalendarsModule, []), ɵmpd(1073742336, TimePickerModule$1, TimePickerModule$1, []), ɵmpd(1073742336, DateRangeModule, DateRangeModule, []), ɵmpd(1073742336, DateInputsModule, DateInputsModule, []), ɵmpd(1073742336, ComboBoxModule, ComboBoxModule, []), ɵmpd(1073742336, MultiSelectModule$1, MultiSelectModule$1, []), ɵmpd(1073742336, DropDownsModule, DropDownsModule, []), ɵmpd(1073742336, FarrisTagModule, FarrisTagModule, []), ɵmpd(1073742336, ProgressModule, ProgressModule, []), ɵmpd(1073742336, UploadModule, UploadModule, []), ɵmpd(1073742336, UploadDialogMoudle, UploadDialogMoudle, []), ɵmpd(1073742336, FieldGroupModule, FieldGroupModule, []), ɵmpd(1073742336, FarrisTimeSpinnerModule, FarrisTimeSpinnerModule, []), ɵmpd(1073742336, ProgressStepModule, ProgressStepModule, []), ɵmpd(1073742336, WizardModule, WizardModule, []), ɵmpd(1073742336, MultiSelectModule, MultiSelectModule, []), ɵmpd(1073742336, QueryConditionModule, QueryConditionModule, []), ɵmpd(1073742336, FarrisRTFModule, FarrisRTFModule, []), ɵmpd(1073742336, OrganizationSelectorModule, OrganizationSelectorModule, []), ɵmpd(1073742336, QuerySolutionModule, QuerySolutionModule, []), ɵmpd(1073742336, FarrisButtonModule, FarrisButtonModule, []), ɵmpd(1073742336, ListViewModule, ListViewModule, []), ɵmpd(1073742336, ListNavModule, ListNavModule, []), ɵmpd(1073742336, TextModule, TextModule, []), ɵmpd(1073742336, WFCommentModule, WFCommentModule, []), ɵmpd(1073742336, WFRuntimeModule, WFRuntimeModule, []), ɵmpd(1073742336, DatagridFilterRowModule, DatagridFilterRowModule, []), ɵmpd(1073742336, FarrisPanelModule, FarrisPanelModule, []), ɵmpd(1073742336, CloudPrintModule, CloudPrintModule, []), ɵmpd(1073742336, FarrisHtmlEditorModule, FarrisHtmlEditorModule, []), ɵmpd(1073742336, ViewChangeModule, ViewChangeModule, []), ɵmpd(1073742336, ListFilterModule, ListFilterModule, []), ɵmpd(1073742336, CalendarModule, CalendarModule, []), ɵmpd(1073742336, ScrollspyModule, ScrollspyModule, []), ɵmpd(1073742336, DynamicControlGroupModule, DynamicControlGroupModule, []), ɵmpd(1073742336, FarrisFooterModule, FarrisFooterModule, []), ɵmpd(1073742336, BatchEditDialogModule, BatchEditDialogModule, []), ɵmpd(1073742336, TreeModule, TreeModule, []), ɵmpd(1073742336, DiscussionGroupModule, DiscussionGroupModule, []), ɵmpd(1073742336, NavModule, NavModule, []), ɵmpd(1073742336, TagsModule, TagsModule, []), ɵmpd(1073742336, FFileUploadModule, FFileUploadModule, []), ɵmpd(1073742336, FfileuploadAdaptUnifileModule, FfileuploadAdaptUnifileModule, []), ɵmpd(1073742336, DatagridSettingsModule, DatagridSettingsModule, []), ɵmpd(1073742336, EditorModule, EditorModule, []), ɵmpd(1073742336, FrmCommonModule, FrmCommonModule, []), ɵmpd(1073742336, FEHeaderFooterModule, FEHeaderFooterModule, []), ɵmpd(1073742336, FEPageModalModule, FEPageModalModule, []), ɵmpd(1073742336, FeatureEditorModule, FeatureEditorModule, []), ɵmpd(1073742336, FEScrollCollapsibleAreaModule, FEScrollCollapsibleAreaModule, []), ɵmpd(1073742336, DgYjylineManagementFromZRoutingModule, DgYjylineManagementFromZRoutingModule, []), ɵmpd(1073742336, Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTRoutingModule, Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTRoutingModule, []), ɵmpd(512, TranslateStore, TranslateStore, []), ɵmpd(512, ɵangular_packages_common_http_http_d, ɵangular_packages_common_http_http_d, []), ɵmpd(2048, XhrFactory, null, [ɵangular_packages_common_http_http_d]), ɵmpd(512, HttpXhrBackend, HttpXhrBackend, [XhrFactory]), ɵmpd(2048, HttpBackend, null, [HttpXhrBackend]), ɵmpd(512, HttpHandler, ɵHttpInterceptingHandler, [HttpBackend, Injector]), ɵmpd(512, HttpClient, HttpClient, [HttpHandler]), ɵmpd(1024, TranslateLoader, ɵ0$6, [HttpClient]), ɵmpd(512, TranslateCompiler, TranslateFakeCompiler, []), ɵmpd(512, TranslateParser, TranslateDefaultParser, []), ɵmpd(512, MissingTranslationHandler, JitMissingTranslationHandler, []), ɵmpd(256, USE_DEFAULT_LANG, undefined, []), ɵmpd(256, USE_STORE, undefined, []), ɵmpd(512, TranslateService, TranslateService, [TranslateStore, TranslateLoader, TranslateCompiler, TranslateParser, MissingTranslationHandler, USE_DEFAULT_LANG, USE_STORE]), ɵmpd(512, Modalcontainer7687dgyjylinemanagementfromtTranslateResolveService, Modalcontainer7687dgyjylinemanagementfromtTranslateResolveService, [TranslateService, HttpClient]), ɵmpd(1073742336, Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTModule, Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementFromTModule, [Modalcontainer7687dgyjylinemanagementfromtTranslateResolveService]), ɵmpd(512, TranslateResolveService, TranslateResolveService, [TranslateService, HttpClient]), ɵmpd(1073742336, DgYjylineManagementFromZModule, DgYjylineManagementFromZModule, [TranslateResolveService]), ɵmpd(256, LOCALE_ID, ɵ1$5, []), ɵmpd(256, FARRIS_LOCAL_CUSTOM_DATA, {}, []), ɵmpd(256, MESSAGER_DEFAULT_CONFIG, MessagerDefaultConfig, []), ɵmpd(256, ɵangular_packages_common_http_http_e, "XSRF-TOKEN", []), ɵmpd(256, ɵangular_packages_common_http_http_f, "X-XSRF-TOKEN", []), ɵmpd(256, LOADING_DEFAULT_CONFIG, loaddingDefaultConfig, []), ɵmpd(256, SWITCH_OPTIONS, {}, []), ɵmpd(256, SCROLLBAR_CONFIG, { minScrollbarLength: 20 }, []), ɵmpd(256, TabConfig, undefined, []), ɵmpd(1024, GRID_EDITORS, function () { return [{ name: "textarea", value: DatagridTextareaComponent }, { name: "textbox", value: DatagridTextboxComponent }, { name: "checkbox", value: ɵa$6 }, { name: "datepicker", value: ɵb$3 }, { name: "input-group", value: ɵc$2 }, { name: "select", value: ɵd$1 }, { name: "lookup", value: ɵe$1 }, { name: "numberbox", value: ɵf$1 }, { name: "combolist", value: ɵg$1 }, { name: "switch", value: ɵh$1 }, { name: "timepicker", value: ɵi }, { name: "combo-lookup", value: ɵj$1 }, { name: "language-textbox", value: ɵk }, { name: "enum-editor", value: DatagridEnumEditorComponent }, { name: "filter-editor", value: DatagridFilterEditorComponent }, { name: "sort-editor", value: DatagridSortEditorComponent }, { name: "textarea", value: DatagridTextareaComponent }, { name: "textbox", value: DatagridTextboxComponent }, { name: "checkbox", value: ɵa$6 }, { name: "datepicker", value: ɵb$3 }, { name: "input-group", value: ɵc$2 }, { name: "select", value: ɵd$1 }, { name: "lookup", value: ɵe$1 }, { name: "numberbox", value: ɵf$1 }, { name: "combolist", value: ɵg$1 }, { name: "switch", value: ɵh$1 }, { name: "timepicker", value: ɵi }, { name: "combo-lookup", value: ɵj$1 }, { name: "language-textbox", value: ɵk }, { name: "enum-editor", value: DatagridEnumEditorComponent }, { name: "filter-editor", value: DatagridFilterEditorComponent }, { name: "sort-editor", value: DatagridSortEditorComponent }, { name: "textarea", value: DatagridTextareaComponent }, { name: "textbox", value: DatagridTextboxComponent }, { name: "checkbox", value: ɵa$6 }, { name: "datepicker", value: ɵb$3 }, { name: "input-group", value: ɵc$2 }, { name: "select", value: ɵd$1 }, { name: "lookup", value: ɵe$1 }, { name: "numberbox", value: ɵf$1 }, { name: "combolist", value: ɵg$1 }, { name: "switch", value: ɵh$1 }, { name: "timepicker", value: ɵi }, { name: "combo-lookup", value: ɵj$1 }, { name: "language-textbox", value: ɵk }, { name: "enum-editor", value: DatagridEnumEditorComponent }, { name: "filter-editor", value: DatagridFilterEditorComponent }, { name: "sort-editor", value: DatagridSortEditorComponent }]; }, []), ɵmpd(256, TOUCH_ENABLED, touchEnabled, []), ɵmpd(256, TOUCH_ENABLED$1, touchEnabled$1, []), ɵmpd(256, GRID_FILTER_ROW, FilterRowComponent, []), ɵmpd(256, ɵb$4, { modules: defaultModules }, []), ɵmpd(256, FFileUploadAPIServiceToken, null, []), ɵmpd(1024, ROUTES, function () { return [[{ path: "", component: RootComponent, children: [], resolve: { "translate": TranslateResolveService } }], [{ path: "", component: Modalcontainer7687dgyjylinemanagementfromtRootComponent, children: [], resolve: { "translate": Modalcontainer7687dgyjylinemanagementfromtTranslateResolveService } }]]; }, []), ɵmpd(256, TINYMCE_SCRIPT_SRC, "/platform/common/web/assets/tinymce/tinymce.min.js", []), ɵmpd(256, FORM_PATH_TOKEN, "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgcxgl-front/dgyjylinemanagementfromz/", [])]); }));

        }
    };
});
