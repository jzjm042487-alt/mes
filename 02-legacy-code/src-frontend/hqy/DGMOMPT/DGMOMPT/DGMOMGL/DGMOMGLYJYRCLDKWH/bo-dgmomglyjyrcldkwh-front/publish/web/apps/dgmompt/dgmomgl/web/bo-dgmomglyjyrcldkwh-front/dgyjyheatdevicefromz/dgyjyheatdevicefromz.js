/*! UPDATE TIME: 2025/8/12 09:56:02 */
System.register(['@angular/core', 'tslib', '@angular/common', '@angular/forms', '@farris/kendo-binding', '@progress/kendo-angular-layout', '@farris/ui-flex-layout', '@farris/ui-forms', '@farris/ui-forms/validation-message', '@farris/ui-loading', '@farris/ui-messager', '@farris/ui-notify', '@farris/ui-response-toolbar', '@farris/bef', '@ngx-translate/core', '@ngx-translate/http-loader', 'rxjs', 'rxjs/operators', '@angular/common/http', '@angular/platform-browser', '@farris/rtf', '@farris/devkit', '@farris/command-services', '@farris/ui-verify-detail', '@ecp-caf/caf-common', '@gsp-sys/rtf-common', '@farris/ui-tooltip', '@progress/kendo-angular-grid', '@progress/kendo-angular-dateinputs', '@farris/ui-common', '@farris/ui-common/date', '@progress/kendo-angular-dropdowns', '@progress/kendo-angular-buttons', '@progress/kendo-angular-inputs', '@progress/kendo-angular-intl', '@progress/kendo-angular-intl/locales/zh/all', '@farris/ui-lookup', '@farris/ui-treetable', '@farris/ui-field-group', '@farris/ui-tabs', '@farris/ui-tag', '@farris/ui-sidebar', '@gsp-svc/formdoc-upload', '@farris/ui-section', '@farris/ui-datepicker', '@farris/ui-time-spinner', '@farris/ui-datagrid', '@farris/ui-wizard', '@gsp-cmp/querysolution', '@farris/ui-button', '@farris/ui-list-view', '@farris/ui-time-picker', '@farris/ui-draggable', '@farris/ui-splitter', '@farris/ui-list-nav', '@farris/ui-text', '@gsp-wf/rtdevkit', '@farris/ui-multi-select', '@farris/ui-input-group', '@farris/ui-combo-list', '@farris/ui-html-editor', '@gsp-svc/cloudprint', '@farris/ui-datagrid-editors', '@farris/ui-view-change', '@farris/ui-switch', '@farris/ui-list-filter', '@farris/ui-filter', '@farris/ui-avatar', '@farris/ui-calendar', '@gsp-wf/ui-flowchart', '@farris/ui-number-spinner', '@farris/ui-combo-lookup', '@farris/ui-scrollspy', '@gsp-svc/file-viewer', '@farris/ui-language-textbox', '@farris/dynamic-control-group', '@farris/ui-batch-edit-dialog', '@farris/ui-datagrid-filter', '@farris/ui-datagrid-settings', '@farris/ui-footer', '@farris/discussion-group', '@farris/ui-nav', '@farris/tags', '@farris/ui-editor', '@farris/extend-fileupload-adapt-unifile', '@farris/extend-header-footer', '@farris/extend-page-modal', '@farris/ui-feature-editor', '@farris/extend-scroll-collapsible-area', '@angular/router', '@gsp-wf/wf-task-handler', '@farris/ui-loading/farris-ui-loading.ngfactory', '@farris/ui-tooltip/farris-ui-tooltip.ngfactory', '@farris/ui-modal/farris-ui-modal.ngfactory', '@farris/ui-messager/farris-ui-messager.ngfactory', '@farris/ui-notify/farris-ui-notify.ngfactory', '@farris/ui-popover/farris-ui-popover.ngfactory', '@farris/ui-forms/farris-ui-forms.ngfactory', '@progress/kendo-angular-popup.ngfactory', '@gsp-svc/file-viewer/gsp-svc-file-viewer.ngfactory', '@gsp-wf/wf-approval-logs/gsp-wf-wf-approval-logs.ngfactory', '@farris/ui-time-picker/farris-ui-time-picker.ngfactory', '@farris/ui-datepicker/farris-ui-datepicker.ngfactory', '@farris/ui-context-menu/farris-ui-context-menu.ngfactory', '@farris/ui-search-box/farris-ui-search-box.ngfactory', '@farris/ui-datatable/farris-ui-datatable.ngfactory', '@farris/ui-treetable/farris-ui-treetable.ngfactory', '@farris/ui-lookup/farris-ui-lookup.ngfactory', '@farris/ui-filter-panel/farris-ui-filter-panel.ngfactory', '@farris/ui-tabs/farris-ui-tabs.ngfactory', '@farris/ui-splitter/farris-ui-splitter.ngfactory', '@gsp-wf/ui-flowchart/gsp-wf-ui-flowchart.ngfactory', '@farris/ui-language-textbox/farris-ui-language-textbox.ngfactory', '@farris/ui-enum-editor/farris-ui-enum-editor.ngfactory', '@farris/ui-filter-editor/farris-ui-filter-editor.ngfactory', '@farris/ui-sort-editor/farris-ui-sort-editor.ngfactory', '@farris/ui-datagrid-editors/farris-ui-datagrid-editors.ngfactory', '@gsp-wf/wf-task-handler/gsp-wf-wf-task-handler.ngfactory', '@farris/ui-verify-detail/farris-ui-verify-detail.ngfactory', '@progress/kendo-angular-grid.ngfactory', '@gsp-svc/formdoc-upload/gsp-svc-formdoc-upload.ngfactory', '@farris/component-querycondition/farris-component-querycondition.ngfactory', '@farris/ui-organization-selector/farris-ui-organization-selector.ngfactory', '@gsp-cmp/querysolution/gsp-cmp-querysolution.ngfactory', '@gsp-wf/rtdevkit/gsp-wf-rtdevkit.ngfactory', '@farris/ui-datagrid-filter/farris-ui-datagrid-filter.ngfactory', '@gsp-svc/cloudprint/gsp-svc-cloudprint.ngfactory', '@farris/dynamic-control-group/farris-dynamic-control-group.ngfactory', '@farris/ui-batch-edit-dialog/farris-ui-batch-edit-dialog.ngfactory', '@farris/discussion-group/farris-discussion-group.ngfactory', '@farris/extend-file-upload/farris-extend-file-upload.ngfactory', '@farris/ui-datagrid-settings/farris-ui-datagrid-settings.ngfactory', '@farris/extend-page-modal/farris-extend-page-modal.ngfactory', '@farris/ui-feature-editor/farris-ui-feature-editor.ngfactory', '@farris/component-querycondition', '@farris/ui-modal', '@farris/ui-locale', '@farris/ui-section/farris-ui-section.ngfactory', '@farris/ui-response-toolbar/farris-ui-response-toolbar.ngfactory', '@farris/ui-datagrid/farris-ui-datagrid.ngfactory', '@farris/ui-dialog', '@farris/ui-text/farris-ui-text.ngfactory', '@farris/ui-common/number', '@farris/ui-forms/validation-message/farris-ui-forms-validation-message.ngfactory', '@farris/ui-combo-lookup/farris-ui-combo-lookup.ngfactory', '@farris/ui-number-spinner/farris-ui-number-spinner.ngfactory', '@progress/kendo-angular-l10n', '@farris/ui-modal/positioning', '@farris/ui-modal/component-loader', '@farris/ui-pagination', '@farris/ui-popover', '@farris/ui-common/column', '@progress/kendo-angular-popup', '@progress/kendo-angular-dialog', '@gsp-wf/wf-approval-logs', '@farris/ui-context-menu', '@farris/ui-common/events', '@farris/ui-filter-condition', '@progress/kendo-angular-resize-sensor', '@gsp-wf/ui-comment', '@farris/extend-file-upload', '@farris/ui-perfect-scrollbar', '@farris/ui-area-response', '@farris/ui-datatable', '@farris/ui-datalist', '@farris/ui-layout', '@farris/ui-dropdown', '@farris/ui-search-box', '@farris/ui-filter-panel', '@gsp-wf/task-impl-api', '@gsp-wf/wf-sign', '@farris/ui-enum-editor', '@farris/ui-filter-editor', '@farris/ui-sort-editor', '@farris/ui-progress', '@farris/ui-progress-step', '@farris/ui-organization-selector', '@farris/ui-panel', '@farris/ui-tree'], function (exports, module) {
    'use strict';
    var Pipe, Injectable, Injector, HostBinding, Component, ElementRef, NgModule, ViewChild, LOCALE_ID, ɵcmf, ɵmod, ɵmpd, ComponentFactoryResolver, ɵCodegenComponentFactoryResolver, NgModuleRef, ɵcrt, ɵccf, ɵvid, ɵeld, ɵdid, ViewContainerRef, ChangeDetectorRef, ɵprd, ApplicationRef, ɵnov, ɵqud, ɵand, TemplateRef, NgZone, Renderer2, ɵpad, ɵpid, ɵted, ɵppd, ɵunv, IterableDiffers, KeyValueDiffers, ɵpod, ɵinlineInterpolate, Inject, InjectionToken, PLATFORM_ID, RendererFactory2, ErrorHandler, __decorate, __metadata, __extends, CommonModule, NgIf, NgClass, DOCUMENT, isPlatformBrowser, NgLocalization, NgLocaleLocalization, ɵangular_packages_common_common_a, FormControl, FormsModule, ReactiveFormsModule, FormGroupDirective, ControlContainer, NgControlStatusGroup, DefaultValueAccessor, COMPOSITION_BUFFER_MODE, MaxLengthValidator, NG_VALIDATORS, NG_VALUE_ACCESSOR, FormControlName, ɵangular_packages_forms_forms_k, NgControl, NgControlStatus, ɵangular_packages_forms_forms_j, FormBuilder, ɵangular_packages_forms_forms_bc, KendoBindingModule, SectionComponentRefDirective, FarrisDatagridUseBindingDataDirective, EditableDirective, FarrisDataGridEndEditDirective, FarrisDataGridRemoteSummaryDirective, DatagridComponentRefDirective, ToolbarUsabilityPipe, ToolbarVisibilityPipe, FarrisQuerySolutionEventBindDirective, InputEndEditDirective, ComboLookupComponentRefDirective, ComboLookupDataMappingDirective, NumberSpinnerComponentRefDirective, FarrisKendoGridFormatService, FarrisTreetableFormatService, LayoutModule, PanelBarModule, SplitterModule$1, TabStripModule, FlexLayoutModule, FarrisFormsModule, TextareaAutoSizeDirective, TextareaWordcountDirective, TextareaZoomDirective, TextareaCommentsDirective, FormMessageModule, ValidationMessageComponent, LoadingModule, LoadingService, LOADING_DEFAULT_CONFIG, loaddingDefaultConfig, MessagerModule, MessagerService, MESSAGER_DEFAULT_CONFIG, MessagerDefaultConfig, NotifyModule, NotifyService, FResponseToolbarModule, ResponseToolbarComponent, Uri, UriService, BefProxy, BefRepository, BefLookupRestService, DefaultComboHttpService, FrameworkSessionService, BE_SESSION_HANDLING_STRATEGY_TOKEN, BE_SERVER_URI_TOKEN, TranslateService, TranslateModule, TranslateLoader, MissingTranslationHandler, TranslateStore, TranslateCompiler, TranslateFakeCompiler, TranslateParser, TranslateDefaultParser, USE_DEFAULT_LANG, USE_STORE, TranslateHttpLoader, of, Observable, switchMap, catchError, HttpClient, HttpXsrfTokenExtractor, ɵangular_packages_common_http_http_g, ɵangular_packages_common_http_http_e, ɵangular_packages_common_http_http_h, ɵangular_packages_common_http_http_f, HTTP_INTERCEPTORS, HttpClientXsrfModule, HttpClientModule, ɵangular_packages_common_http_http_d, XhrFactory, HttpXhrBackend, HttpBackend, HttpHandler, ɵHttpInterceptingHandler, DomSanitizer, EventManager, BasePathService, GSPFrameworkCommonService, resolveBasePath, FarrisRTFModule, Declaration, NgCommand, ViewModel, NgField, NgEntity, Entity, NgObject, NgList, EntityList, NgRepository, NgValidateForm, Form, NgState, State, NgRenderState, StateMachine, NgParam, UIState, NgCommandHandler, CommandHandler, NgDeclaration, NgAction, FARRIS_DEVKIT_FRAME_PROVIDERS, FRAME_ID, BindingData, Repository, NAMESPACE, FORM_METADATA_ID_TOKEN, TranslateToken, ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS, FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS, EXCEPTION_HANDLER, CHANGE_SET_POLICY_TOKEN, BACK_END_MESSAGE_HANDLER_TOKEN, COMMAND_HANDLERS_TOKEN, FrameComponent, NgSubscription, AppContext, PARAM_TYPE_TRANSFORM_TOKEN, FORM_ID, NgFormControl, FrameContext, FARRIS_DEVKIT_APP_PROVIDERS, FORM_PATH_TOKEN, CommandHandlerRegistry, CommandHandlerExtenderRegistry, COMMAND_HANDLER_EXTENDERS_TOKEN, CommandHandlerFactory, VariableParseService, CommandBus, RouterParamService, ResolveService, ExpressionExecutor, FORM_MANIFEST_SERVICE_TOKEN, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN, FRAME_COMPONENT_INIT_HANDLER_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, ELEMENT_MANIFEST_SERVICE_TOKEN, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, UserSettingsToken, AppContextManager, RESOLVER_TOKEN, EntityDependencyResolver, StateDependencyResolver, CommentDependencyResolver, ResolverRegistry, ExpressionResult, LISTENER_TOKEN, UIStateChangeListener, RepositoryChangeListener, BindingDataChangeListener, StateMachineChangeListener, ExpressionResultChangeListener, ViewRuleRegistry, FORM_RULE_RESOLVERS_TOKEN, BindingDataFormRuleResolver, ExpressionFormRuleResolver, StateMachineFormRuleResolver, StaticFormRuleResolver, UIStateFormRuleResolver, FormRuleResolverRegistry, FormRuleResolverService, FormRuleDependencyRegistry, FormElementRegistry, EFFECTOR_TOKEN, RepositoryEffector, UIStateEffector, ReadonlyEffector, DependencyEffector, RelativeEffector, ValidateEffector, RequiredEffector, VisibleEffector, ListenerRegistry, Listeners, EffectorRegistry, EffectorFactory, ExpressionRegistry, ExpressionEventEmitter, ExpressionManager, ExpressionResultFactory, EVENT_HANDLER_TOKEN, RepositoryAddEntityEventHandler, RepositoryRemoveEntityEventHandler, EntityValueChangedEventHandler, StateValueChangedEventHandler, RepositoryLoadEventHandler, EntityUpdateEventHandler, BindingDataAppendObjectEventHandler, BindingDataValueChangeEventHandler, BindingDataRemoveObjectEventHandler, BindingDataLoadEventHandler, BindingDataSelectionChangedEventHandler, EventHandlerRegistry, ExpressionEngineImpl, EventsEmitter, BindingPathParser, FORM_ELEMENT_FILTERS_TOKEN, BindingDataEventFormElementFilter, StateChangeEventFormElementFilter, StateMachineChangeFormElementFilter, ExpressionResultChangeEventFormElementFilter, FormElementFilterRegistry, FormElementFilterService, ViewTracker, VIEW_RULE_EFFECTOR_TOKEN, ReadonlyViewRuleEffector, RequiredViewRuleEffector, VisibleViewRuleEffector, ViewRuleEffectorRegistry, ViewRuleEngine, FrameEventBus, EventBus, Subscription, RestfulService, VARIABLE_PARSERS, FrameIdVariableParser, ɵa$5, EventParamVariableParser, DataVariableParser, UIStateVariableParser, StateMachineVariableParser, CommandVariableParser, ChangeItemService, ListDataService, FilterService, DataGridService, NavigationMiddlewareService, NavigationService, DataCheckService, CardDataService, StateMachineService, DialogService, CommandService, ValidationService, EndEditService, PaginationService, FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, BackEndMessageHandler, KeybindingService, LocalizationService, ApplicationParamService, ComponentManagerService, ExceptionHandler, FARRIS_FORM_COMPONENTS, FocusInvalidService, CommandServicesModule, FormNotifyService, LanguageService, UIStateService, BindingDataService, EntityTraversingService, EntityManipulationService, EntityAggregationService, EntityListService, EntityService, FormMessageService, FormLoadingService, FormErrorService, FilterConditionService, TreeDataService, SubTreeDataService, RuntimeFrameworkService, SubListDataService, RemoveDataService, SaveDataService, EditDataService, FilterConditionDataService, RemoteSummaryService, BeActionService, ApproveService, PrintService, AttachmentDataService, AttachmentService, FileService, NavigationEventService, MenuStateService, QuerystringService, GridMiddlewareService, SidebarService, FarrisFormService, RouterService, AuthorityService, ɵb, ɵc, BatchEditService, DiscussionGroupService, FormAttentionService, FeatureDataService, FeatureRepository, FeatureEditService, ExpressionService, PopUpService, DirtyCheckingService, FormService, ViewModelService, FormManifestService, FormExpressionManifestService, WorkFlowMessageHandler, WorkFlowMessageService, WorkFlowMessage, FormElementManifestService, ElementManifestService, RuntimeFrameworkContextService, ɵa, BindingPathService, FormControlService, FrameContextService, HideEventService, FormWizardService, CheckService, EventService, ParamService, UserSettingsService, VerifyDetailService, VerifyDetailModule, FrmCommonModule, SessionService, HttpService, LanguageService$1, CacheStorageAbstract, CacheMemoryStorage, CacheService, WindowVariableService, TabEntityService, FrmI18nSettingService, FrameworkService, FrameworkVariableService, AppService, FrmEventBus, FuncsService, LoadingService$1, CommonSharedModule, FarrisTooltipModule, AttentionService, FInputTipsDirective, GridModule, GridComponent, BrowserSupportService, SelectionService, GroupInfoService, GroupsService, ChangeNotificationService, DetailsService, EditService$1, FilterService$1, PDFService, ResponsiveService, ExcelService, ScrollSyncService, DomEventsService, ColumnResizingService, ColumnReorderService, ColumnInfoService, NavigationService$1, SortService, SharedModule, DragAndDropModule, GroupModule, BodyModule, SharedFilterModule, RowFilterModule, FilterMenuModule, ColumnMenuModule, HeaderModule, FooterModule, PagerModule, DateInputsModule, DOMService, CenturyViewService, DecadeViewService, MonthViewService, YearViewService, WeekNamesService, NavigationService$2, BusViewService, DOMService$1, HoursService, MinutesService, SecondsService, DayPeriodService, EventsModule$1, DateInputModule, CalendarCommonModule, TemplatesModule, VirtualizationModule, CalendarModule$1, DatePickerModule, MultiViewCalendarModule, CalendarsModule, TimePickerModule$1, DateRangeModule, TOUCH_ENABLED, touchEnabled, WEBAPI_PREFIX_TOKEN, CommonUtils, FarrisCommonModule, RuntimeStateService, IdService, OverLayHiddenService, DateHelperModule, DateTimeHelperService, DropDownsModule, SharedDirectivesModule, SharedModule$1, DropDownListModule, AutoCompleteModule, ComboBoxModule, MultiSelectModule$1, TOUCH_ENABLED$1, touchEnabled$1, ButtonsModule, ButtonModule, ButtonGroupModule, ListModule, SplitButtonModule, DropDownButtonModule, InputsModule, TextAreaDirective, EventsModule, NumericTextBoxModule, TextBoxModule, DraggableModule, SliderModule, SwitchModule$1, MaskedTextBoxModule, IntlModule, IntlService, CldrIntlService, ServerSideToken, LookupGridComponent, LookupModule, LookupUtils, TreeTableModule, TreetableService, TTHotkeys, FieldGroupModule, ɵa$3, FarrisTabsModule, NgbDropdownConfig, NgbTooltipConfig, TabService, TabConfig, NgbDropdownModule, NgbTooltipModule, FarrisTagModule, FarrisSidebarModule, FarrisSidebarService, UploadDialogMoudle, UploadDialogService, DownloadService, UploadService, UploadModule, FarrisSectionModule, FarrisSectionComponent, FarrisDatePickerModule, FarrisTimeSpinnerModule, DatagridComponent, GRID_SETTINGS_HTTP, DatagridModule, DatagridSmartFilterService, DatagridFacadeService, DatagridService, ɵt, ValidatorMessagerService, GRID_SETTINGS_SERVICE, NgxPaginationModule, ScrollbarModule, DatagridSmartFilterModule, SCROLLBAR_CONFIG, GRID_EDITORS, GRID_FILTER_ROW, WizardService, WizardModule, QuerySolutionModule, QUERYSOLUTION_HANDLER_TOKEN, ɵa$2, ɵb$2, QuerySolutionComponent, FarrisButtonModule, ListViewModule, TimePickerModule, AngularDraggableModule, SplitterModule, ListNavModule, TextModule, TextComponent, WFSubmiteService, WFRuntimeModule, I18nService$1, TaskService$1, UserService, MultiSelectModule, InputGroupModule, ComboServerSideToken, ComboListModule, ComboService, ComboLocaleService, FarrisHtmlEditorModule, ɵb$4, defaultModules, CloudprintService, CloudPrintModule, ɵa$1, ɵb$1, ɵc$1, ɵl, CloudPrintAttachmentService, ɵe, DatagridEditorsModule, EditorProviders, DatagridTextareaComponent, DatagridTextboxComponent, ɵa$6, ɵb$3, ɵc$2, ɵd$1, ɵe$1, ɵf$1, ɵg$1, ɵh$1, ɵi, ɵj$1, ɵk, DatagridEnumEditorComponent, DatagridFilterEditorComponent, DatagridSortEditorComponent, ViewChangeModule, ViewChangeService, ViewChangeManageService, SwitchModule, SWITCH_OPTIONS, ListFilterModule, LISTFILTER_HANDLER_TOKEN, ConvertorService$2, SolutionService$2, QuerySolutionService$1, SimpleFilterModule, FilterService$2, ConvertorService$1, SolutionService$1, AvatarModule, CalendarModule, WFFlowchartService, UiFlowchartModule, UiFlowchartService, NumberSpinnerModule, NumberSpinnerComponent, ComboLookupModule, ComboLookupComponent, ScrollspyModule, FarrisScrollSpyService, FileListModule, FileViewerService, ɵj, ɵs, ɵn, ɵu, ɵv, ɵo, ɵz, ɵd, ɵa$4, ɵy, ɵf, ɵh, ɵbe, ɵg, ɵt$1, ɵbg, ɵbh, LanguageTextboxModule, DynamicControlGroupModule, BatchEditDialogModule, BatchEditDialogService, DatagridFilterRowModule, FilterRowComponent, DatagridSettingsModule, DatagridSettingsService, FarrisFooterModule, DiscussionGroupModule, DiscussionListService, NavModule, TagsModule, EditorModule, EditorService, TINYMCE_SCRIPT_SRC, FfileuploadAdaptUnifileModule, FFileUploadAdaptUnifileConfigService, FFileUploadAdaptUnifileConfigToken, FfileuploadAdaptUnifileService, FfilepreviewAdaptUnifileService, FEHeaderFooterModule, FEPageModalModule, FEPageModalService, FeatureEditorModule, FeatureEditorService, I18nService, FEScrollCollapsibleAreaModule, FEScrollCollapsibleAreaService, ActivatedRoute, Router, RouterModule, ɵangular_packages_router_router_a, ɵEmptyOutletComponent, RouterOutlet, ChildrenOutletContexts, ROUTES, WfTaskHandlerService, TaskService, I18nService$2, WfTaskHandlerModule, LoadingComponentNgFactory, TooltipComponentNgFactory, ModalBackdropComponentNgFactory, ModalContainerComponentNgFactory, MessagerComponentNgFactory, NotifyContainerComponentNgFactory, PopoverContainerComponentNgFactory, SingleListComponentNgFactory, PopupComponentNgFactory, ɵbNgFactory, ɵiNgFactory, ɵwNgFactory, ɵbfNgFactory, ɵcNgFactory, ɵeNgFactory, ɵbbNgFactory, ɵbcNgFactory, FileListComponentNgFactory, WfApprovalLogsComponentNgFactory, TimePickerPanelComponentNgFactory, CalendarComponentNgFactory, FarrisContextMenuComponentNgFactory, SearchPanelComponentNgFactory, SearchFieldPanelComponentNgFactory, DataTableComponentNgFactory, TreeTableComponentNgFactory, LookupLeftComponentNgFactory, LookupTabsComponentNgFactory, LookupQuickSelectPanelComponentNgFactory, LookupAdvancedLayoutComponentNgFactory, LookupFilterBarComponentNgFactory, FilterPanelComponentNgFactory, NgbTooltipWindowNgFactory, ɵaNgFactory, UIFlowchartComponentNgFactory, LanguageTextPanelComponentNgFactory, EnumEditorComponentNgFactory, FilterEditorComponentNgFactory, SortEditorComponentNgFactory, ɵlNgFactory, DatagridTextboxComponentNgFactory, DatagridTextareaComponentNgFactory, ɵaNgFactory$1, ɵbNgFactory$1, ɵcNgFactory$1, ɵdNgFactory, ɵeNgFactory$1, ɵfNgFactory, ɵgNgFactory, ɵhNgFactory, ɵiNgFactory$1, ɵjNgFactory, ɵkNgFactory, DatagridEnumEditorComponentNgFactory, DatagridSortEditorComponentNgFactory, DatagridFilterEditorComponentNgFactory, TaskExecuteComponentNgFactory, TaskAssigninfoComponentNgFactory, ProcessSelectorComponentNgFactory, AssigneeInfoComponentNgFactory, TaskCommentComponentNgFactory, CommentManageComponentNgFactory, VerifyDetailComponentNgFactory, StringFilterCellComponentNgFactory, NumericFilterCellComponentNgFactory, BooleanFilterCellComponentNgFactory, DateFilterCellComponentNgFactory, StringFilterMenuComponentNgFactory, NumericFilterMenuComponentNgFactory, DateFilterMenuComponentNgFactory, BooleanFilterMenuComponentNgFactory, FileUploadComponentNgFactory, UploadDialogComponentNgFactory, ɵbNgFactory$2, QueryConditionComponentNgFactory, OrganizationSelectorComponentNgFactory, GridOrganizationSelectorComponentNgFactory, View_QuerySolutionComponent_0, RenderType_QuerySolutionComponent, ɵcNgFactory$2, ɵeNgFactory$2, ProcessSelectorComponentNgFactory$1, WfWorkitemHandleComponentNgFactory, UserHelperComponentNgFactory, TaskAssignComponentNgFactory, TaskSignaddComponentNgFactory, TaskTransferComponentNgFactory, ɵaNgFactory$2, FilterRowComponentNgFactory, FilterTextboxComponentNgFactory, FilterCheckboxComponentNgFactory, ConditionEditorComponentNgFactory, FilterDatalistComponentNgFactory, FilterRowPanelComponentNgFactory, FilterRowEditorComponentNgFactory, FilterSelectComponentNgFactory, ɵdNgFactory$1, ɵfNgFactory$1, ɵgNgFactory$1, ɵhNgFactory$1, ɵiNgFactory$2, ɵbNgFactory$3, ɵcNgFactory$3, ɵdNgFactory$2, ɵeNgFactory$3, ɵfNgFactory$2, ɵgNgFactory$2, ɵhNgFactory$2, BatchEditDialogComponentNgFactory, ResultConfirmComponentNgFactory, DiscussionPersonnelComponentNgFactory, MultiDownloadInfoComponentNgFactory, PreviewTextboxComponentNgFactory, PreviewComboListComponentNgFactory, DatagridSettingsComponentNgFactory, SimpleColumnsComponentNgFactory, NewSchemeComponentNgFactory, SchemeListComponentNgFactory, NewHeaderFormComponentNgFactory, SetColumnsComponentNgFactory, PreviewMultiHeadersComponentNgFactory, FEPageModalComponentNgFactory, FEModalBackdropComponentNgFactory, ɵaNgFactory$3, FeatureEditorComponentNgFactory, ConvertorService, SolutionService, StateService, QueryConditionModule, BsModalService, ModalModule, LocaleService, FARRIS_LOCAL_CUSTOM_DATA, LocaleModule, View_FarrisSectionComponent_0, RenderType_FarrisSectionComponent, View_ResponseToolbarComponent_0, RenderType_ResponseToolbarComponent, View_DatagridComponent_0, RenderType_DatagridComponent, DialogService$1, FarrisDialogModule, View_TextComponent_0, RenderType_TextComponent, NumberHelperService, NumberHelperModule, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent, View_ComboLookupComponent_0, RenderType_ComboLookupComponent, View_NumberSpinnerComponent_0, RenderType_NumberSpinnerComponent, RTL, LocalizationService$1, PositioningService, ComponentLoaderFactory, PaginationService$1, PaginationModule, PopoverConfig, PopoverModule, ColumnFormatService, DataColumnModule, PopupService, POPUP_CONTAINER, PopupModule, WindowContainerService, WindowService, WfApprovalLogsService, WfApprovalLogsModule, FarrisContextMenuService, FarrisContextMenuModule, ResizeService, QuerySolutionService, FilterConditionModule, ResizeBatchService, ResizeSensorModule, TaskCommentService, TaskCommentUIState, TaskCommentViewModel, I18nService$3, TaskCommentRepository, WFCommentModule, UploadServerService, FFileUploaderService, FFileUploadModule, FFileUploadAPIServiceToken, PerfectScrollbarModule, FAreaResponseModule, DataTableModule, DatalistModule, LayoutModule$1, FDropdownDirectiveTypeModule, SearchBoxModule, FilterPanelModule, TaskImplApiModule, WfSignModule, EnumEditorModule, FilterModule, SorterModule, ProgressModule, ProgressStepModule, OrganizationSelectorModule, FarrisPanelModule, TreeModule;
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
            KendoBindingModule = module.KendoBindingModule;
            SectionComponentRefDirective = module.SectionComponentRefDirective;
            FarrisDatagridUseBindingDataDirective = module.FarrisDatagridUseBindingDataDirective;
            EditableDirective = module.EditableDirective;
            FarrisDataGridEndEditDirective = module.FarrisDataGridEndEditDirective;
            FarrisDataGridRemoteSummaryDirective = module.FarrisDataGridRemoteSummaryDirective;
            DatagridComponentRefDirective = module.DatagridComponentRefDirective;
            ToolbarUsabilityPipe = module.ToolbarUsabilityPipe;
            ToolbarVisibilityPipe = module.ToolbarVisibilityPipe;
            FarrisQuerySolutionEventBindDirective = module.FarrisQuerySolutionEventBindDirective;
            InputEndEditDirective = module.InputEndEditDirective;
            ComboLookupComponentRefDirective = module.ComboLookupComponentRefDirective;
            ComboLookupDataMappingDirective = module.ComboLookupDataMappingDirective;
            NumberSpinnerComponentRefDirective = module.NumberSpinnerComponentRefDirective;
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
            TextareaAutoSizeDirective = module.TextareaAutoSizeDirective;
            TextareaWordcountDirective = module.TextareaWordcountDirective;
            TextareaZoomDirective = module.TextareaZoomDirective;
            TextareaCommentsDirective = module.TextareaCommentsDirective;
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
        }, function (module) {
            switchMap = module.switchMap;
            catchError = module.catchError;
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
            BasePathService = module.BasePathService;
            GSPFrameworkCommonService = module.GSPFrameworkCommonService;
            resolveBasePath = module.resolveBasePath;
            FarrisRTFModule = module.FarrisRTFModule;
        }, function (module) {
            Declaration = module.Declaration;
            NgCommand = module.NgCommand;
            ViewModel = module.ViewModel;
            NgField = module.NgField;
            NgEntity = module.NgEntity;
            Entity = module.Entity;
            NgObject = module.NgObject;
            NgList = module.NgList;
            EntityList = module.EntityList;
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
            NgDeclaration = module.NgDeclaration;
            NgAction = module.NgAction;
            FARRIS_DEVKIT_FRAME_PROVIDERS = module.FARRIS_DEVKIT_FRAME_PROVIDERS;
            FRAME_ID = module.FRAME_ID;
            BindingData = module.BindingData;
            Repository = module.Repository;
            NAMESPACE = module.NAMESPACE;
            FORM_METADATA_ID_TOKEN = module.FORM_METADATA_ID_TOKEN;
            TranslateToken = module.TranslateToken;
            ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN = module.ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN;
            FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS = module.FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS;
            FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS = module.FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS;
            FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS = module.FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS;
            FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS = module.FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS;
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
            FrameContext = module.FrameContext;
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
            ViewRuleRegistry = module.ViewRuleRegistry;
            FORM_RULE_RESOLVERS_TOKEN = module.FORM_RULE_RESOLVERS_TOKEN;
            BindingDataFormRuleResolver = module.BindingDataFormRuleResolver;
            ExpressionFormRuleResolver = module.ExpressionFormRuleResolver;
            StateMachineFormRuleResolver = module.StateMachineFormRuleResolver;
            StaticFormRuleResolver = module.StaticFormRuleResolver;
            UIStateFormRuleResolver = module.UIStateFormRuleResolver;
            FormRuleResolverRegistry = module.FormRuleResolverRegistry;
            FormRuleResolverService = module.FormRuleResolverService;
            FormRuleDependencyRegistry = module.FormRuleDependencyRegistry;
            FormElementRegistry = module.FormElementRegistry;
            EFFECTOR_TOKEN = module.EFFECTOR_TOKEN;
            RepositoryEffector = module.RepositoryEffector;
            UIStateEffector = module.UIStateEffector;
            ReadonlyEffector = module.ReadonlyEffector;
            DependencyEffector = module.DependencyEffector;
            RelativeEffector = module.RelativeEffector;
            ValidateEffector = module.ValidateEffector;
            RequiredEffector = module.RequiredEffector;
            VisibleEffector = module.VisibleEffector;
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
            EventsEmitter = module.EventsEmitter;
            BindingPathParser = module.BindingPathParser;
            FORM_ELEMENT_FILTERS_TOKEN = module.FORM_ELEMENT_FILTERS_TOKEN;
            BindingDataEventFormElementFilter = module.BindingDataEventFormElementFilter;
            StateChangeEventFormElementFilter = module.StateChangeEventFormElementFilter;
            StateMachineChangeFormElementFilter = module.StateMachineChangeFormElementFilter;
            ExpressionResultChangeEventFormElementFilter = module.ExpressionResultChangeEventFormElementFilter;
            FormElementFilterRegistry = module.FormElementFilterRegistry;
            FormElementFilterService = module.FormElementFilterService;
            ViewTracker = module.ViewTracker;
            VIEW_RULE_EFFECTOR_TOKEN = module.VIEW_RULE_EFFECTOR_TOKEN;
            ReadonlyViewRuleEffector = module.ReadonlyViewRuleEffector;
            RequiredViewRuleEffector = module.RequiredViewRuleEffector;
            VisibleViewRuleEffector = module.VisibleViewRuleEffector;
            ViewRuleEffectorRegistry = module.ViewRuleEffectorRegistry;
            ViewRuleEngine = module.ViewRuleEngine;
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
            CardDataService = module.CardDataService;
            StateMachineService = module.StateMachineService;
            DialogService = module.DialogService;
            CommandService = module.CommandService;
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
            FormMessageService = module.FormMessageService;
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
            BeActionService = module.BeActionService;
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
            WEBAPI_PREFIX_TOKEN = module.WEBAPI_PREFIX_TOKEN;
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
            TextAreaDirective = module.TextAreaDirective;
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
            NumberSpinnerComponent = module.NumberSpinnerComponent;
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
            WfTaskHandlerService = module.WfTaskHandlerService;
            TaskService = module.TaskService;
            I18nService$2 = module.I18nService;
            WfTaskHandlerModule = module.WfTaskHandlerModule;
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
            View_NumberSpinnerComponent_0 = module.View_NumberSpinnerComponent_0;
            RenderType_NumberSpinnerComponent = module.RenderType_NumberSpinnerComponent;
        }, function (module) {
            RTL = module.RTL;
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
                return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheatdevicefromz/i18n/'), '.json' + versionSuffix);
            }
            var lang = { "zh-CHS": { "button-add": "新增", "button-view": "查看", "button-approve": "提交审批", "button-cancel-approve": "取消提交审批", "button-delete": "删除", "QueryScheme/query-scheme-1/cef0aab1-70e4-4612-b3bc-21957887545d": "安装位置", "QueryScheme/query-scheme-1/cef0aab1-70e4-4612-b3bc-21957887545d/placeHolder": "", "QueryScheme/query-scheme-1/3cfa60bc-7329-4366-9078-ff46fea43535": "工作中心", "QueryScheme/query-scheme-1/3cfa60bc-7329-4366-9078-ff46fea43535/placeHolder": "", "momInstallationSitePlace_cef0aab1_53r3": "安装位置", "momLationSiteJob_3cfa60bc_7xmr": "工作中心", "momEquipment_fce0a42a_fhg7": "炉型", "GridField/momEquipment_fce0a42a_fhg7/enumData/0": "正火", "GridField/momEquipment_fce0a42a_fhg7/enumData/1": "淬火", "GridField/momEquipment_fce0a42a_fhg7/enumData/2": "回火", "GridField/momEquipment_fce0a42a_fhg7/enumData/3": "退火", "root-component": "", "root-layout": "", "query-scheme-section": "", "Section/query-scheme-section/mainTitle": "主标题", "Section/query-scheme-section/subTitle": "", "query-scheme-1": "默认筛选方案", "QueryScheme/query-scheme-1/filterText": "筛选", "QueryScheme/query-scheme-1/0100f19d-08ea-4d62-b359-d7e5b2dbd79c": "主键", "QueryScheme/query-scheme-1/0100f19d-08ea-4d62-b359-d7e5b2dbd79c/placeHolder": "", "QueryScheme/query-scheme-1/9f35b420-349d-4700-be9f-d5bfcfd2a9ee": "版本", "QueryScheme/query-scheme-1/9f35b420-349d-4700-be9f-d5bfcfd2a9ee/placeHolder": "", "QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0": "状态", "QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/placeHolder": "", "QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing": "制单", "QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval": "提交审批", "QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved": "审批通过", "QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed": "审批不通过", "QueryScheme/query-scheme-1/3f10af48-ad8f-4da3-a430-c8a7f2162135": "流程实例", "QueryScheme/query-scheme-1/3f10af48-ad8f-4da3-a430-c8a7f2162135/placeHolder": "", "QueryScheme/query-scheme-1/7de89932-8422-4bb8-9e33-2be945bcab9c": "设备编号", "QueryScheme/query-scheme-1/7de89932-8422-4bb8-9e33-2be945bcab9c/placeHolder": "", "QueryScheme/query-scheme-1/14b39f0e-e55e-4e09-ac65-43d5ba81acc2": "设备名称", "QueryScheme/query-scheme-1/14b39f0e-e55e-4e09-ac65-43d5ba81acc2/placeHolder": "", "QueryScheme/query-scheme-1/9d1e9497-e568-4e35-b414-24f7114fff3a": "规格型号", "QueryScheme/query-scheme-1/9d1e9497-e568-4e35-b414-24f7114fff3a/placeHolder": "", "QueryScheme/query-scheme-1/be25afeb-0481-4881-9908-ce35ddb6ffcd": "类型编号", "QueryScheme/query-scheme-1/be25afeb-0481-4881-9908-ce35ddb6ffcd/placeHolder": "", "QueryScheme/query-scheme-1/ffc7a563-f85c-410a-917c-e40b8a636a17": "类型名称", "QueryScheme/query-scheme-1/ffc7a563-f85c-410a-917c-e40b8a636a17/placeHolder": "", "QueryScheme/query-scheme-1/4361f2ec-6bcd-4c4c-a0f1-a0ac12e922e1": "设备主次", "QueryScheme/query-scheme-1/4361f2ec-6bcd-4c4c-a0f1-a0ac12e922e1/placeHolder": "", "QueryScheme/query-scheme-1/70db1784-d6d5-478c-9adb-af63a6be6b94": "功能位置", "QueryScheme/query-scheme-1/70db1784-d6d5-478c-9adb-af63a6be6b94/placeHolder": "", "QueryScheme/query-scheme-1/1f2e5304-90c5-4c22-bea8-ac1e4393fd9b": "安装地点", "QueryScheme/query-scheme-1/1f2e5304-90c5-4c22-bea8-ac1e4393fd9b/placeHolder": "", "QueryScheme/query-scheme-1/72788e6b-158e-4674-a388-0b1c091af8cc": "所属车间", "QueryScheme/query-scheme-1/72788e6b-158e-4674-a388-0b1c091af8cc/placeHolder": "", "QueryScheme/query-scheme-1/85dc0464-53fc-4ef1-9cab-41f957de3dd4": "主键", "QueryScheme/query-scheme-1/85dc0464-53fc-4ef1-9cab-41f957de3dd4/placeHolder": "", "QueryScheme/query-scheme-1/4997c4e9-1d97-4682-adf0-2f2f3808952e": "工厂名称", "QueryScheme/query-scheme-1/4997c4e9-1d97-4682-adf0-2f2f3808952e/placeHolder": "", "QueryScheme/query-scheme-1/30ac565a-eb5f-4e59-940b-09749da75eb1": "分管部门", "QueryScheme/query-scheme-1/30ac565a-eb5f-4e59-940b-09749da75eb1/placeHolder": "", "QueryScheme/query-scheme-1/89ca1621-ef76-4123-956f-1667a46c1b0d": "供货商", "QueryScheme/query-scheme-1/89ca1621-ef76-4123-956f-1667a46c1b0d/placeHolder": "", "QueryScheme/query-scheme-1/85d3a2e2-c4b1-45ec-834d-628cd708a35d": "生产日期", "QueryScheme/query-scheme-1/85d3a2e2-c4b1-45ec-834d-628cd708a35d/placeHolder": "", "QueryScheme/query-scheme-1/575a7197-9795-4a5a-ba36-5fe6375d768e": "设备状态", "QueryScheme/query-scheme-1/575a7197-9795-4a5a-ba36-5fe6375d768e/placeHolder": "", "QueryScheme/query-scheme-1/e763a7bf-3183-426d-8b39-b3645fb4e9bc": "数据当前操作状态", "QueryScheme/query-scheme-1/e763a7bf-3183-426d-8b39-b3645fb4e9bc/placeHolder": "", "QueryScheme/query-scheme-1/9404453f-9075-4a13-a651-13a3b883ab30": "备用字段2", "QueryScheme/query-scheme-1/9404453f-9075-4a13-a651-13a3b883ab30/placeHolder": "", "QueryScheme/query-scheme-1/31a8e41f-27a3-445d-bcf7-bd4d7db9a426": "备用字段3", "QueryScheme/query-scheme-1/31a8e41f-27a3-445d-bcf7-bd4d7db9a426/placeHolder": "", "QueryScheme/query-scheme-1/6d846226-96a0-4d3e-b16e-e3167a03f1bb": "备用字段4", "QueryScheme/query-scheme-1/6d846226-96a0-4d3e-b16e-e3167a03f1bb/placeHolder": "", "QueryScheme/query-scheme-1/ea092493-14cf-41c8-8779-91f8652af22c": "备用字段5", "QueryScheme/query-scheme-1/ea092493-14cf-41c8-8779-91f8652af22c/placeHolder": "", "QueryScheme/query-scheme-1/f4cbf150-d51d-49c9-b60e-0ca69a8c432b": "备用字段6", "QueryScheme/query-scheme-1/f4cbf150-d51d-49c9-b60e-0ca69a8c432b/placeHolder": "", "QueryScheme/query-scheme-1/ba68ffc2-e52f-44ed-857c-2bcf9b07139e": "备用字段7", "QueryScheme/query-scheme-1/ba68ffc2-e52f-44ed-857c-2bcf9b07139e/placeHolder": "", "QueryScheme/query-scheme-1/900bf8dc-1ce0-49b8-84ae-bd98ae0e0de4": "备用字段8", "QueryScheme/query-scheme-1/900bf8dc-1ce0-49b8-84ae-bd98ae0e0de4/placeHolder": "", "QueryScheme/query-scheme-1/e3065734-e1b9-4a99-bc54-0c23ad259816": "备用字段9", "QueryScheme/query-scheme-1/e3065734-e1b9-4a99-bc54-0c23ad259816/placeHolder": "", "QueryScheme/query-scheme-1/4aeb19b1-4c95-41e6-a54e-16d6bc2597a8": "备用字段10", "QueryScheme/query-scheme-1/4aeb19b1-4c95-41e6-a54e-16d6bc2597a8/placeHolder": "", "QueryScheme/query-scheme-1/4d58cbc7-cbd0-415b-b9b5-2dd85c02e3d8": "创建人", "QueryScheme/query-scheme-1/4d58cbc7-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder": "", "QueryScheme/query-scheme-1/4d58cbc7-1961-459e-8e08-c613ea144d1c": "创建时间", "QueryScheme/query-scheme-1/4d58cbc7-1961-459e-8e08-c613ea144d1c/placeHolder": "", "QueryScheme/query-scheme-1/4d58cbc7-db7d-4441-a911-2d11ca7e8a44": "最后修改人", "QueryScheme/query-scheme-1/4d58cbc7-db7d-4441-a911-2d11ca7e8a44/placeHolder": "", "QueryScheme/query-scheme-1/4d58cbc7-495b-4f29-a8fa-30644dd72fe6": "最后修改时间", "QueryScheme/query-scheme-1/4d58cbc7-495b-4f29-a8fa-30644dd72fe6/placeHolder": "", "QueryScheme/query-scheme-1/ad43240e-dc27-4d99-9425-451e194bcd3b": "是否弃用(0:否，1: 是)", "QueryScheme/query-scheme-1/ad43240e-dc27-4d99-9425-451e194bcd3b/placeHolder": "", "QueryScheme/query-scheme-1/14656e75-63f1-4d69-abe4-353de08f292f": "数据状态(0:有效，1:无效)", "QueryScheme/query-scheme-1/14656e75-63f1-4d69-abe4-353de08f292f/placeHolder": "", "QueryScheme/query-scheme-1/3041b0d6-c4c4-41c6-b6cb-292c9f31177c": "所属车间组织", "QueryScheme/query-scheme-1/3041b0d6-c4c4-41c6-b6cb-292c9f31177c/placeHolder": "", "QueryScheme/query-scheme-1/6ba52a56-4ae4-4244-9648-b29551880181": "ID", "QueryScheme/query-scheme-1/6ba52a56-4ae4-4244-9648-b29551880181/placeHolder": "", "QueryScheme/query-scheme-1/0570af02-231d-47a0-b1c8-5566231aade0": "编号", "QueryScheme/query-scheme-1/0570af02-231d-47a0-b1c8-5566231aade0/placeHolder": "", "QueryScheme/query-scheme-1/884da61c-a7a0-4717-9ad0-597a71b7be98": "名称", "QueryScheme/query-scheme-1/884da61c-a7a0-4717-9ad0-597a71b7be98/placeHolder": "", "QueryScheme/query-scheme-1/6f7921ff-b2b6-4ff2-bcc4-5c4d5534d02c": "父节点字段", "QueryScheme/query-scheme-1/6f7921ff-b2b6-4ff2-bcc4-5c4d5534d02c/placeHolder": "", "QueryScheme/query-scheme-1/6f7921ff-f606-4999-ae4a-1357b2970daa": "顺序号", "QueryScheme/query-scheme-1/6f7921ff-f606-4999-ae4a-1357b2970daa/placeHolder": "", "QueryScheme/query-scheme-1/6f7921ff-09d1-42ed-9cd0-b823d9098a5d": "级数", "QueryScheme/query-scheme-1/6f7921ff-09d1-42ed-9cd0-b823d9098a5d/placeHolder": "", "QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f": "是否明细", "QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f/placeHolder": "", "QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f/control/enumValues/true": "true", "QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f/control/enumValues/false": "false", "QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64": "逻辑删除", "QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64/placeHolder": "", "QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64/control/enumValues/true": "true", "QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64/control/enumValues/false": "false", "QueryScheme/query-scheme-1/af916bf7-dfe1-4a95-8c29-84fc89c8c256": "设备更新人", "QueryScheme/query-scheme-1/af916bf7-dfe1-4a95-8c29-84fc89c8c256/placeHolder": "", "QueryScheme/query-scheme-1/8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5": "关联产线管理", "QueryScheme/query-scheme-1/8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5/placeHolder": "", "QueryScheme/query-scheme-1/7026ff8b-74f8-4378-a8b5-80f71d47d693": "主键", "QueryScheme/query-scheme-1/7026ff8b-74f8-4378-a8b5-80f71d47d693/placeHolder": "", "QueryScheme/query-scheme-1/7be7cd48-eefe-4065-bfc5-fd539f20678e": "产线名称", "QueryScheme/query-scheme-1/7be7cd48-eefe-4065-bfc5-fd539f20678e/placeHolder": "", "QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748": "启用状态", "QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748/placeHolder": "", "QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748/control/enumValues/0": "启用", "QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748/control/enumValues/1": "禁用", "QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf": "炉型", "QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/placeHolder": "", "QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/0": "正火", "QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/1": "淬火", "QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/2": "回火", "QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/3": "退火", "QueryScheme/query-scheme-1/31218955-c75b-4091-890d-c12bcc3dcc4f": "设备尺寸", "QueryScheme/query-scheme-1/31218955-c75b-4091-890d-c12bcc3dcc4f/placeHolder": "", "QueryScheme/query-scheme-1/8c35a4e8-92e5-4ab6-8068-03fae6a373cd": "热处理长度", "QueryScheme/query-scheme-1/8c35a4e8-92e5-4ab6-8068-03fae6a373cd/placeHolder": "", "QueryScheme/query-scheme-1/b7979d0b-7504-46f5-8a04-629e3c4ed5a2": "热处理高度", "QueryScheme/query-scheme-1/b7979d0b-7504-46f5-8a04-629e3c4ed5a2/placeHolder": "", "QueryScheme/query-scheme-1/9a0f74b0-16e9-43f8-8fe2-1e1c623fa63e": "热处理宽度", "QueryScheme/query-scheme-1/9a0f74b0-16e9-43f8-8fe2-1e1c623fa63e/placeHolder": "", "QueryScheme/query-scheme-1/97ba8190-f007-4308-b9e6-c29ef0f33e46": "最大可承重", "QueryScheme/query-scheme-1/97ba8190-f007-4308-b9e6-c29ef0f33e46/placeHolder": "", "page-header": "", "header-nav": "", "header-title-container": "", "page-header-title": "", "title": "热处理设备", "page-header-toolbar": "", "button-edit": "编辑", "page-main": "", "data-grid-component-ref": "", "modalcontainer_8082": "", "data-grid-component": "", "data-grid-section": "", "Section/data-grid-section/mainTitle": "", "Section/data-grid-section/subTitle": "", "dataGrid": "", "DataGrid/dataGrid/lineNumberTitle": "", "DataGrid/dataGrid/OperateEditButton": "编辑", "DataGrid/dataGrid/OperateDeleteButton": "删除", "DataGrid/dataGrid/OperateColumn": "操作", "momBy10_4aeb19b1_e3oa": "炉型", "momEnableStatus_7f5a0041_8hj7": "启用状态", "GridField/momEnableStatus_7f5a0041_8hj7/enumData/0": "启用", "GridField/momEnableStatus_7f5a0041_8hj7/enumData/1": "禁用", "momEquipmentName_14b39f0e_lv9k": "设备名称", "momEquipmentNumber_7de89932_1ev1": "设备编号", "momEquipmentSize_31218955_lw30": "设备尺寸", "momMaxiWeighing_97ba8190_1pvu": "最大可承重", "momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_bb7c1871_k824": "班组名称", "momLationSiteJob_MomLationSiteJob_MomWorkCenterName_bd2afed0_760i": "工作中心名称", "momHeatLength_8c35a4e8_w8uu": "热处理长度", "momHeatHeight_b7979d0b_n0lk": "热处理高度", "momHeatWidth_9a0f74b0_7vz7": "热处理宽度", "momRemarks_4bd74698_z8f5": "备注", "modalcontainer_8082_dgyjyheatdevicefromt_button-add": "新增", "modalcontainer_8082_dgyjyheatdevicefromt_button-edit": "编辑", "modalcontainer_8082_dgyjyheatdevicefromt_button-approve": "提交审批", "modalcontainer_8082_dgyjyheatdevicefromt_button-cancel-approve": "取消提交审批", "modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momEquipment_b0af8dfa_86bo/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_momInstallationSitePlace_74fe379e_papf": "安装位置", "modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momInstallationSitePlace_74fe379e_papf/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_momLationSiteJob_e98f0990_xb5w": "工作中心", "modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momLationSiteJob_e98f0990_xb5w/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_momEquipment_b0af8dfa_86bo": "炉型", "modalcontainer_8082_dgyjyheatdevicefromt_EnumField/momEquipment_b0af8dfa_86bo/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_EnumField/momEquipment_b0af8dfa_86bo/enumData/0": "正火", "modalcontainer_8082_dgyjyheatdevicefromt_EnumField/momEquipment_b0af8dfa_86bo/enumData/1": "淬火", "modalcontainer_8082_dgyjyheatdevicefromt_EnumField/momEquipment_b0af8dfa_86bo/enumData/2": "回火", "modalcontainer_8082_dgyjyheatdevicefromt_EnumField/momEquipment_b0af8dfa_86bo/enumData/3": "退火", "modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momEquipmentSize_a3453a22_5vln/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momEquipmentSize_a3453a22_5vln/dialogTitle": "", "modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momBy10_654e9973_fylp/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_root-component": "", "modalcontainer_8082_dgyjyheatdevicefromt_root-layout": "", "modalcontainer_8082_dgyjyheatdevicefromt_page-header": "", "modalcontainer_8082_dgyjyheatdevicefromt_header-nav": "", "modalcontainer_8082_dgyjyheatdevicefromt_header-title-container": "", "modalcontainer_8082_dgyjyheatdevicefromt_page-header-title": "", "modalcontainer_8082_dgyjyheatdevicefromt_title": "热处理设备维护", "modalcontainer_8082_dgyjyheatdevicefromt_page-header-toolbar": "", "modalcontainer_8082_dgyjyheatdevicefromt_button-save": "保存", "modalcontainer_8082_dgyjyheatdevicefromt_button-cancel": "取消", "modalcontainer_8082_dgyjyheatdevicefromt_main-container": "", "modalcontainer_8082_dgyjyheatdevicefromt_like-card-container": "", "modalcontainer_8082_dgyjyheatdevicefromt_basic-form-component-ref": "", "modalcontainer_8082_dgyjyheatdevicefromt_basic-form-component": "", "modalcontainer_8082_dgyjyheatdevicefromt_basic-form-section": "", "modalcontainer_8082_dgyjyheatdevicefromt_Section/basic-form-section/mainTitle": "基本信息", "modalcontainer_8082_dgyjyheatdevicefromt_Section/basic-form-section/subTitle": "", "modalcontainer_8082_dgyjyheatdevicefromt_basic-form-layout": "", "modalcontainer_8082_dgyjyheatdevicefromt_momEquipmentNumber_b5dcc878_ajv3": "设备编号", "modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momEquipmentNumber_b5dcc878_ajv3/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_momEquipmentName_92359b1f_hqez": "设备名称", "modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momEquipmentName_92359b1f_hqez/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_momBy10_654e9973_fylp": "炉型", "modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momBy10_654e9973_fylp/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momBy10_654e9973_fylp/dialogTitle": "", "modalcontainer_8082_dgyjyheatdevicefromt_momEquipmentSize_a3453a22_5vln": "炉型尺寸", "modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momEquipmentSize_a3453a22_5vln/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4": "工作中心", "modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/dialogTitle": "", "modalcontainer_8082_dgyjyheatdevicefromt_momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla": "安装位置", "modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/dialogTitle": "", "modalcontainer_8082_dgyjyheatdevicefromt_momHeatLength_03b6c777_o2ru": "热处理长度", "modalcontainer_8082_dgyjyheatdevicefromt_NumberSpinner/momHeatLength_03b6c777_o2ru/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_momHeatHeight_5e30170b_jn5f": "热处理高度", "modalcontainer_8082_dgyjyheatdevicefromt_NumberSpinner/momHeatHeight_5e30170b_jn5f/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_momHeatWidth_4b0c944d_pcl3": "热处理宽度", "modalcontainer_8082_dgyjyheatdevicefromt_NumberSpinner/momHeatWidth_4b0c944d_pcl3/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_momMaxiWeighing_8ceb0ab2_xfas": "最大可承重", "modalcontainer_8082_dgyjyheatdevicefromt_NumberSpinner/momMaxiWeighing_8ceb0ab2_xfas/placeHolder": "", "modalcontainer_8082_dgyjyheatdevicefromt_momRemarks_1d5e26d8_t62p": "备注", "modalcontainer_8082_dgyjyheatdevicefromt_MultiTextBox/momRemarks_1d5e26d8_t62p/placeHolder": "" } };
            var scope = "";
            var LangPipe = /** @class */ (function () {
                function LangPipe(translate, http) {
                    this.translate = translate;
                    this.http = http;
                }
                LangPipe.prototype.transform = function (key, langCode, defaultValue, useScope) {
                    if (useScope === true && scope) {
                        key = scope + "_" + key;
                    }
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
                LangService.prototype.transform = function (key, langCode, defaultValue, useScope) {
                    if (useScope === true && scope) {
                        key = scope + "_" + key;
                    }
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
                        var httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/version.json?v=" + new Date().getTime()).pipe(switchMap(function (data) {
                            var currentVersion = null;
                            if (data instanceof Array) {
                                var versionKey_1 = "dgyjyheatdevicefromz/" + langCode + ".json";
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

            var ɵ0 = { type: 'string' };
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
                RootViewmodel.prototype.submitWithBizDefKey1 = function (commandParam) { return; };
                RootViewmodel.prototype.cancelSubmitWithDataId1 = function (commandParam) { return; };
                RootViewmodel.prototype.rootviewmodelopenDialog1 = function (commandParam) { return; };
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
                            pageIndex: ''
                        },
                        paramDescriptions: {
                            filter: { type: 'string' },
                            sort: { type: 'string' },
                            pageSize: { type: 'int' },
                            pageIndex: { type: 'int' }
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
                            ids: '{UISTATE~/#{data-grid-component}/ids}'
                        },
                        paramDescriptions: {
                            ids: { type: 'decimal' }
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
                            params: '{"action":"LoadAndAdd1"}'
                        },
                        paramDescriptions: {
                            url: { type: 'string' },
                            params: { type: 'string' }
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
                            idToView: '{DATA~/#{data-grid-component}/id}'
                        },
                        paramDescriptions: {
                            url: { type: 'string' },
                            params: { type: 'string' },
                            idToView: { type: 'string' }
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
                            id: '{DATA~/#{data-grid-component}/id}'
                        },
                        paramDescriptions: {
                            id: ɵ0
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
                        name: 'submitWithBizDefKey1',
                        params: {
                            dataId: '{DATA~/#{data-grid-component}/id}',
                            bizDefKey: '',
                            action: ''
                        },
                        paramDescriptions: {
                            dataId: { type: 'string' },
                            bizDefKey: { type: 'string' },
                            action: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "submitWithBizDefKey1", null);
                __decorate([
                    NgCommand({
                        name: 'cancelSubmitWithDataId1',
                        params: {
                            dataId: '{DATA~/#{data-grid-component}/id}',
                            bizDefKey: '',
                            action: ''
                        },
                        paramDescriptions: {
                            dataId: { type: 'string' },
                            bizDefKey: { type: 'string' },
                            action: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "cancelSubmitWithDataId1", null);
                __decorate([
                    NgCommand({
                        name: 'rootviewmodelopenDialog1',
                        params: {
                            config: '{"title":"热处理设备维护","cancelChanges":true}',
                            modalId: 'modalcontainer_8082',
                            params: '{"action":"LoadAndEdit1", "id":"{DATA~/#{data-grid-component}/id}"}'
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
                RootViewmodel = __decorate([
                    Injectable()
                ], RootViewmodel);
                return RootViewmodel;
            }(ViewModel));

            var SbcnxqEntity = /** @class */ (function (_super) {
                __extends(SbcnxqEntity, _super);
                function SbcnxqEntity() {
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
                ], SbcnxqEntity.prototype, "id", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'ParentID',
                        dataField: 'parentID',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'ParentID',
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
                ], SbcnxqEntity.prototype, "parentID", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MominfoCode',
                        dataField: 'mominfoCode',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MominfoCode',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "mominfoCode", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomInfoName',
                        dataField: 'momInfoName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInfoName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momInfoName", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomInfoMaterial1',
                        dataField: 'momInfoMaterial1',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInfoMaterial1',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momInfoMaterial1", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomInfoMaterial12',
                        dataField: 'momInfoMaterial12',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInfoMaterial12',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momInfoMaterial12", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomWalkThickness1',
                        dataField: 'momWalkThickness1',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWalkThickness1',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momWalkThickness1", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomWalkThickness2',
                        dataField: 'momWalkThickness2',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWalkThickness2',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momWalkThickness2", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDiameter1',
                        dataField: 'momDiameter1',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDiameter1',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momDiameter1", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDiameter2',
                        dataField: 'momDiameter2',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDiameter2',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momDiameter2", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBendingRa',
                        dataField: 'momBendingRa',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBendingRa',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momBendingRa", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBendingAn',
                        dataField: 'momBendingAn',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBendingAn',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momBendingAn", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomStatisticalDi',
                        dataField: 'momStatisticalDi',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomStatisticalDi',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momStatisticalDi", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomTactTime',
                        dataField: 'momTactTime',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomTactTime',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momTactTime", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomRemarks',
                        dataField: 'momRemarks',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomRemarks',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momRemarks", void 0);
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
                ], SbcnxqEntity.prototype, "momBy1", void 0);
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
                ], SbcnxqEntity.prototype, "momBy2", void 0);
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
                ], SbcnxqEntity.prototype, "momBy3", void 0);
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
                ], SbcnxqEntity.prototype, "momBy4", void 0);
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
                ], SbcnxqEntity.prototype, "momBy5", void 0);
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
                ], SbcnxqEntity.prototype, "momBy6", void 0);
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
                ], SbcnxqEntity.prototype, "momBy7", void 0);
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
                ], SbcnxqEntity.prototype, "momBy8", void 0);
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
                ], SbcnxqEntity.prototype, "momBy9", void 0);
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
                ], SbcnxqEntity.prototype, "momBy10", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomCreateEdit',
                        dataField: 'momCreateEdit',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomCreateEdit',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momCreateEdit", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomlsAbandon',
                        dataField: 'momlsAbandon',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomlsAbandon',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momlsAbandon", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDataState',
                        dataField: 'momDataState',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDataState',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momDataState", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomWorkOrder',
                        dataField: 'momWorkOrder',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWorkOrder',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momWorkOrder", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomWalkThickness1UP',
                        dataField: 'momWalkThickness1UP',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWalkThickness1UP',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momWalkThickness1UP", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomWalkThickness2UP',
                        dataField: 'momWalkThickness2UP',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWalkThickness2UP',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momWalkThickness2UP", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDiameter1UP',
                        dataField: 'momDiameter1UP',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDiameter1UP',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momDiameter1UP", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDiameter2UP',
                        dataField: 'momDiameter2UP',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDiameter2UP',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momDiameter2UP", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomTactTimeUP',
                        dataField: 'momTactTimeUP',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomTactTimeUP',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momTactTimeUP", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomMaximumlen1',
                        dataField: 'momMaximumlen1',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomMaximumlen1',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momMaximumlen1", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomMaximumlen2',
                        dataField: 'momMaximumlen2',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomMaximumlen2',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momMaximumlen2", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomMinimumlen1',
                        dataField: 'momMinimumlen1',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomMinimumlen1',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momMinimumlen1", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomMinimumlen2',
                        dataField: 'momMinimumlen2',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomMinimumlen2',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SbcnxqEntity.prototype, "momMinimumlen2", void 0);
                SbcnxqEntity = __decorate([
                    NgEntity({
                        originalCode: "sbcnxq",
                        nodeCode: "sbcnxqs"
                    })
                ], SbcnxqEntity);
                return SbcnxqEntity;
            }(Entity));

            var BillState6b23Entity = /** @class */ (function (_super) {
                __extends(BillState6b23Entity, _super);
                function BillState6b23Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'BillState',
                        dataField: 'billState',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: 'Billing',
                        path: 'BillStatus.BillState',
                    }),
                    __metadata("design:type", Object)
                ], BillState6b23Entity.prototype, "billState", void 0);
                BillState6b23Entity = __decorate([
                    NgEntity({
                        originalCode: "BillStatus",
                        nodeCode: "billStatus"
                    })
                ], BillState6b23Entity);
                return BillState6b23Entity;
            }(Entity));

            var ProcessInstance3f10Entity = /** @class */ (function (_super) {
                __extends(ProcessInstance3f10Entity, _super);
                function ProcessInstance3f10Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'ProcessInstance',
                        dataField: 'processInstance',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'ProcessInstance.ProcessInstance',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], ProcessInstance3f10Entity.prototype, "processInstance", void 0);
                ProcessInstance3f10Entity = __decorate([
                    NgEntity({
                        originalCode: "ProcessInstance",
                        nodeCode: "processInstance"
                    })
                ], ProcessInstance3f10Entity);
                return ProcessInstance3f10Entity;
            }(Entity));

            var GCJMSYMGCGL7278Entity = /** @class */ (function (_super) {
                __extends(GCJMSYMGCGL7278Entity, _super);
                function GCJMSYMGCGL7278Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'MomWorkshop',
                        dataField: 'momWorkshop',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWorkshop.MomWorkshop',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], GCJMSYMGCGL7278Entity.prototype, "momWorkshop", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'ID',
                        dataField: 'momWorkshop_ID',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWorkshop.MomWorkshop_ID',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], GCJMSYMGCGL7278Entity.prototype, "momWorkshop_ID", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomFactoryName',
                        dataField: 'momWorkshop_MomFactoryName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWorkshop.MomWorkshop_MomFactoryName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], GCJMSYMGCGL7278Entity.prototype, "momWorkshop_MomFactoryName", void 0);
                GCJMSYMGCGL7278Entity = __decorate([
                    NgEntity({
                        originalCode: "MomWorkshop",
                        nodeCode: "momWorkshop"
                    })
                ], GCJMSYMGCGL7278Entity);
                return GCJMSYMGCGL7278Entity;
            }(Entity));

            var AdministrativeInfo4d58Entity = /** @class */ (function (_super) {
                __extends(AdministrativeInfo4d58Entity, _super);
                function AdministrativeInfo4d58Entity() {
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
                ], AdministrativeInfo4d58Entity.prototype, "createdBy", void 0);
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
                ], AdministrativeInfo4d58Entity.prototype, "createdOn", void 0);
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
                ], AdministrativeInfo4d58Entity.prototype, "lastChangedBy", void 0);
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
                ], AdministrativeInfo4d58Entity.prototype, "lastChangedOn", void 0);
                AdministrativeInfo4d58Entity = __decorate([
                    NgEntity({
                        originalCode: "MomCreateEdit",
                        nodeCode: "momCreateEdit"
                    })
                ], AdministrativeInfo4d58Entity);
                return AdministrativeInfo4d58Entity;
            }(Entity));

            var ParentHierarchyInfo6f79Entity = /** @class */ (function (_super) {
                __extends(ParentHierarchyInfo6f79Entity, _super);
                function ParentHierarchyInfo6f79Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'ParentElement',
                        dataField: 'parentElement',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomOrgMy.MomOrgMy_treeinfo.ParentElement',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], ParentHierarchyInfo6f79Entity.prototype, "parentElement", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'Sequence',
                        dataField: 'sequence',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomOrgMy.MomOrgMy_treeinfo.Sequence',
                    }),
                    __metadata("design:type", Object)
                ], ParentHierarchyInfo6f79Entity.prototype, "sequence", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'Layer',
                        dataField: 'layer',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomOrgMy.MomOrgMy_treeinfo.Layer',
                    }),
                    __metadata("design:type", Object)
                ], ParentHierarchyInfo6f79Entity.prototype, "layer", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'IsDetail',
                        dataField: 'isDetail',
                        originalDataFieldType: 'Boolean',
                        initValue: false,
                        path: 'MomOrgMy.MomOrgMy_treeinfo.IsDetail',
                    }),
                    __metadata("design:type", Object)
                ], ParentHierarchyInfo6f79Entity.prototype, "isDetail", void 0);
                ParentHierarchyInfo6f79Entity = __decorate([
                    NgEntity({
                        originalCode: "treeinfo",
                        nodeCode: "momOrgMy_treeinfo"
                    })
                ], ParentHierarchyInfo6f79Entity);
                return ParentHierarchyInfo6f79Entity;
            }(Entity));

            var SysOrg3041Entity = /** @class */ (function (_super) {
                __extends(SysOrg3041Entity, _super);
                function SysOrg3041Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'MomOrgMy',
                        dataField: 'momOrgMy',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomOrgMy.MomOrgMy',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SysOrg3041Entity.prototype, "momOrgMy", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'ID',
                        dataField: 'momOrgMy_ID',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomOrgMy.MomOrgMy_ID',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SysOrg3041Entity.prototype, "momOrgMy_ID", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'code',
                        dataField: 'momOrgMy_code',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomOrgMy.MomOrgMy_code',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [100],
                                message: '最大长度为100',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SysOrg3041Entity.prototype, "momOrgMy_code", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'name',
                        dataField: 'momOrgMy_name',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomOrgMy.MomOrgMy_name',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [100],
                                message: '最大长度为100',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], SysOrg3041Entity.prototype, "momOrgMy_name", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momOrgMy_treeinfo',
                        originalDataField: 'treeinfo',
                        hierarchyType: 'parent',
                        type: ParentHierarchyInfo6f79Entity
                    }),
                    __metadata("design:type", ParentHierarchyInfo6f79Entity)
                ], SysOrg3041Entity.prototype, "momOrgMy_treeinfo", void 0);
                SysOrg3041Entity = __decorate([
                    NgEntity({
                        originalCode: "MomOrgMy",
                        nodeCode: "momOrgMy"
                    })
                ], SysOrg3041Entity);
                return SysOrg3041Entity;
            }(Entity));

            var DgYjylineManagement8a4aEntity = /** @class */ (function (_super) {
                __extends(DgYjylineManagement8a4aEntity, _super);
                function DgYjylineManagement8a4aEntity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'Momproductionine',
                        dataField: 'momproductionine',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'Momproductionine.Momproductionine',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagement8a4aEntity.prototype, "momproductionine", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'ID',
                        dataField: 'momproductionine_ID',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'Momproductionine.Momproductionine_ID',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagement8a4aEntity.prototype, "momproductionine_ID", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomLineName',
                        dataField: 'momproductionine_MomLineName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'Momproductionine.Momproductionine_MomLineName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjylineManagement8a4aEntity.prototype, "momproductionine_MomLineName", void 0);
                DgYjylineManagement8a4aEntity = __decorate([
                    NgEntity({
                        originalCode: "Momproductionine",
                        nodeCode: "momproductionine"
                    })
                ], DgYjylineManagement8a4aEntity);
                return DgYjylineManagement8a4aEntity;
            }(Entity));

            var DGMOMGLHQYBZGLA8f0Entity = /** @class */ (function (_super) {
                __extends(DGMOMGLHQYBZGLA8f0Entity, _super);
                function DGMOMGLHQYBZGLA8f0Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'MomInstallationSitePlace',
                        dataField: 'momInstallationSitePlace',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInstallationSitePlace.MomInstallationSitePlace',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLHQYBZGLA8f0Entity.prototype, "momInstallationSitePlace", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'ID',
                        dataField: 'momInstallationSitePlace_ID',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInstallationSitePlace.MomInstallationSitePlace_ID',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLHQYBZGLA8f0Entity.prototype, "momInstallationSitePlace_ID", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomTeamName',
                        dataField: 'momInstallationSitePlace_MomTeamName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInstallationSitePlace.MomInstallationSitePlace_MomTeamName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLHQYBZGLA8f0Entity.prototype, "momInstallationSitePlace_MomTeamName", void 0);
                DGMOMGLHQYBZGLA8f0Entity = __decorate([
                    NgEntity({
                        originalCode: "MomInstallationSitePlace",
                        nodeCode: "momInstallationSitePlace"
                    })
                ], DGMOMGLHQYBZGLA8f0Entity);
                return DGMOMGLHQYBZGLA8f0Entity;
            }(Entity));

            var GCJMHQYGZZXGL912bEntity = /** @class */ (function (_super) {
                __extends(GCJMHQYGZZXGL912bEntity, _super);
                function GCJMHQYGZZXGL912bEntity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'MomLationSiteJob',
                        dataField: 'momLationSiteJob',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomLationSiteJob.MomLationSiteJob',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], GCJMHQYGZZXGL912bEntity.prototype, "momLationSiteJob", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'ID',
                        dataField: 'momLationSiteJob_ID',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomLationSiteJob.MomLationSiteJob_ID',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], GCJMHQYGZZXGL912bEntity.prototype, "momLationSiteJob_ID", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomWorkCenterName',
                        dataField: 'momLationSiteJob_MomWorkCenterName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomLationSiteJob.MomLationSiteJob_MomWorkCenterName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], GCJMHQYGZZXGL912bEntity.prototype, "momLationSiteJob_MomWorkCenterName", void 0);
                GCJMHQYGZZXGL912bEntity = __decorate([
                    NgEntity({
                        originalCode: "MomLationSiteJob",
                        nodeCode: "momLationSiteJob"
                    })
                ], GCJMHQYGZZXGL912bEntity);
                return GCJMHQYGZZXGL912bEntity;
            }(Entity));

            var DGMOMGLSYMXTSJSBTZEntity = /** @class */ (function (_super) {
                __extends(DGMOMGLSYMXTSJSBTZEntity, _super);
                function DGMOMGLSYMXTSJSBTZEntity() {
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
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "id", void 0);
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
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "version", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomEquipmentNumber',
                        dataField: 'momEquipmentNumber',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomEquipmentNumber',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momEquipmentNumber", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomEquipmentName',
                        dataField: 'momEquipmentName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomEquipmentName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momEquipmentName", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomSpecificationModel',
                        dataField: 'momSpecificationModel',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomSpecificationModel',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momSpecificationModel", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomTypeNumber',
                        dataField: 'momTypeNumber',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomTypeNumber',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momTypeNumber", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomTypeName',
                        dataField: 'momTypeName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomTypeName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momTypeName", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomEquipmentPrimarySecondary',
                        dataField: 'momEquipmentPrimarySecondary',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomEquipmentPrimarySecondary',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momEquipmentPrimarySecondary", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomFunctionLocation',
                        dataField: 'momFunctionLocation',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomFunctionLocation',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momFunctionLocation", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomInstallationLocation',
                        dataField: 'momInstallationLocation',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInstallationLocation',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momInstallationLocation", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDepartmentCharge',
                        dataField: 'momDepartmentCharge',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDepartmentCharge',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momDepartmentCharge", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomSupplier',
                        dataField: 'momSupplier',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomSupplier',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momSupplier", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDateManufacture',
                        dataField: 'momDateManufacture',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDateManufacture',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momDateManufacture", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDeviceStatus',
                        dataField: 'momDeviceStatus',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDeviceStatus',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momDeviceStatus", void 0);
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
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momBy1", void 0);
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
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momBy2", void 0);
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
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momBy3", void 0);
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
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momBy4", void 0);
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
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momBy5", void 0);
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
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momBy6", void 0);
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
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momBy7", void 0);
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
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momBy8", void 0);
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
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momBy9", void 0);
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
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momBy10", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomlsAbandon',
                        dataField: 'momlsAbandon',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomlsAbandon',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momlsAbandon", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDataState',
                        dataField: 'momDataState',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDataState',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momDataState", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomRemarks',
                        dataField: 'momRemarks',
                        originalDataFieldType: 'Text',
                        initValue: '',
                        path: 'MomRemarks',
                    }),
                    __metadata("design:type", Object)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momRemarks", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy11',
                        dataField: 'momBy11',
                        originalDataFieldType: 'Boolean',
                        initValue: false,
                        path: 'MomBy11',
                    }),
                    __metadata("design:type", Object)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momBy11", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomUpdateUser',
                        dataField: 'momUpdateUser',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomUpdateUser',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momUpdateUser", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomEnableStatus',
                        dataField: 'momEnableStatus',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomEnableStatus',
                    }),
                    __metadata("design:type", Object)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momEnableStatus", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomEquipment',
                        dataField: 'momEquipment',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomEquipment',
                    }),
                    __metadata("design:type", Object)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momEquipment", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomEquipmentSize',
                        dataField: 'momEquipmentSize',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomEquipmentSize',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momEquipmentSize", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomHeatLength',
                        dataField: 'momHeatLength',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomHeatLength',
                    }),
                    __metadata("design:type", Object)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momHeatLength", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomHeatHeight',
                        dataField: 'momHeatHeight',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomHeatHeight',
                    }),
                    __metadata("design:type", Object)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momHeatHeight", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomHeatWidth',
                        dataField: 'momHeatWidth',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomHeatWidth',
                    }),
                    __metadata("design:type", Object)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momHeatWidth", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomMaxiWeighing',
                        dataField: 'momMaxiWeighing',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomMaxiWeighing',
                    }),
                    __metadata("design:type", Object)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momMaxiWeighing", void 0);
                __decorate([
                    NgList({
                        dataField: 'sbcnxqs',
                        originalDataField: '',
                        type: SbcnxqEntity
                    }),
                    __metadata("design:type", EntityList)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "sbcnxqs", void 0);
                __decorate([
                    NgObject({
                        dataField: 'billStatus',
                        originalDataField: 'BillStatus',
                        type: BillState6b23Entity
                    }),
                    __metadata("design:type", BillState6b23Entity)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "billStatus", void 0);
                __decorate([
                    NgObject({
                        dataField: 'processInstance',
                        originalDataField: 'ProcessInstance',
                        type: ProcessInstance3f10Entity
                    }),
                    __metadata("design:type", ProcessInstance3f10Entity)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "processInstance", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momWorkshop',
                        originalDataField: 'MomWorkshop',
                        type: GCJMSYMGCGL7278Entity
                    }),
                    __metadata("design:type", GCJMSYMGCGL7278Entity)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momWorkshop", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momCreateEdit',
                        originalDataField: 'MomCreateEdit',
                        type: AdministrativeInfo4d58Entity
                    }),
                    __metadata("design:type", AdministrativeInfo4d58Entity)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momCreateEdit", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momOrgMy',
                        originalDataField: 'MomOrgMy',
                        type: SysOrg3041Entity
                    }),
                    __metadata("design:type", SysOrg3041Entity)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momOrgMy", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momproductionine',
                        originalDataField: 'Momproductionine',
                        type: DgYjylineManagement8a4aEntity
                    }),
                    __metadata("design:type", DgYjylineManagement8a4aEntity)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momproductionine", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momInstallationSitePlace',
                        originalDataField: 'MomInstallationSitePlace',
                        type: DGMOMGLHQYBZGLA8f0Entity
                    }),
                    __metadata("design:type", DGMOMGLHQYBZGLA8f0Entity)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momInstallationSitePlace", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momLationSiteJob',
                        originalDataField: 'MomLationSiteJob',
                        type: GCJMHQYGZZXGL912bEntity
                    }),
                    __metadata("design:type", GCJMHQYGZZXGL912bEntity)
                ], DGMOMGLSYMXTSJSBTZEntity.prototype, "momLationSiteJob", void 0);
                DGMOMGLSYMXTSJSBTZEntity = __decorate([
                    NgEntity({
                        originalCode: "DGMOMGLSYMXTSJSBTZ",
                        nodeCode: "dgmomglsymxtsjsbtzs",
                        allowEmpty: true
                    })
                ], DGMOMGLSYMXTSJSBTZEntity);
                return DGMOMGLSYMXTSJSBTZEntity;
            }(Entity));

            var DGMOMGLSYMXTSJSBTZProxy = /** @class */ (function (_super) {
                __extends(DGMOMGLSYMXTSJSBTZProxy, _super);
                function DGMOMGLSYMXTSJSBTZProxy(httpClient, uriService) {
                    var _this = _super.call(this, httpClient, uriService) || this;
                    _this.apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgyjyheatdevicefromz_frm';
                    _this.baseUri = uriService.extendUri(_this.apiUrl);
                    return _this;
                }
                DGMOMGLSYMXTSJSBTZProxy.prototype.IsDelete = function (mainID, sonID) {
                    var uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/isdelete', {});
                    var url = uri.toString();
                    var method = 'PUT';
                    var options = {
                        params: {},
                        headers: {},
                        body: {
                            requestInfo: null,
                            mainID: mainID,
                            sonID: sonID,
                        }
                    };
                    return this.invoke(url, method, options);
                };
                DGMOMGLSYMXTSJSBTZProxy = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [HttpClient,
                        UriService])
                ], DGMOMGLSYMXTSJSBTZProxy);
                return DGMOMGLSYMXTSJSBTZProxy;
            }(BefProxy));

            var DGMOMGLSYMXTSJSBTZRepository = /** @class */ (function (_super) {
                __extends(DGMOMGLSYMXTSJSBTZRepository, _super);
                function DGMOMGLSYMXTSJSBTZRepository(injector) {
                    var _this = _super.call(this, injector) || this;
                    _this.name = 'DGMOMGLSYMXTSJSBTZRepository';
                    _this.paginationInfo = {
                        DGMOMGLSYMXTSJSBTZEntity: {
                            pageSize: 20,
                        }
                    };
                    _this.proxy = injector.get(DGMOMGLSYMXTSJSBTZProxy, null);
                    return _this;
                }
                DGMOMGLSYMXTSJSBTZRepository = __decorate([
                    Injectable(),
                    NgRepository({
                        apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgyjyheatdevicefromz_frm',
                        entityType: DGMOMGLSYMXTSJSBTZEntity
                    }),
                    __metadata("design:paramtypes", [Injector])
                ], DGMOMGLSYMXTSJSBTZRepository);
                return DGMOMGLSYMXTSJSBTZRepository;
            }(BefRepository));

            var RootViewmodelForm = /** @class */ (function (_super) {
                __extends(RootViewmodelForm, _super);
                function RootViewmodelForm() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                RootViewmodelForm = __decorate([
                    Injectable(),
                    NgValidateForm({
                        formGroupName: '设备台账',
                        enableValidate: false
                    }),
                    Injectable()
                ], RootViewmodelForm);
                return RootViewmodelForm;
            }(Form));

            var ɵ0$1 = function (context) { return context.state === 'init'; }, ɵ1 = function (context) { return context.state === 'init'; }, ɵ2 = function (context) { return context.state === 'init'; }, ɵ3 = function (context) { return context.state === 'init'; }, ɵ4 = function (context) { return context.state === 'init'; }, ɵ5 = function (context) { return context.state === 'init'; };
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
                        render: ɵ1
                    }),
                    __metadata("design:type", Boolean)
                ], RootViewmodelStateMachine.prototype, "canRemove", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ2
                    }),
                    __metadata("design:type", Boolean)
                ], RootViewmodelStateMachine.prototype, "canCancelApprove", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ3
                    }),
                    __metadata("design:type", Boolean)
                ], RootViewmodelStateMachine.prototype, "canApprove", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ4
                    }),
                    __metadata("design:type", Boolean)
                ], RootViewmodelStateMachine.prototype, "canEdit", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ5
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

            var submitWithBizDefKey1Handler = /** @class */ (function (_super) {
                __extends(submitWithBizDefKey1Handler, _super);
                function submitWithBizDefKey1Handler(_WfTaskHandlerService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._WfTaskHandlerService1 = _WfTaskHandlerService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                submitWithBizDefKey1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('submitWithBizDefKey', function (context) {
                        var args = [
                            '{COMMAND~/params/dataId}',
                            '{COMMAND~/params/bizDefKey}'
                        ];
                        return _this.invoke(_this._WfTaskHandlerService1, 'submitWithBizDefKey', args, context);
                    });
                    this.addTask('update', function (context) {
                        var args = [];
                        return _this.invoke(_this._CardDataService1, 'update', args, context);
                    });
                    this.addTask('transit', function (context) {
                        var args = [
                            '{COMMAND~/params/action}'
                        ];
                        return _this.invoke(_this._StateMachineService1, 'transit', args, context);
                    });
                    this.addLink('submitWithBizDefKey', 'update', "1==1");
                    this.addLink('update', 'transit', "1==1");
                };
                submitWithBizDefKey1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'submitWithBizDefKey1'
                    }),
                    __metadata("design:paramtypes", [WfTaskHandlerService,
                        CardDataService,
                        StateMachineService])
                ], submitWithBizDefKey1Handler);
                return submitWithBizDefKey1Handler;
            }(CommandHandler));

            var cancelSubmitWithDataId1Handler = /** @class */ (function (_super) {
                __extends(cancelSubmitWithDataId1Handler, _super);
                function cancelSubmitWithDataId1Handler(_WfTaskHandlerService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._WfTaskHandlerService1 = _WfTaskHandlerService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                cancelSubmitWithDataId1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('cancelSubmitWithDataId', function (context) {
                        var args = [
                            '{COMMAND~/params/dataId}',
                            '{COMMAND~/params/bizDefKey}'
                        ];
                        return _this.invoke(_this._WfTaskHandlerService1, 'cancelSubmitWithDataId', args, context);
                    });
                    this.addTask('update', function (context) {
                        var args = [];
                        return _this.invoke(_this._CardDataService1, 'update', args, context);
                    });
                    this.addTask('transit', function (context) {
                        var args = [
                            '{COMMAND~/params/action}'
                        ];
                        return _this.invoke(_this._StateMachineService1, 'transit', args, context);
                    });
                    this.addLink('cancelSubmitWithDataId', 'update', "1==1");
                    this.addLink('update', 'transit', "1==1");
                };
                cancelSubmitWithDataId1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'cancelSubmitWithDataId1'
                    }),
                    __metadata("design:paramtypes", [WfTaskHandlerService,
                        CardDataService,
                        StateMachineService])
                ], cancelSubmitWithDataId1Handler);
                return cancelSubmitWithDataId1Handler;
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

            var Modalcontainer8082dgyjyheatdevicefromtEventDeclaration = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtEventDeclaration, _super);
                function Modalcontainer8082dgyjyheatdevicefromtEventDeclaration() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                /* 保存 */
                Modalcontainer8082dgyjyheatdevicefromtEventDeclaration.prototype.save = function () { };
                __decorate([
                    NgDeclaration({
                        name: 'save',
                        token: 'DgYjyheatDeviceFromZ-DgYjyheatDeviceFromT-4101401609',
                        params: {}
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", []),
                    __metadata("design:returntype", void 0)
                ], Modalcontainer8082dgyjyheatdevicefromtEventDeclaration.prototype, "save", null);
                Modalcontainer8082dgyjyheatdevicefromtEventDeclaration = __decorate([
                    Injectable()
                ], Modalcontainer8082dgyjyheatdevicefromtEventDeclaration);
                return Modalcontainer8082dgyjyheatdevicefromtEventDeclaration;
            }(Declaration));

            var ɵ0$2 = { type: 'string' }, ɵ1$1 = { type: 'string' }, ɵ2$1 = { type: 'string' }, ɵ3$1 = { type: 'string' };
            var Modalcontainer8082dgyjyheatdevicefromtRootViewmodel = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtRootViewmodel, _super);
                function Modalcontainer8082dgyjyheatdevicefromtRootViewmodel() {
                    var _this = _super !== null && _super.apply(this, arguments) || this;
                    _this.bindingPath = '/';
                    _this.dom = {};
                    _this.childViewModels = {
                        'Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodel': 'basicFormViewmodel'
                    };
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype.Load1 = function (commandParam) { return; };
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype.LoadAndAdd1 = function (commandParam) { return; };
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype.LoadAndView1 = function (commandParam) { return; };
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype.LoadAndEdit1 = function (commandParam) { return; };
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype.Add1 = function (commandParam) { return; };
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype.Edit1 = function (commandParam) { return; };
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype.Save1 = function (commandParam) { return; };
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype.Cancel1 = function (commandParam) { return; };
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype.ChangeItem1 = function (commandParam) { return; };
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype.ChangeItem2 = function (commandParam) { return; };
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype.submitWithBizDefKey1 = function (commandParam) { return; };
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype.cancelSubmitWithDataId1 = function (commandParam) { return; };
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype.rootviewmodelSaveAndClose1 = function (commandParam) { return; };
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype.rootviewmodelClose1 = function (commandParam) { return; };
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
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype, "Load1", null);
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
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype, "LoadAndAdd1", null);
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
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype, "LoadAndView1", null);
                __decorate([
                    NgCommand({
                        name: 'LoadAndEdit1',
                        params: {
                            id: '{UISTATE~/#{root-component}/id}',
                            transitionAction: 'Edit',
                            transitionActionParamName: ''
                        },
                        paramDescriptions: {
                            id: ɵ1$1,
                            transitionAction: { type: 'string' },
                            transitionActionParamName: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype, "LoadAndEdit1", null);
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
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype, "Add1", null);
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
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype, "Edit1", null);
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
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype, "Save1", null);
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
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype, "Cancel1", null);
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
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype, "ChangeItem1", null);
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
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype, "ChangeItem2", null);
                __decorate([
                    NgCommand({
                        name: 'submitWithBizDefKey1',
                        params: {
                            dataId: '{DATA~/#{basic-form-component}/id}',
                            bizDefKey: '',
                            action: ''
                        },
                        paramDescriptions: {
                            dataId: { type: 'string' },
                            bizDefKey: { type: 'string' },
                            action: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype, "submitWithBizDefKey1", null);
                __decorate([
                    NgCommand({
                        name: 'cancelSubmitWithDataId1',
                        params: {
                            dataId: '{DATA~/#{basic-form-component}/id}',
                            bizDefKey: '',
                            action: ''
                        },
                        paramDescriptions: {
                            dataId: { type: 'string' },
                            bizDefKey: { type: 'string' },
                            action: { type: 'string' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype, "cancelSubmitWithDataId1", null);
                __decorate([
                    NgCommand({
                        name: 'rootviewmodelSaveAndClose1',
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
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype, "rootviewmodelSaveAndClose1", null);
                __decorate([
                    NgCommand({
                        name: 'rootviewmodelClose1',
                        params: {}
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodel.prototype, "rootviewmodelClose1", null);
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodel = __decorate([
                    Injectable()
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodel);
                return Modalcontainer8082dgyjyheatdevicefromtRootViewmodel;
            }(ViewModel));

            var Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity, _super);
                function Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity() {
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
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "id", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'ParentID',
                        dataField: 'parentID',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'ParentID',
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
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "parentID", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MominfoCode',
                        dataField: 'mominfoCode',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MominfoCode',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "mominfoCode", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomInfoName',
                        dataField: 'momInfoName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInfoName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momInfoName", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomInfoMaterial1',
                        dataField: 'momInfoMaterial1',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInfoMaterial1',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momInfoMaterial1", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomInfoMaterial12',
                        dataField: 'momInfoMaterial12',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInfoMaterial12',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momInfoMaterial12", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomWalkThickness1',
                        dataField: 'momWalkThickness1',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWalkThickness1',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momWalkThickness1", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomWalkThickness2',
                        dataField: 'momWalkThickness2',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWalkThickness2',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momWalkThickness2", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDiameter1',
                        dataField: 'momDiameter1',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDiameter1',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momDiameter1", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDiameter2',
                        dataField: 'momDiameter2',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDiameter2',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momDiameter2", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBendingRa',
                        dataField: 'momBendingRa',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBendingRa',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momBendingRa", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBendingAn',
                        dataField: 'momBendingAn',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomBendingAn',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momBendingAn", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomStatisticalDi',
                        dataField: 'momStatisticalDi',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomStatisticalDi',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momStatisticalDi", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomTactTime',
                        dataField: 'momTactTime',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomTactTime',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momTactTime", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomRemarks',
                        dataField: 'momRemarks',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomRemarks',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [3600],
                                message: '最大长度为3600',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momRemarks", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momBy1", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momBy2", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momBy3", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momBy4", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momBy5", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momBy6", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momBy7", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momBy8", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momBy9", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momBy10", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomCreateEdit',
                        dataField: 'momCreateEdit',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomCreateEdit',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momCreateEdit", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomlsAbandon',
                        dataField: 'momlsAbandon',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomlsAbandon',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momlsAbandon", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDataState',
                        dataField: 'momDataState',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDataState',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momDataState", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomWorkOrder',
                        dataField: 'momWorkOrder',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWorkOrder',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momWorkOrder", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomWalkThickness1UP',
                        dataField: 'momWalkThickness1UP',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWalkThickness1UP',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momWalkThickness1UP", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomWalkThickness2UP',
                        dataField: 'momWalkThickness2UP',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWalkThickness2UP',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momWalkThickness2UP", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDiameter1UP',
                        dataField: 'momDiameter1UP',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDiameter1UP',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momDiameter1UP", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDiameter2UP',
                        dataField: 'momDiameter2UP',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDiameter2UP',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momDiameter2UP", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomTactTimeUP',
                        dataField: 'momTactTimeUP',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomTactTimeUP',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momTactTimeUP", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomMaximumlen1',
                        dataField: 'momMaximumlen1',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomMaximumlen1',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momMaximumlen1", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomMaximumlen2',
                        dataField: 'momMaximumlen2',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomMaximumlen2',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momMaximumlen2", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomMinimumlen1',
                        dataField: 'momMinimumlen1',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomMinimumlen1',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momMinimumlen1", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomMinimumlen2',
                        dataField: 'momMinimumlen2',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomMinimumlen2',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity.prototype, "momMinimumlen2", void 0);
                Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity = __decorate([
                    NgEntity({
                        originalCode: "sbcnxq",
                        nodeCode: "sbcnxqs"
                    })
                ], Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity);
                return Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity;
            }(Entity));

            var Modalcontainer8082dgyjyheatdevicefromtBillStateE9bdEntity = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtBillStateE9bdEntity, _super);
                function Modalcontainer8082dgyjyheatdevicefromtBillStateE9bdEntity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'BillState',
                        dataField: 'billState',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: 'Billing',
                        path: 'BillStatus.BillState',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer8082dgyjyheatdevicefromtBillStateE9bdEntity.prototype, "billState", void 0);
                Modalcontainer8082dgyjyheatdevicefromtBillStateE9bdEntity = __decorate([
                    NgEntity({
                        originalCode: "BillStatus",
                        nodeCode: "billStatus"
                    })
                ], Modalcontainer8082dgyjyheatdevicefromtBillStateE9bdEntity);
                return Modalcontainer8082dgyjyheatdevicefromtBillStateE9bdEntity;
            }(Entity));

            var Modalcontainer8082dgyjyheatdevicefromtProcessInstance104eEntity = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtProcessInstance104eEntity, _super);
                function Modalcontainer8082dgyjyheatdevicefromtProcessInstance104eEntity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'ProcessInstance',
                        dataField: 'processInstance',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'ProcessInstance.ProcessInstance',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtProcessInstance104eEntity.prototype, "processInstance", void 0);
                Modalcontainer8082dgyjyheatdevicefromtProcessInstance104eEntity = __decorate([
                    NgEntity({
                        originalCode: "ProcessInstance",
                        nodeCode: "processInstance"
                    })
                ], Modalcontainer8082dgyjyheatdevicefromtProcessInstance104eEntity);
                return Modalcontainer8082dgyjyheatdevicefromtProcessInstance104eEntity;
            }(Entity));

            var Modalcontainer8082dgyjyheatdevicefromtGCJMSYMGCGL7278Entity = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtGCJMSYMGCGL7278Entity, _super);
                function Modalcontainer8082dgyjyheatdevicefromtGCJMSYMGCGL7278Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'MomWorkshop',
                        dataField: 'momWorkshop',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWorkshop.MomWorkshop',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtGCJMSYMGCGL7278Entity.prototype, "momWorkshop", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'ID',
                        dataField: 'momWorkshop_ID',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWorkshop.MomWorkshop_ID',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtGCJMSYMGCGL7278Entity.prototype, "momWorkshop_ID", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomFactoryName',
                        dataField: 'momWorkshop_MomFactoryName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomWorkshop.MomWorkshop_MomFactoryName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtGCJMSYMGCGL7278Entity.prototype, "momWorkshop_MomFactoryName", void 0);
                Modalcontainer8082dgyjyheatdevicefromtGCJMSYMGCGL7278Entity = __decorate([
                    NgEntity({
                        originalCode: "MomWorkshop",
                        nodeCode: "momWorkshop"
                    })
                ], Modalcontainer8082dgyjyheatdevicefromtGCJMSYMGCGL7278Entity);
                return Modalcontainer8082dgyjyheatdevicefromtGCJMSYMGCGL7278Entity;
            }(Entity));

            var Modalcontainer8082dgyjyheatdevicefromtAdministrativeInfo9d65Entity = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtAdministrativeInfo9d65Entity, _super);
                function Modalcontainer8082dgyjyheatdevicefromtAdministrativeInfo9d65Entity() {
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
                ], Modalcontainer8082dgyjyheatdevicefromtAdministrativeInfo9d65Entity.prototype, "createdBy", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtAdministrativeInfo9d65Entity.prototype, "createdOn", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtAdministrativeInfo9d65Entity.prototype, "lastChangedBy", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtAdministrativeInfo9d65Entity.prototype, "lastChangedOn", void 0);
                Modalcontainer8082dgyjyheatdevicefromtAdministrativeInfo9d65Entity = __decorate([
                    NgEntity({
                        originalCode: "MomCreateEdit",
                        nodeCode: "momCreateEdit"
                    })
                ], Modalcontainer8082dgyjyheatdevicefromtAdministrativeInfo9d65Entity);
                return Modalcontainer8082dgyjyheatdevicefromtAdministrativeInfo9d65Entity;
            }(Entity));

            var Modalcontainer8082dgyjyheatdevicefromtParentHierarchyInfoBed9Entity = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtParentHierarchyInfoBed9Entity, _super);
                function Modalcontainer8082dgyjyheatdevicefromtParentHierarchyInfoBed9Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'ParentElement',
                        dataField: 'parentElement',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomOrgMy.MomOrgMy_treeinfo.ParentElement',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtParentHierarchyInfoBed9Entity.prototype, "parentElement", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'Sequence',
                        dataField: 'sequence',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomOrgMy.MomOrgMy_treeinfo.Sequence',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer8082dgyjyheatdevicefromtParentHierarchyInfoBed9Entity.prototype, "sequence", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'Layer',
                        dataField: 'layer',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomOrgMy.MomOrgMy_treeinfo.Layer',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer8082dgyjyheatdevicefromtParentHierarchyInfoBed9Entity.prototype, "layer", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'IsDetail',
                        dataField: 'isDetail',
                        originalDataFieldType: 'Boolean',
                        initValue: false,
                        path: 'MomOrgMy.MomOrgMy_treeinfo.IsDetail',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer8082dgyjyheatdevicefromtParentHierarchyInfoBed9Entity.prototype, "isDetail", void 0);
                Modalcontainer8082dgyjyheatdevicefromtParentHierarchyInfoBed9Entity = __decorate([
                    NgEntity({
                        originalCode: "treeinfo",
                        nodeCode: "momOrgMy_treeinfo"
                    })
                ], Modalcontainer8082dgyjyheatdevicefromtParentHierarchyInfoBed9Entity);
                return Modalcontainer8082dgyjyheatdevicefromtParentHierarchyInfoBed9Entity;
            }(Entity));

            var Modalcontainer8082dgyjyheatdevicefromtSysOrg3041Entity = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtSysOrg3041Entity, _super);
                function Modalcontainer8082dgyjyheatdevicefromtSysOrg3041Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'MomOrgMy',
                        dataField: 'momOrgMy',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomOrgMy.MomOrgMy',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSysOrg3041Entity.prototype, "momOrgMy", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'ID',
                        dataField: 'momOrgMy_ID',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomOrgMy.MomOrgMy_ID',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSysOrg3041Entity.prototype, "momOrgMy_ID", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'code',
                        dataField: 'momOrgMy_code',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomOrgMy.MomOrgMy_code',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [100],
                                message: '最大长度为100',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSysOrg3041Entity.prototype, "momOrgMy_code", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'name',
                        dataField: 'momOrgMy_name',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomOrgMy.MomOrgMy_name',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [100],
                                message: '最大长度为100',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtSysOrg3041Entity.prototype, "momOrgMy_name", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momOrgMy_treeinfo',
                        originalDataField: 'treeinfo',
                        hierarchyType: 'parent',
                        type: Modalcontainer8082dgyjyheatdevicefromtParentHierarchyInfoBed9Entity
                    }),
                    __metadata("design:type", Modalcontainer8082dgyjyheatdevicefromtParentHierarchyInfoBed9Entity)
                ], Modalcontainer8082dgyjyheatdevicefromtSysOrg3041Entity.prototype, "momOrgMy_treeinfo", void 0);
                Modalcontainer8082dgyjyheatdevicefromtSysOrg3041Entity = __decorate([
                    NgEntity({
                        originalCode: "MomOrgMy",
                        nodeCode: "momOrgMy"
                    })
                ], Modalcontainer8082dgyjyheatdevicefromtSysOrg3041Entity);
                return Modalcontainer8082dgyjyheatdevicefromtSysOrg3041Entity;
            }(Entity));

            var Modalcontainer8082dgyjyheatdevicefromtDgYjylineManagement8a4aEntity = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtDgYjylineManagement8a4aEntity, _super);
                function Modalcontainer8082dgyjyheatdevicefromtDgYjylineManagement8a4aEntity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'Momproductionine',
                        dataField: 'momproductionine',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'Momproductionine.Momproductionine',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDgYjylineManagement8a4aEntity.prototype, "momproductionine", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'ID',
                        dataField: 'momproductionine_ID',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'Momproductionine.Momproductionine_ID',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDgYjylineManagement8a4aEntity.prototype, "momproductionine_ID", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomLineName',
                        dataField: 'momproductionine_MomLineName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'Momproductionine.Momproductionine_MomLineName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDgYjylineManagement8a4aEntity.prototype, "momproductionine_MomLineName", void 0);
                Modalcontainer8082dgyjyheatdevicefromtDgYjylineManagement8a4aEntity = __decorate([
                    NgEntity({
                        originalCode: "Momproductionine",
                        nodeCode: "momproductionine"
                    })
                ], Modalcontainer8082dgyjyheatdevicefromtDgYjylineManagement8a4aEntity);
                return Modalcontainer8082dgyjyheatdevicefromtDgYjylineManagement8a4aEntity;
            }(Entity));

            var Modalcontainer8082dgyjyheatdevicefromtDGMOMGLHQYBZGLA8f0Entity = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtDGMOMGLHQYBZGLA8f0Entity, _super);
                function Modalcontainer8082dgyjyheatdevicefromtDGMOMGLHQYBZGLA8f0Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'MomInstallationSitePlace',
                        dataField: 'momInstallationSitePlace',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInstallationSitePlace.MomInstallationSitePlace',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLHQYBZGLA8f0Entity.prototype, "momInstallationSitePlace", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'ID',
                        dataField: 'momInstallationSitePlace_ID',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInstallationSitePlace.MomInstallationSitePlace_ID',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLHQYBZGLA8f0Entity.prototype, "momInstallationSitePlace_ID", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomTeamName',
                        dataField: 'momInstallationSitePlace_MomTeamName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInstallationSitePlace.MomInstallationSitePlace_MomTeamName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLHQYBZGLA8f0Entity.prototype, "momInstallationSitePlace_MomTeamName", void 0);
                Modalcontainer8082dgyjyheatdevicefromtDGMOMGLHQYBZGLA8f0Entity = __decorate([
                    NgEntity({
                        originalCode: "MomInstallationSitePlace",
                        nodeCode: "momInstallationSitePlace"
                    })
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLHQYBZGLA8f0Entity);
                return Modalcontainer8082dgyjyheatdevicefromtDGMOMGLHQYBZGLA8f0Entity;
            }(Entity));

            var Modalcontainer8082dgyjyheatdevicefromtGCJMHQYGZZXGL912bEntity = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtGCJMHQYGZZXGL912bEntity, _super);
                function Modalcontainer8082dgyjyheatdevicefromtGCJMHQYGZZXGL912bEntity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'MomLationSiteJob',
                        dataField: 'momLationSiteJob',
                        primary: true,
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomLationSiteJob.MomLationSiteJob',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtGCJMHQYGZZXGL912bEntity.prototype, "momLationSiteJob", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'ID',
                        dataField: 'momLationSiteJob_ID',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomLationSiteJob.MomLationSiteJob_ID',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtGCJMHQYGZZXGL912bEntity.prototype, "momLationSiteJob_ID", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomWorkCenterName',
                        dataField: 'momLationSiteJob_MomWorkCenterName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomLationSiteJob.MomLationSiteJob_MomWorkCenterName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtGCJMHQYGZZXGL912bEntity.prototype, "momLationSiteJob_MomWorkCenterName", void 0);
                Modalcontainer8082dgyjyheatdevicefromtGCJMHQYGZZXGL912bEntity = __decorate([
                    NgEntity({
                        originalCode: "MomLationSiteJob",
                        nodeCode: "momLationSiteJob"
                    })
                ], Modalcontainer8082dgyjyheatdevicefromtGCJMHQYGZZXGL912bEntity);
                return Modalcontainer8082dgyjyheatdevicefromtGCJMHQYGZZXGL912bEntity;
            }(Entity));

            var Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity, _super);
                function Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity() {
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
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "id", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "version", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomEquipmentNumber',
                        dataField: 'momEquipmentNumber',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomEquipmentNumber',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momEquipmentNumber", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomEquipmentName',
                        dataField: 'momEquipmentName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomEquipmentName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momEquipmentName", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomSpecificationModel',
                        dataField: 'momSpecificationModel',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomSpecificationModel',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momSpecificationModel", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomTypeNumber',
                        dataField: 'momTypeNumber',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomTypeNumber',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momTypeNumber", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomTypeName',
                        dataField: 'momTypeName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomTypeName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momTypeName", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomEquipmentPrimarySecondary',
                        dataField: 'momEquipmentPrimarySecondary',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomEquipmentPrimarySecondary',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momEquipmentPrimarySecondary", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomFunctionLocation',
                        dataField: 'momFunctionLocation',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomFunctionLocation',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momFunctionLocation", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomInstallationLocation',
                        dataField: 'momInstallationLocation',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInstallationLocation',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momInstallationLocation", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDepartmentCharge',
                        dataField: 'momDepartmentCharge',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDepartmentCharge',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momDepartmentCharge", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomSupplier',
                        dataField: 'momSupplier',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomSupplier',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momSupplier", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDateManufacture',
                        dataField: 'momDateManufacture',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDateManufacture',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momDateManufacture", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDeviceStatus',
                        dataField: 'momDeviceStatus',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDeviceStatus',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momDeviceStatus", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momBy1", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momBy2", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momBy3", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momBy4", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momBy5", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momBy6", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momBy7", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momBy8", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momBy9", void 0);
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
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momBy10", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomlsAbandon',
                        dataField: 'momlsAbandon',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomlsAbandon',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momlsAbandon", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDataState',
                        dataField: 'momDataState',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomDataState',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momDataState", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomRemarks',
                        dataField: 'momRemarks',
                        originalDataFieldType: 'Text',
                        initValue: '',
                        path: 'MomRemarks',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momRemarks", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomBy11',
                        dataField: 'momBy11',
                        originalDataFieldType: 'Boolean',
                        initValue: false,
                        path: 'MomBy11',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momBy11", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomUpdateUser',
                        dataField: 'momUpdateUser',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomUpdateUser',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momUpdateUser", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomEnableStatus',
                        dataField: 'momEnableStatus',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomEnableStatus',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momEnableStatus", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomEquipment',
                        dataField: 'momEquipment',
                        originalDataFieldType: 'Enum',
                        defaultValue: '',
                        initValue: '0',
                        path: 'MomEquipment',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momEquipment", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomEquipmentSize',
                        dataField: 'momEquipmentSize',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomEquipmentSize',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momEquipmentSize", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomHeatLength',
                        dataField: 'momHeatLength',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomHeatLength',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momHeatLength", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomHeatHeight',
                        dataField: 'momHeatHeight',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomHeatHeight',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momHeatHeight", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomHeatWidth',
                        dataField: 'momHeatWidth',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomHeatWidth',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momHeatWidth", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomMaxiWeighing',
                        dataField: 'momMaxiWeighing',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomMaxiWeighing',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momMaxiWeighing", void 0);
                __decorate([
                    NgList({
                        dataField: 'sbcnxqs',
                        originalDataField: '',
                        type: Modalcontainer8082dgyjyheatdevicefromtSbcnxqEntity
                    }),
                    __metadata("design:type", EntityList)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "sbcnxqs", void 0);
                __decorate([
                    NgObject({
                        dataField: 'billStatus',
                        originalDataField: 'BillStatus',
                        type: Modalcontainer8082dgyjyheatdevicefromtBillStateE9bdEntity
                    }),
                    __metadata("design:type", Modalcontainer8082dgyjyheatdevicefromtBillStateE9bdEntity)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "billStatus", void 0);
                __decorate([
                    NgObject({
                        dataField: 'processInstance',
                        originalDataField: 'ProcessInstance',
                        type: Modalcontainer8082dgyjyheatdevicefromtProcessInstance104eEntity
                    }),
                    __metadata("design:type", Modalcontainer8082dgyjyheatdevicefromtProcessInstance104eEntity)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "processInstance", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momWorkshop',
                        originalDataField: 'MomWorkshop',
                        type: Modalcontainer8082dgyjyheatdevicefromtGCJMSYMGCGL7278Entity
                    }),
                    __metadata("design:type", Modalcontainer8082dgyjyheatdevicefromtGCJMSYMGCGL7278Entity)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momWorkshop", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momCreateEdit',
                        originalDataField: 'MomCreateEdit',
                        type: Modalcontainer8082dgyjyheatdevicefromtAdministrativeInfo9d65Entity
                    }),
                    __metadata("design:type", Modalcontainer8082dgyjyheatdevicefromtAdministrativeInfo9d65Entity)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momCreateEdit", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momOrgMy',
                        originalDataField: 'MomOrgMy',
                        type: Modalcontainer8082dgyjyheatdevicefromtSysOrg3041Entity
                    }),
                    __metadata("design:type", Modalcontainer8082dgyjyheatdevicefromtSysOrg3041Entity)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momOrgMy", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momproductionine',
                        originalDataField: 'Momproductionine',
                        type: Modalcontainer8082dgyjyheatdevicefromtDgYjylineManagement8a4aEntity
                    }),
                    __metadata("design:type", Modalcontainer8082dgyjyheatdevicefromtDgYjylineManagement8a4aEntity)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momproductionine", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momInstallationSitePlace',
                        originalDataField: 'MomInstallationSitePlace',
                        type: Modalcontainer8082dgyjyheatdevicefromtDGMOMGLHQYBZGLA8f0Entity
                    }),
                    __metadata("design:type", Modalcontainer8082dgyjyheatdevicefromtDGMOMGLHQYBZGLA8f0Entity)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momInstallationSitePlace", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momLationSiteJob',
                        originalDataField: 'MomLationSiteJob',
                        type: Modalcontainer8082dgyjyheatdevicefromtGCJMHQYGZZXGL912bEntity
                    }),
                    __metadata("design:type", Modalcontainer8082dgyjyheatdevicefromtGCJMHQYGZZXGL912bEntity)
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity.prototype, "momLationSiteJob", void 0);
                Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity = __decorate([
                    NgEntity({
                        originalCode: "DGMOMGLSYMXTSJSBTZ",
                        nodeCode: "dgmomglsymxtsjsbtzs"
                    })
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity);
                return Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity;
            }(Entity));

            var Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZProxy = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZProxy, _super);
                function Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZProxy(httpClient, uriService) {
                    var _this = _super.call(this, httpClient, uriService) || this;
                    _this.apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgyjyheatdevicefromt_frm';
                    _this.baseUri = uriService.extendUri(_this.apiUrl);
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZProxy.prototype.IsDelete = function (mainID, sonID) {
                    var uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/isdelete', {});
                    var url = uri.toString();
                    var method = 'PUT';
                    var options = {
                        params: {},
                        headers: {},
                        body: {
                            requestInfo: null,
                            mainID: mainID,
                            sonID: sonID,
                        }
                    };
                    return this.invoke(url, method, options);
                };
                Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZProxy = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [HttpClient,
                        UriService])
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZProxy);
                return Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZProxy;
            }(BefProxy));

            var Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZRepository = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZRepository, _super);
                function Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZRepository(injector) {
                    var _this = _super.call(this, injector) || this;
                    _this.name = 'Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZRepository';
                    _this.paginationInfo = {};
                    _this.proxy = injector.get(Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZProxy, null);
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZRepository = __decorate([
                    Injectable(),
                    NgRepository({
                        apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgyjyheatdevicefromt_frm',
                        entityType: Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZEntity
                    }),
                    __metadata("design:paramtypes", [Injector])
                ], Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZRepository);
                return Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZRepository;
            }(BefRepository));

            var lang$1 = { "zh-CHS": { "button-add": "新增", "button-edit": "编辑", "button-approve": "提交审批", "button-cancel-approve": "取消提交审批", "TextBox/momEquipment_b0af8dfa_86bo/placeHolder": "", "momInstallationSitePlace_74fe379e_papf": "安装位置", "TextBox/momInstallationSitePlace_74fe379e_papf/placeHolder": "", "momLationSiteJob_e98f0990_xb5w": "工作中心", "TextBox/momLationSiteJob_e98f0990_xb5w/placeHolder": "", "TextBox/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/placeHolder": "", "TextBox/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/placeHolder": "", "momEquipment_b0af8dfa_86bo": "炉型", "EnumField/momEquipment_b0af8dfa_86bo/placeHolder": "", "EnumField/momEquipment_b0af8dfa_86bo/enumData/0": "正火", "EnumField/momEquipment_b0af8dfa_86bo/enumData/1": "淬火", "EnumField/momEquipment_b0af8dfa_86bo/enumData/2": "回火", "EnumField/momEquipment_b0af8dfa_86bo/enumData/3": "退火", "LookupEdit/momEquipmentSize_a3453a22_5vln/placeHolder": "", "LookupEdit/momEquipmentSize_a3453a22_5vln/dialogTitle": "", "TextBox/momBy10_654e9973_fylp/placeHolder": "", "root-component": "", "root-layout": "", "page-header": "", "header-nav": "", "header-title-container": "", "page-header-title": "", "title": "热处理设备维护", "page-header-toolbar": "", "button-save": "保存", "button-cancel": "取消", "main-container": "", "like-card-container": "", "basic-form-component-ref": "", "basic-form-component": "", "basic-form-section": "", "Section/basic-form-section/mainTitle": "基本信息", "Section/basic-form-section/subTitle": "", "basic-form-layout": "", "momEquipmentNumber_b5dcc878_ajv3": "设备编号", "TextBox/momEquipmentNumber_b5dcc878_ajv3/placeHolder": "", "momEquipmentName_92359b1f_hqez": "设备名称", "TextBox/momEquipmentName_92359b1f_hqez/placeHolder": "", "momBy10_654e9973_fylp": "炉型", "LookupEdit/momBy10_654e9973_fylp/placeHolder": "", "LookupEdit/momBy10_654e9973_fylp/dialogTitle": "", "momEquipmentSize_a3453a22_5vln": "炉型尺寸", "TextBox/momEquipmentSize_a3453a22_5vln/placeHolder": "", "momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4": "工作中心", "LookupEdit/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/placeHolder": "", "LookupEdit/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/dialogTitle": "", "momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla": "安装位置", "LookupEdit/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/placeHolder": "", "LookupEdit/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/dialogTitle": "", "momHeatLength_03b6c777_o2ru": "热处理长度", "NumberSpinner/momHeatLength_03b6c777_o2ru/placeHolder": "", "momHeatHeight_5e30170b_jn5f": "热处理高度", "NumberSpinner/momHeatHeight_5e30170b_jn5f/placeHolder": "", "momHeatWidth_4b0c944d_pcl3": "热处理宽度", "NumberSpinner/momHeatWidth_4b0c944d_pcl3/placeHolder": "", "momMaxiWeighing_8ceb0ab2_xfas": "最大可承重", "NumberSpinner/momMaxiWeighing_8ceb0ab2_xfas/placeHolder": "", "momRemarks_1d5e26d8_t62p": "备注", "MultiTextBox/momRemarks_1d5e26d8_t62p/placeHolder": "" } };
            var scope$1 = "modalcontainer_8082_dgyjyheatdevicefromt";
            var Modalcontainer8082dgyjyheatdevicefromtLangPipe = /** @class */ (function () {
                function Modalcontainer8082dgyjyheatdevicefromtLangPipe(translate, http) {
                    this.translate = translate;
                    this.http = http;
                }
                Modalcontainer8082dgyjyheatdevicefromtLangPipe.prototype.transform = function (key, langCode, defaultValue, useScope) {
                    if (useScope === true && scope$1) {
                        key = scope$1 + "_" + key;
                    }
                    var translateValue = this.translate.instant(key);
                    if (translateValue == "JitI18nDefaultValue") {
                        return defaultValue ? defaultValue : "";
                    }
                    return translateValue;
                };
                Modalcontainer8082dgyjyheatdevicefromtLangPipe = __decorate([
                    Pipe({ name: 'lang' }),
                    __metadata("design:paramtypes", [TranslateService, HttpClient])
                ], Modalcontainer8082dgyjyheatdevicefromtLangPipe);
                return Modalcontainer8082dgyjyheatdevicefromtLangPipe;
            }());
            var Modalcontainer8082dgyjyheatdevicefromtSafeHtmlPipe = /** @class */ (function () {
                function Modalcontainer8082dgyjyheatdevicefromtSafeHtmlPipe(sanitizer) {
                    this.sanitizer = sanitizer;
                }
                Modalcontainer8082dgyjyheatdevicefromtSafeHtmlPipe.prototype.transform = function (url) {
                    if (!url) {
                        url = "";
                    }
                    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
                };
                Modalcontainer8082dgyjyheatdevicefromtSafeHtmlPipe = __decorate([
                    Pipe({ name: 'safeHtml' }),
                    __metadata("design:paramtypes", [DomSanitizer])
                ], Modalcontainer8082dgyjyheatdevicefromtSafeHtmlPipe);
                return Modalcontainer8082dgyjyheatdevicefromtSafeHtmlPipe;
            }());
            var Modalcontainer8082dgyjyheatdevicefromtLangService = /** @class */ (function () {
                function Modalcontainer8082dgyjyheatdevicefromtLangService(translate) {
                    this.translate = translate;
                }
                Modalcontainer8082dgyjyheatdevicefromtLangService.prototype.transform = function (key, langCode, defaultValue, useScope) {
                    if (useScope === true && scope$1) {
                        key = scope$1 + "_" + key;
                    }
                    var translateValue = this.translate.instant(key);
                    if (translateValue == "JitI18nDefaultValue") {
                        return defaultValue ? defaultValue : "";
                    }
                    return translateValue;
                };
                Modalcontainer8082dgyjyheatdevicefromtLangService.prototype.getCurrentLanguage = function () {
                    return this.translate.currentLang;
                };
                Modalcontainer8082dgyjyheatdevicefromtLangService = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [TranslateService])
                ], Modalcontainer8082dgyjyheatdevicefromtLangService);
                return Modalcontainer8082dgyjyheatdevicefromtLangService;
            }());
            var Modalcontainer8082dgyjyheatdevicefromtTranslateResolveService = /** @class */ (function () {
                function Modalcontainer8082dgyjyheatdevicefromtTranslateResolveService(translate, http) {
                    this.translate = translate;
                    this.http = http;
                    translate.defaultLang = 'zh-CHS';
                    translate.setTranslation('zh-CHS', lang$1['zh-CHS']);
                }
                Modalcontainer8082dgyjyheatdevicefromtTranslateResolveService.prototype.resolve = function (route, state) {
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
                        var httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/version.json?v=" + new Date().getTime()).pipe(switchMap(function (data) {
                            var currentVersion = null;
                            if (data instanceof Array) {
                                var versionKey_1 = "dgyjyheatdevicefromt/" + langCode + ".json";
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
                Modalcontainer8082dgyjyheatdevicefromtTranslateResolveService = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [TranslateService, HttpClient])
                ], Modalcontainer8082dgyjyheatdevicefromtTranslateResolveService);
                return Modalcontainer8082dgyjyheatdevicefromtTranslateResolveService;
            }());

            var Modalcontainer8082dgyjyheatdevicefromtRootViewmodelForm = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtRootViewmodelForm, _super);
                function Modalcontainer8082dgyjyheatdevicefromtRootViewmodelForm() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodelForm = __decorate([
                    Injectable(),
                    NgValidateForm({
                        formGroupName: '设备台账',
                        enableValidate: false
                    }),
                    Injectable()
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelForm);
                return Modalcontainer8082dgyjyheatdevicefromtRootViewmodelForm;
            }(Form));

            var ɵ0$3 = function (context) { return context.state === 'init'; }, ɵ1$2 = function (context) { return context.state === 'init'; }, ɵ2$2 = function (context) { return context.state === 'init'; }, ɵ3$2 = function (context) { return context.state === 'add' || context.state === 'edit'; }, ɵ4$1 = function (context) { return context.state === 'init'; }, ɵ5$1 = function (context) { return context.state === 'add' || context.state === 'edit'; }, ɵ6 = function (context) { return context.state === 'init'; }, ɵ7 = function (context) { return context.state === 'add' || context.state === 'edit'; }, ɵ8 = function (context) { return context.state === 'add' || context.state === 'edit'; }, ɵ9 = function (context) { return context.state === 'add' || context.state === 'edit'; };
            var Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine, _super);
                function Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgState({ name: "新增" }),
                    __metadata("design:type", State)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "add", void 0);
                __decorate([
                    NgState({
                        initialState: true,
                        name: "初始"
                    }),
                    __metadata("design:type", State)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "init", void 0);
                __decorate([
                    NgState({ name: "编辑" }),
                    __metadata("design:type", State)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "edit", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ0$3
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "canRemove", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ1$2
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "canCancelApprove", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ2$2
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "canApprove", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ3$2
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "editable", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ4$1
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "canEdit", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ5$1
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "canRemoveDetail", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ6
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "canAdd", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ7
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "canSave", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ8
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "canCancel", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ9
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "canAddDetail", void 0);
                __decorate([
                    NgAction({
                        transitTo: 'init'
                    }),
                    __metadata("design:type", Function)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "Cancel", void 0);
                __decorate([
                    NgAction({
                        transitTo: 'add'
                    }),
                    __metadata("design:type", Function)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "Create", void 0);
                __decorate([
                    NgAction({
                        transitTo: 'edit'
                    }),
                    __metadata("design:type", Function)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "Edit", void 0);
                __decorate([
                    NgAction({
                        transitTo: 'init'
                    }),
                    __metadata("design:type", Function)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine.prototype, "Save", void 0);
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine = __decorate([
                    Injectable()
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine);
                return Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine;
            }(StateMachine));

            var Modalcontainer8082dgyjyheatdevicefromtRootViewmodelUIState = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtRootViewmodelUIState, _super);
                function Modalcontainer8082dgyjyheatdevicefromtRootViewmodelUIState() {
                    var _this = _super !== null && _super.apply(this, arguments) || this;
                    _this.gzzx = '';
                    return _this;
                }
                __decorate([
                    NgParam({ originalDataType: "String", category: "locale" }),
                    __metadata("design:type", String)
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelUIState.prototype, "gzzx", void 0);
                Modalcontainer8082dgyjyheatdevicefromtRootViewmodelUIState = __decorate([
                    Injectable()
                ], Modalcontainer8082dgyjyheatdevicefromtRootViewmodelUIState);
                return Modalcontainer8082dgyjyheatdevicefromtRootViewmodelUIState;
            }(UIState));

            var Modalcontainer8082dgyjyheatdevicefromtLoad1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtLoad1Handler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtLoad1Handler(_NavigationMiddlewareService1, _CommandService1) {
                    var _this = _super.call(this) || this;
                    _this._NavigationMiddlewareService1 = _NavigationMiddlewareService1;
                    _this._CommandService1 = _CommandService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtLoad1Handler.prototype.schedule = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtLoad1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Load1'
                    }),
                    __metadata("design:paramtypes", [NavigationMiddlewareService,
                        CommandService])
                ], Modalcontainer8082dgyjyheatdevicefromtLoad1Handler);
                return Modalcontainer8082dgyjyheatdevicefromtLoad1Handler;
            }(CommandHandler));

            var Modalcontainer8082dgyjyheatdevicefromtLoadAndAdd1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtLoadAndAdd1Handler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtLoadAndAdd1Handler(_CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtLoadAndAdd1Handler.prototype.schedule = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtLoadAndAdd1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'LoadAndAdd1'
                    }),
                    __metadata("design:paramtypes", [CardDataService,
                        StateMachineService])
                ], Modalcontainer8082dgyjyheatdevicefromtLoadAndAdd1Handler);
                return Modalcontainer8082dgyjyheatdevicefromtLoadAndAdd1Handler;
            }(CommandHandler));

            var Modalcontainer8082dgyjyheatdevicefromtLoadAndView1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtLoadAndView1Handler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtLoadAndView1Handler(_CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtLoadAndView1Handler.prototype.schedule = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtLoadAndView1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'LoadAndView1'
                    }),
                    __metadata("design:paramtypes", [CardDataService,
                        StateMachineService])
                ], Modalcontainer8082dgyjyheatdevicefromtLoadAndView1Handler);
                return Modalcontainer8082dgyjyheatdevicefromtLoadAndView1Handler;
            }(CommandHandler));

            var Modalcontainer8082dgyjyheatdevicefromtLoadAndEdit1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtLoadAndEdit1Handler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtLoadAndEdit1Handler(_CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtLoadAndEdit1Handler.prototype.schedule = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtLoadAndEdit1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'LoadAndEdit1'
                    }),
                    __metadata("design:paramtypes", [CardDataService,
                        StateMachineService])
                ], Modalcontainer8082dgyjyheatdevicefromtLoadAndEdit1Handler);
                return Modalcontainer8082dgyjyheatdevicefromtLoadAndEdit1Handler;
            }(CommandHandler));

            var Modalcontainer8082dgyjyheatdevicefromtAdd1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtAdd1Handler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtAdd1Handler(_CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtAdd1Handler.prototype.schedule = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtAdd1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Add1'
                    }),
                    __metadata("design:paramtypes", [CardDataService,
                        StateMachineService])
                ], Modalcontainer8082dgyjyheatdevicefromtAdd1Handler);
                return Modalcontainer8082dgyjyheatdevicefromtAdd1Handler;
            }(CommandHandler));

            var Modalcontainer8082dgyjyheatdevicefromtEdit1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtEdit1Handler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtEdit1Handler(_CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtEdit1Handler.prototype.schedule = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtEdit1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Edit1'
                    }),
                    __metadata("design:paramtypes", [CardDataService,
                        StateMachineService])
                ], Modalcontainer8082dgyjyheatdevicefromtEdit1Handler);
                return Modalcontainer8082dgyjyheatdevicefromtEdit1Handler;
            }(CommandHandler));

            var Modalcontainer8082dgyjyheatdevicefromtSave1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtSave1Handler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtSave1Handler(_ValidationService1, _EndEditService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ValidationService1 = _ValidationService1;
                    _this._EndEditService1 = _EndEditService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtSave1Handler.prototype.schedule = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtSave1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Save1'
                    }),
                    __metadata("design:paramtypes", [ValidationService,
                        EndEditService,
                        CardDataService,
                        StateMachineService])
                ], Modalcontainer8082dgyjyheatdevicefromtSave1Handler);
                return Modalcontainer8082dgyjyheatdevicefromtSave1Handler;
            }(CommandHandler));

            var Modalcontainer8082dgyjyheatdevicefromtCancel1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtCancel1Handler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtCancel1Handler(_ValidationService1, _EndEditService1, _PaginationService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ValidationService1 = _ValidationService1;
                    _this._EndEditService1 = _EndEditService1;
                    _this._PaginationService1 = _PaginationService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtCancel1Handler.prototype.schedule = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtCancel1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Cancel1'
                    }),
                    __metadata("design:paramtypes", [ValidationService,
                        EndEditService,
                        PaginationService,
                        CardDataService,
                        StateMachineService])
                ], Modalcontainer8082dgyjyheatdevicefromtCancel1Handler);
                return Modalcontainer8082dgyjyheatdevicefromtCancel1Handler;
            }(CommandHandler));

            var Modalcontainer8082dgyjyheatdevicefromtChangeItem1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtChangeItem1Handler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtChangeItem1Handler(_ChangeItemService1, _PaginationService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ChangeItemService1 = _ChangeItemService1;
                    _this._PaginationService1 = _PaginationService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtChangeItem1Handler.prototype.schedule = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtChangeItem1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'ChangeItem1'
                    }),
                    __metadata("design:paramtypes", [ChangeItemService,
                        PaginationService,
                        CardDataService,
                        StateMachineService])
                ], Modalcontainer8082dgyjyheatdevicefromtChangeItem1Handler);
                return Modalcontainer8082dgyjyheatdevicefromtChangeItem1Handler;
            }(CommandHandler));

            var Modalcontainer8082dgyjyheatdevicefromtChangeItem2Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtChangeItem2Handler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtChangeItem2Handler(_ChangeItemService1, _PaginationService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ChangeItemService1 = _ChangeItemService1;
                    _this._PaginationService1 = _PaginationService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtChangeItem2Handler.prototype.schedule = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtChangeItem2Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'ChangeItem2'
                    }),
                    __metadata("design:paramtypes", [ChangeItemService,
                        PaginationService,
                        CardDataService,
                        StateMachineService])
                ], Modalcontainer8082dgyjyheatdevicefromtChangeItem2Handler);
                return Modalcontainer8082dgyjyheatdevicefromtChangeItem2Handler;
            }(CommandHandler));

            var Modalcontainer8082dgyjyheatdevicefromtsubmitWithBizDefKey1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtsubmitWithBizDefKey1Handler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtsubmitWithBizDefKey1Handler(_WfTaskHandlerService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._WfTaskHandlerService1 = _WfTaskHandlerService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtsubmitWithBizDefKey1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('submitWithBizDefKey', function (context) {
                        var args = [
                            '{COMMAND~/params/dataId}',
                            '{COMMAND~/params/bizDefKey}'
                        ];
                        return _this.invoke(_this._WfTaskHandlerService1, 'submitWithBizDefKey', args, context);
                    });
                    this.addTask('update', function (context) {
                        var args = [];
                        return _this.invoke(_this._CardDataService1, 'update', args, context);
                    });
                    this.addTask('transit', function (context) {
                        var args = [
                            '{COMMAND~/params/action}'
                        ];
                        return _this.invoke(_this._StateMachineService1, 'transit', args, context);
                    });
                    this.addLink('submitWithBizDefKey', 'update', "1==1");
                    this.addLink('update', 'transit', "1==1");
                };
                Modalcontainer8082dgyjyheatdevicefromtsubmitWithBizDefKey1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'submitWithBizDefKey1'
                    }),
                    __metadata("design:paramtypes", [WfTaskHandlerService,
                        CardDataService,
                        StateMachineService])
                ], Modalcontainer8082dgyjyheatdevicefromtsubmitWithBizDefKey1Handler);
                return Modalcontainer8082dgyjyheatdevicefromtsubmitWithBizDefKey1Handler;
            }(CommandHandler));

            var Modalcontainer8082dgyjyheatdevicefromtcancelSubmitWithDataId1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtcancelSubmitWithDataId1Handler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtcancelSubmitWithDataId1Handler(_WfTaskHandlerService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._WfTaskHandlerService1 = _WfTaskHandlerService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtcancelSubmitWithDataId1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('cancelSubmitWithDataId', function (context) {
                        var args = [
                            '{COMMAND~/params/dataId}',
                            '{COMMAND~/params/bizDefKey}'
                        ];
                        return _this.invoke(_this._WfTaskHandlerService1, 'cancelSubmitWithDataId', args, context);
                    });
                    this.addTask('update', function (context) {
                        var args = [];
                        return _this.invoke(_this._CardDataService1, 'update', args, context);
                    });
                    this.addTask('transit', function (context) {
                        var args = [
                            '{COMMAND~/params/action}'
                        ];
                        return _this.invoke(_this._StateMachineService1, 'transit', args, context);
                    });
                    this.addLink('cancelSubmitWithDataId', 'update', "1==1");
                    this.addLink('update', 'transit', "1==1");
                };
                Modalcontainer8082dgyjyheatdevicefromtcancelSubmitWithDataId1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'cancelSubmitWithDataId1'
                    }),
                    __metadata("design:paramtypes", [WfTaskHandlerService,
                        CardDataService,
                        StateMachineService])
                ], Modalcontainer8082dgyjyheatdevicefromtcancelSubmitWithDataId1Handler);
                return Modalcontainer8082dgyjyheatdevicefromtcancelSubmitWithDataId1Handler;
            }(CommandHandler));

            var Modalcontainer8082dgyjyheatdevicefromtrootviewmodelSaveAndClose1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtrootviewmodelSaveAndClose1Handler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtrootviewmodelSaveAndClose1Handler(_ValidationService1, _ListDataService1, _EndEditService1, _NavigationService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ValidationService1 = _ValidationService1;
                    _this._ListDataService1 = _ListDataService1;
                    _this._EndEditService1 = _EndEditService1;
                    _this._NavigationService1 = _NavigationService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtrootviewmodelSaveAndClose1Handler.prototype.schedule = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtrootviewmodelSaveAndClose1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelSaveAndClose1'
                    }),
                    __metadata("design:paramtypes", [ValidationService,
                        ListDataService,
                        EndEditService,
                        NavigationService,
                        StateMachineService])
                ], Modalcontainer8082dgyjyheatdevicefromtrootviewmodelSaveAndClose1Handler);
                return Modalcontainer8082dgyjyheatdevicefromtrootviewmodelSaveAndClose1Handler;
            }(CommandHandler));

            var Modalcontainer8082dgyjyheatdevicefromtrootviewmodelClose1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtrootviewmodelClose1Handler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtrootviewmodelClose1Handler(_EndEditService1, _NavigationService1) {
                    var _this = _super.call(this) || this;
                    _this._EndEditService1 = _EndEditService1;
                    _this._NavigationService1 = _NavigationService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtrootviewmodelClose1Handler.prototype.schedule = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtrootviewmodelClose1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelClose1'
                    }),
                    __metadata("design:paramtypes", [EndEditService,
                        NavigationService])
                ], Modalcontainer8082dgyjyheatdevicefromtrootviewmodelClose1Handler);
                return Modalcontainer8082dgyjyheatdevicefromtrootviewmodelClose1Handler;
            }(CommandHandler));

            var ɵ0$4 = resolveBasePath;
            var Modalcontainer8082dgyjyheatdevicefromtRootComponent = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtRootComponent, _super);
                function Modalcontainer8082dgyjyheatdevicefromtRootComponent(wizardSer, keybindingService, langService, route, router, rootElement, localizationService, frmI18nSettingService, frameworkService, applicationParamsService, verifyService, stateMachine, sanitizer, injector) {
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
                            "text": _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_button-save", _this.lang, "保存"),
                            "resourceId": "modalcontainer_8082_dgyjyheatdevicefromt_button-save",
                            "isDP": false,
                            "class": "btn-primary",
                            "tipsEnable": false,
                            "icon": "",
                            "children": []
                        }, {
                            "id": "button-cancel",
                            "text": _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_button-cancel", _this.lang, "取消"),
                            "resourceId": "modalcontainer_8082_dgyjyheatdevicefromt_button-cancel",
                            "isDP": false,
                            "tipsEnable": false,
                            "icon": "",
                            "children": []
                        }
                    ];
                    _this.pageHeaderToolbarToolbarItemsStates = {
                        'button-save': !_this.viewModel.stateMachine['canSave'],
                        'button-cancel': !_this.viewModel.stateMachine['canCancel'],
                    };
                    _this.pageHeaderToolbarToolbarItemsVisibleStates = {
                        'button-save': true,
                        'button-cancel': true,
                    };
                    _this.tabsToolbarStates = {};
                    _this.tabsToolbarVisibleStates = {};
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
                Modalcontainer8082dgyjyheatdevicefromtRootComponent.prototype.ngOnInit = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtRootComponent.prototype.ngAfterViewInit = function () {
                    _super.prototype.ngAfterViewInit.call(this);
                };
                Modalcontainer8082dgyjyheatdevicefromtRootComponent.prototype.ngOnDestroy = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtRootComponent.prototype.handleSizeChange = function (size) {
                    this.size = size;
                };
                Modalcontainer8082dgyjyheatdevicefromtRootComponent.prototype.onFormLoad = function () {
                    this.viewModel.Load1();
                };
                Modalcontainer8082dgyjyheatdevicefromtRootComponent.prototype.pageHeaderToolbarClickHandler = function (args) {
                    switch (args.id) {
                        case 'button-save':
                            this.viewModel.rootviewmodelSaveAndClose1(args);
                            this.trigger('save');
                            break;
                        case 'button-cancel':
                            this.viewModel.rootviewmodelClose1(args);
                            break;
                    }
                };
                __decorate([
                    HostBinding('class'),
                    __metadata("design:type", Object)
                ], Modalcontainer8082dgyjyheatdevicefromtRootComponent.prototype, "cls", void 0);
                Modalcontainer8082dgyjyheatdevicefromtRootComponent = __decorate([
                    Component({
                        selector: 'app-dgyjyheatdevicefromtvv9zcomponentdgyjyheatdevicefromtrootcomponent',
                        templateUrl: './rootcomponent.html',
                        styleUrls: ['./rootcomponent.scss'],
                        providers: [
                            FARRIS_DEVKIT_FRAME_PROVIDERS,
                            FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
                            { provide: FRAME_ID, useValue: 'DgYjyheatDeviceFromT-vv9z-component_dgyjyheatdevicefromt_root-component' },
                            { provide: BindingData, useClass: BindingData },
                            { provide: Repository, useExisting: Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZRepository },
                            Modalcontainer8082dgyjyheatdevicefromtLangService,
                            { provide: NAMESPACE, useValue: 'DgYjyheatDeviceFromT-vv9z-component_dgyjyheatdevicefromt' },
                            { provide: ServerSideToken, useClass: BefLookupRestService },
                            { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
                            { provide: Form, useClass: Modalcontainer8082dgyjyheatdevicefromtRootViewmodelForm },
                            { provide: StateMachine, useClass: Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine },
                            { provide: UIState, useClass: Modalcontainer8082dgyjyheatdevicefromtRootViewmodelUIState },
                            FrameworkSessionService,
                            UriService,
                            { provide: FORM_METADATA_ID_TOKEN, useValue: '0df9c9fe-ce62-4488-b587-103808e7b534' },
                            Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZProxy,
                            Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZRepository,
                            { provide: ViewModel, useClass: Modalcontainer8082dgyjyheatdevicefromtRootViewmodel },
                            { provide: Declaration, useClass: Modalcontainer8082dgyjyheatdevicefromtEventDeclaration },
                            { provide: TranslateToken, useExisting: Modalcontainer8082dgyjyheatdevicefromtLangService },
                            { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: true },
                            { provide: WEBAPI_PREFIX_TOKEN, useFactory: ɵ0$4, deps: [GSPFrameworkCommonService] },
                            VerifyDetailService,
                            { provide: WFSubmiteService, useClass: WFSubmiteService },
                            { provide: CloudprintService, useClass: CloudprintService },
                            { provide: WFFlowchartService, useClass: WFFlowchartService },
                            FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS,
                            FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS,
                            FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS,
                            FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS,
                            { provide: EXCEPTION_HANDLER, useValue: null },
                            { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
                            { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtLoad1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtLoadAndAdd1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtLoadAndView1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtLoadAndEdit1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtAdd1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtEdit1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtSave1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtCancel1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtChangeItem1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtChangeItem2Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtsubmitWithBizDefKey1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtcancelSubmitWithDataId1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtrootviewmodelSaveAndClose1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtrootviewmodelClose1Handler, multi: true },
                        ]
                    }),
                    __metadata("design:paramtypes", [WizardService,
                        KeybindingService,
                        Modalcontainer8082dgyjyheatdevicefromtLangService,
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
                ], Modalcontainer8082dgyjyheatdevicefromtRootComponent);
                return Modalcontainer8082dgyjyheatdevicefromtRootComponent;
            }(FrameComponent));

            var FORM_CONTROLS = {
                'modalcontainer_8082': Modalcontainer8082dgyjyheatdevicefromtRootComponent
            };
            var ɵ0$5 = resolveBasePath, ɵ1$3 = FORM_CONTROLS;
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
                            "id": "button-edit",
                            "text": _this.langService.transform("button-edit", _this.lang, "编辑"),
                            "resourceId": "button-edit",
                            "isDP": false,
                            "class": "btn-primary",
                            "tipsEnable": false,
                            "icon": "",
                            "children": []
                        }
                    ];
                    _this.pageHeaderToolbarToolbarItemsStates = {
                        'button-edit': !_this.viewModel.stateMachine['canEdit'],
                    };
                    _this.pageHeaderToolbarToolbarItemsVisibleStates = {
                        'button-edit': true,
                    };
                    _this.tabsToolbarStates = {};
                    _this.tabsToolbarVisibleStates = {};
                    _this.sectionsToolbarStates = {};
                    _this.sectionsToolbarVisibleStates = {};
                    _this.querySchemeSection = {
                        position: 'inHead',
                        contents: []
                    };
                    _this.SectionqueryschemesectionMainTitle = _this.langService.transform("Section/query-scheme-section/mainTitle", _this.lang, "主标题");
                    _this.SectionqueryschemesectionSubTitle = _this.langService.transform("Section/query-scheme-section/subTitle", _this.lang, "");
                    _this.filterTextqueryscheme1 = _this.langService.transform("QueryScheme/query-scheme-1/filterText", _this.lang, "");
                    _this.QuerySolutionqueryscheme1 = _this.langService.transform("query-scheme-1", _this.lang, "默认筛选方案");
                    _this.fieldConfigsqueryscheme1 = [
                        {
                            "id": "0100f19d-08ea-4d62-b359-d7e5b2dbd79c",
                            "labelCode": "ID",
                            "code": "ID",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/0100f19d-08ea-4d62-b359-d7e5b2dbd79c", _this.lang, "主键"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/0100f19d-08ea-4d62-b359-d7e5b2dbd79c/placeHolder", _this.lang, ""),
                            "control": { "id": "0100f19d-08ea-4d62-b359-d7e5b2dbd79c", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "9f35b420-349d-4700-be9f-d5bfcfd2a9ee",
                            "labelCode": "Version",
                            "code": "Version",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/9f35b420-349d-4700-be9f-d5bfcfd2a9ee", _this.lang, "版本"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/9f35b420-349d-4700-be9f-d5bfcfd2a9ee/placeHolder", _this.lang, ""),
                            "control": { "id": "9f35b420-349d-4700-be9f-d5bfcfd2a9ee", "controltype": "date", "require": false, "format": "yyyy-MM-dd", "weekSelect": false, "startFieldCode": "Version", "endFieldCode": "Version" }
                        },
                        {
                            "id": "6b2308bf-0101-468f-ae3f-40c76c0f06b0",
                            "labelCode": "BillStatus.BillState",
                            "code": "BillState",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0", _this.lang, "状态"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/placeHolder", _this.lang, ""),
                            "control": {
                                "controltype": "dropdown",
                                "require": false,
                                "valueType": "1",
                                "multiSelect": false,
                                "idField": "value",
                                "textField": "name",
                                "enumValues": [
                                    {
                                        "value": "Billing",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing", _this.lang, "制单")
                                    },
                                    {
                                        "value": "SubmitApproval",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval", _this.lang, "提交审批")
                                    },
                                    {
                                        "value": "Approved",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved", _this.lang, "审批通过")
                                    },
                                    {
                                        "value": "ApprovalNotPassed",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/6b2308bf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed", _this.lang, "审批不通过")
                                    }
                                ]
                            }
                        },
                        {
                            "id": "3f10af48-ad8f-4da3-a430-c8a7f2162135",
                            "labelCode": "ProcessInstance.ProcessInstance",
                            "code": "ProcessInstance",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/3f10af48-ad8f-4da3-a430-c8a7f2162135", _this.lang, "流程实例"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/3f10af48-ad8f-4da3-a430-c8a7f2162135/placeHolder", _this.lang, ""),
                            "control": { "id": "3f10af48-ad8f-4da3-a430-c8a7f2162135", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "7de89932-8422-4bb8-9e33-2be945bcab9c",
                            "labelCode": "MomEquipmentNumber",
                            "code": "MomEquipmentNumber",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/7de89932-8422-4bb8-9e33-2be945bcab9c", _this.lang, "设备编号"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/7de89932-8422-4bb8-9e33-2be945bcab9c/placeHolder", _this.lang, ""),
                            "control": { "id": "7de89932-8422-4bb8-9e33-2be945bcab9c", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "14b39f0e-e55e-4e09-ac65-43d5ba81acc2",
                            "labelCode": "MomEquipmentName",
                            "code": "MomEquipmentName",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/14b39f0e-e55e-4e09-ac65-43d5ba81acc2", _this.lang, "设备名称"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/14b39f0e-e55e-4e09-ac65-43d5ba81acc2/placeHolder", _this.lang, ""),
                            "control": { "id": "14b39f0e-e55e-4e09-ac65-43d5ba81acc2", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "9d1e9497-e568-4e35-b414-24f7114fff3a",
                            "labelCode": "MomSpecificationModel",
                            "code": "MomSpecificationModel",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/9d1e9497-e568-4e35-b414-24f7114fff3a", _this.lang, "规格型号"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/9d1e9497-e568-4e35-b414-24f7114fff3a/placeHolder", _this.lang, ""),
                            "control": { "id": "9d1e9497-e568-4e35-b414-24f7114fff3a", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "be25afeb-0481-4881-9908-ce35ddb6ffcd",
                            "labelCode": "MomTypeNumber",
                            "code": "MomTypeNumber",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/be25afeb-0481-4881-9908-ce35ddb6ffcd", _this.lang, "类型编号"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/be25afeb-0481-4881-9908-ce35ddb6ffcd/placeHolder", _this.lang, ""),
                            "control": { "id": "be25afeb-0481-4881-9908-ce35ddb6ffcd", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "ffc7a563-f85c-410a-917c-e40b8a636a17",
                            "labelCode": "MomTypeName",
                            "code": "MomTypeName",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/ffc7a563-f85c-410a-917c-e40b8a636a17", _this.lang, "类型名称"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/ffc7a563-f85c-410a-917c-e40b8a636a17/placeHolder", _this.lang, ""),
                            "control": { "id": "ffc7a563-f85c-410a-917c-e40b8a636a17", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "4361f2ec-6bcd-4c4c-a0f1-a0ac12e922e1",
                            "labelCode": "MomEquipmentPrimarySecondary",
                            "code": "MomEquipmentPrimarySecondary",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/4361f2ec-6bcd-4c4c-a0f1-a0ac12e922e1", _this.lang, "设备主次"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/4361f2ec-6bcd-4c4c-a0f1-a0ac12e922e1/placeHolder", _this.lang, ""),
                            "control": { "id": "4361f2ec-6bcd-4c4c-a0f1-a0ac12e922e1", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "70db1784-d6d5-478c-9adb-af63a6be6b94",
                            "labelCode": "MomFunctionLocation",
                            "code": "MomFunctionLocation",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/70db1784-d6d5-478c-9adb-af63a6be6b94", _this.lang, "功能位置"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/70db1784-d6d5-478c-9adb-af63a6be6b94/placeHolder", _this.lang, ""),
                            "control": { "id": "70db1784-d6d5-478c-9adb-af63a6be6b94", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "1f2e5304-90c5-4c22-bea8-ac1e4393fd9b",
                            "labelCode": "MomInstallationLocation",
                            "code": "MomInstallationLocation",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/1f2e5304-90c5-4c22-bea8-ac1e4393fd9b", _this.lang, "安装地点"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/1f2e5304-90c5-4c22-bea8-ac1e4393fd9b/placeHolder", _this.lang, ""),
                            "control": { "id": "1f2e5304-90c5-4c22-bea8-ac1e4393fd9b", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "72788e6b-158e-4674-a388-0b1c091af8cc",
                            "labelCode": "MomWorkshop.MomWorkshop",
                            "code": "MomWorkshop",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/72788e6b-158e-4674-a388-0b1c091af8cc", _this.lang, "所属车间"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/72788e6b-158e-4674-a388-0b1c091af8cc/placeHolder", _this.lang, ""),
                            "control": { "id": "72788e6b-158e-4674-a388-0b1c091af8cc", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "85dc0464-53fc-4ef1-9cab-41f957de3dd4",
                            "labelCode": "MomWorkshop.MomWorkshop_ID",
                            "code": "ID",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/85dc0464-53fc-4ef1-9cab-41f957de3dd4", _this.lang, "主键"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/85dc0464-53fc-4ef1-9cab-41f957de3dd4/placeHolder", _this.lang, ""),
                            "control": { "id": "85dc0464-53fc-4ef1-9cab-41f957de3dd4", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "4997c4e9-1d97-4682-adf0-2f2f3808952e",
                            "labelCode": "MomWorkshop.MomWorkshop_MomFactoryName",
                            "code": "MomFactoryName",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/4997c4e9-1d97-4682-adf0-2f2f3808952e", _this.lang, "工厂名称"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/4997c4e9-1d97-4682-adf0-2f2f3808952e/placeHolder", _this.lang, ""),
                            "control": { "id": "4997c4e9-1d97-4682-adf0-2f2f3808952e", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "30ac565a-eb5f-4e59-940b-09749da75eb1",
                            "labelCode": "MomDepartmentCharge",
                            "code": "MomDepartmentCharge",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/30ac565a-eb5f-4e59-940b-09749da75eb1", _this.lang, "分管部门"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/30ac565a-eb5f-4e59-940b-09749da75eb1/placeHolder", _this.lang, ""),
                            "control": { "id": "30ac565a-eb5f-4e59-940b-09749da75eb1", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "89ca1621-ef76-4123-956f-1667a46c1b0d",
                            "labelCode": "MomSupplier",
                            "code": "MomSupplier",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/89ca1621-ef76-4123-956f-1667a46c1b0d", _this.lang, "供货商"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/89ca1621-ef76-4123-956f-1667a46c1b0d/placeHolder", _this.lang, ""),
                            "control": { "id": "89ca1621-ef76-4123-956f-1667a46c1b0d", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "85d3a2e2-c4b1-45ec-834d-628cd708a35d",
                            "labelCode": "MomDateManufacture",
                            "code": "MomDateManufacture",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/85d3a2e2-c4b1-45ec-834d-628cd708a35d", _this.lang, "生产日期"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/85d3a2e2-c4b1-45ec-834d-628cd708a35d/placeHolder", _this.lang, ""),
                            "control": { "id": "85d3a2e2-c4b1-45ec-834d-628cd708a35d", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "575a7197-9795-4a5a-ba36-5fe6375d768e",
                            "labelCode": "MomDeviceStatus",
                            "code": "MomDeviceStatus",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/575a7197-9795-4a5a-ba36-5fe6375d768e", _this.lang, "设备状态"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/575a7197-9795-4a5a-ba36-5fe6375d768e/placeHolder", _this.lang, ""),
                            "control": { "id": "575a7197-9795-4a5a-ba36-5fe6375d768e", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "e763a7bf-3183-426d-8b39-b3645fb4e9bc",
                            "labelCode": "MomBy1",
                            "code": "MomBy1",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/e763a7bf-3183-426d-8b39-b3645fb4e9bc", _this.lang, "数据当前操作状态"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/e763a7bf-3183-426d-8b39-b3645fb4e9bc/placeHolder", _this.lang, ""),
                            "control": { "id": "e763a7bf-3183-426d-8b39-b3645fb4e9bc", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "9404453f-9075-4a13-a651-13a3b883ab30",
                            "labelCode": "MomBy2",
                            "code": "MomBy2",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/9404453f-9075-4a13-a651-13a3b883ab30", _this.lang, "备用字段2"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/9404453f-9075-4a13-a651-13a3b883ab30/placeHolder", _this.lang, ""),
                            "control": { "id": "9404453f-9075-4a13-a651-13a3b883ab30", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "31a8e41f-27a3-445d-bcf7-bd4d7db9a426",
                            "labelCode": "MomBy3",
                            "code": "MomBy3",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/31a8e41f-27a3-445d-bcf7-bd4d7db9a426", _this.lang, "备用字段3"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/31a8e41f-27a3-445d-bcf7-bd4d7db9a426/placeHolder", _this.lang, ""),
                            "control": { "id": "31a8e41f-27a3-445d-bcf7-bd4d7db9a426", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "6d846226-96a0-4d3e-b16e-e3167a03f1bb",
                            "labelCode": "MomBy4",
                            "code": "MomBy4",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/6d846226-96a0-4d3e-b16e-e3167a03f1bb", _this.lang, "备用字段4"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/6d846226-96a0-4d3e-b16e-e3167a03f1bb/placeHolder", _this.lang, ""),
                            "control": { "id": "6d846226-96a0-4d3e-b16e-e3167a03f1bb", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "ea092493-14cf-41c8-8779-91f8652af22c",
                            "labelCode": "MomBy5",
                            "code": "MomBy5",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/ea092493-14cf-41c8-8779-91f8652af22c", _this.lang, "备用字段5"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/ea092493-14cf-41c8-8779-91f8652af22c/placeHolder", _this.lang, ""),
                            "control": { "id": "ea092493-14cf-41c8-8779-91f8652af22c", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "f4cbf150-d51d-49c9-b60e-0ca69a8c432b",
                            "labelCode": "MomBy6",
                            "code": "MomBy6",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/f4cbf150-d51d-49c9-b60e-0ca69a8c432b", _this.lang, "备用字段6"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/f4cbf150-d51d-49c9-b60e-0ca69a8c432b/placeHolder", _this.lang, ""),
                            "control": { "id": "f4cbf150-d51d-49c9-b60e-0ca69a8c432b", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "ba68ffc2-e52f-44ed-857c-2bcf9b07139e",
                            "labelCode": "MomBy7",
                            "code": "MomBy7",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/ba68ffc2-e52f-44ed-857c-2bcf9b07139e", _this.lang, "备用字段7"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/ba68ffc2-e52f-44ed-857c-2bcf9b07139e/placeHolder", _this.lang, ""),
                            "control": { "id": "ba68ffc2-e52f-44ed-857c-2bcf9b07139e", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "900bf8dc-1ce0-49b8-84ae-bd98ae0e0de4",
                            "labelCode": "MomBy8",
                            "code": "MomBy8",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/900bf8dc-1ce0-49b8-84ae-bd98ae0e0de4", _this.lang, "备用字段8"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/900bf8dc-1ce0-49b8-84ae-bd98ae0e0de4/placeHolder", _this.lang, ""),
                            "control": { "id": "900bf8dc-1ce0-49b8-84ae-bd98ae0e0de4", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "e3065734-e1b9-4a99-bc54-0c23ad259816",
                            "labelCode": "MomBy9",
                            "code": "MomBy9",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/e3065734-e1b9-4a99-bc54-0c23ad259816", _this.lang, "备用字段9"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/e3065734-e1b9-4a99-bc54-0c23ad259816/placeHolder", _this.lang, ""),
                            "control": { "id": "e3065734-e1b9-4a99-bc54-0c23ad259816", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "4aeb19b1-4c95-41e6-a54e-16d6bc2597a8",
                            "labelCode": "MomBy10",
                            "code": "MomBy10",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/4aeb19b1-4c95-41e6-a54e-16d6bc2597a8", _this.lang, "备用字段10"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/4aeb19b1-4c95-41e6-a54e-16d6bc2597a8/placeHolder", _this.lang, ""),
                            "control": { "id": "4aeb19b1-4c95-41e6-a54e-16d6bc2597a8", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "4d58cbc7-cbd0-415b-b9b5-2dd85c02e3d8",
                            "labelCode": "MomCreateEdit.CreatedBy",
                            "code": "CreatedBy",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-cbd0-415b-b9b5-2dd85c02e3d8", _this.lang, "创建人"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", _this.lang, ""),
                            "control": { "id": "4d58cbc7-cbd0-415b-b9b5-2dd85c02e3d8", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "4d58cbc7-1961-459e-8e08-c613ea144d1c",
                            "labelCode": "MomCreateEdit.CreatedOn",
                            "code": "CreatedOn",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-1961-459e-8e08-c613ea144d1c", _this.lang, "创建时间"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-1961-459e-8e08-c613ea144d1c/placeHolder", _this.lang, ""),
                            "control": { "id": "4d58cbc7-1961-459e-8e08-c613ea144d1c", "controltype": "date", "require": false, "format": "yyyy-MM-dd", "weekSelect": false, "startFieldCode": "CreatedOn", "endFieldCode": "CreatedOn" }
                        },
                        {
                            "id": "4d58cbc7-db7d-4441-a911-2d11ca7e8a44",
                            "labelCode": "MomCreateEdit.LastChangedBy",
                            "code": "LastChangedBy",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-db7d-4441-a911-2d11ca7e8a44", _this.lang, "最后修改人"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-db7d-4441-a911-2d11ca7e8a44/placeHolder", _this.lang, ""),
                            "control": { "id": "4d58cbc7-db7d-4441-a911-2d11ca7e8a44", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "4d58cbc7-495b-4f29-a8fa-30644dd72fe6",
                            "labelCode": "MomCreateEdit.LastChangedOn",
                            "code": "LastChangedOn",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-495b-4f29-a8fa-30644dd72fe6", _this.lang, "最后修改时间"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/4d58cbc7-495b-4f29-a8fa-30644dd72fe6/placeHolder", _this.lang, ""),
                            "control": { "id": "4d58cbc7-495b-4f29-a8fa-30644dd72fe6", "controltype": "date", "require": false, "format": "yyyy-MM-dd", "weekSelect": false, "startFieldCode": "LastChangedOn", "endFieldCode": "LastChangedOn" }
                        },
                        {
                            "id": "ad43240e-dc27-4d99-9425-451e194bcd3b",
                            "labelCode": "MomlsAbandon",
                            "code": "MomlsAbandon",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/ad43240e-dc27-4d99-9425-451e194bcd3b", _this.lang, "是否弃用(0:否，1: 是)"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/ad43240e-dc27-4d99-9425-451e194bcd3b/placeHolder", _this.lang, ""),
                            "control": { "id": "ad43240e-dc27-4d99-9425-451e194bcd3b", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "14656e75-63f1-4d69-abe4-353de08f292f",
                            "labelCode": "MomDataState",
                            "code": "MomDataState",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/14656e75-63f1-4d69-abe4-353de08f292f", _this.lang, "数据状态(0:有效，1:无效)"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/14656e75-63f1-4d69-abe4-353de08f292f/placeHolder", _this.lang, ""),
                            "control": { "id": "14656e75-63f1-4d69-abe4-353de08f292f", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "3041b0d6-c4c4-41c6-b6cb-292c9f31177c",
                            "labelCode": "MomOrgMy.MomOrgMy",
                            "code": "MomOrgMy",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/3041b0d6-c4c4-41c6-b6cb-292c9f31177c", _this.lang, "所属车间组织"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/3041b0d6-c4c4-41c6-b6cb-292c9f31177c/placeHolder", _this.lang, ""),
                            "control": { "id": "3041b0d6-c4c4-41c6-b6cb-292c9f31177c", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "6ba52a56-4ae4-4244-9648-b29551880181",
                            "labelCode": "MomOrgMy.MomOrgMy_ID",
                            "code": "ID",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/6ba52a56-4ae4-4244-9648-b29551880181", _this.lang, "ID"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/6ba52a56-4ae4-4244-9648-b29551880181/placeHolder", _this.lang, ""),
                            "control": { "id": "6ba52a56-4ae4-4244-9648-b29551880181", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "0570af02-231d-47a0-b1c8-5566231aade0",
                            "labelCode": "MomOrgMy.MomOrgMy_code",
                            "code": "code",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/0570af02-231d-47a0-b1c8-5566231aade0", _this.lang, "编号"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/0570af02-231d-47a0-b1c8-5566231aade0/placeHolder", _this.lang, ""),
                            "control": { "id": "0570af02-231d-47a0-b1c8-5566231aade0", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "884da61c-a7a0-4717-9ad0-597a71b7be98",
                            "labelCode": "MomOrgMy.MomOrgMy_name",
                            "code": "name",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/884da61c-a7a0-4717-9ad0-597a71b7be98", _this.lang, "名称"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/884da61c-a7a0-4717-9ad0-597a71b7be98/placeHolder", _this.lang, ""),
                            "control": { "id": "884da61c-a7a0-4717-9ad0-597a71b7be98", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "6f7921ff-b2b6-4ff2-bcc4-5c4d5534d02c",
                            "labelCode": "MomOrgMy.MomOrgMy_treeinfo.ParentElement",
                            "code": "ParentElement",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-b2b6-4ff2-bcc4-5c4d5534d02c", _this.lang, "父节点字段"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-b2b6-4ff2-bcc4-5c4d5534d02c/placeHolder", _this.lang, ""),
                            "control": { "id": "6f7921ff-b2b6-4ff2-bcc4-5c4d5534d02c", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "6f7921ff-f606-4999-ae4a-1357b2970daa",
                            "labelCode": "MomOrgMy.MomOrgMy_treeinfo.Sequence",
                            "code": "Sequence",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-f606-4999-ae4a-1357b2970daa", _this.lang, "顺序号"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-f606-4999-ae4a-1357b2970daa/placeHolder", _this.lang, ""),
                            "control": { "id": "6f7921ff-f606-4999-ae4a-1357b2970daa", "controltype": "number", "require": false, "className": "", "textAlign": "left", "precision": 0, "isBigNumber": false }
                        },
                        {
                            "id": "6f7921ff-09d1-42ed-9cd0-b823d9098a5d",
                            "labelCode": "MomOrgMy.MomOrgMy_treeinfo.Layer",
                            "code": "Layer",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-09d1-42ed-9cd0-b823d9098a5d", _this.lang, "级数"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-09d1-42ed-9cd0-b823d9098a5d/placeHolder", _this.lang, ""),
                            "control": { "id": "6f7921ff-09d1-42ed-9cd0-b823d9098a5d", "controltype": "number", "require": false, "className": "", "textAlign": "left", "precision": 0, "isBigNumber": false }
                        },
                        {
                            "id": "6f7921ff-c6cd-46a5-b05f-9f25f02edf7f",
                            "labelCode": "MomOrgMy.MomOrgMy_treeinfo.IsDetail",
                            "code": "IsDetail",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f", _this.lang, "是否明细"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f/placeHolder", _this.lang, ""),
                            "control": {
                                "controltype": "dropdown",
                                "require": false,
                                "valueType": "2",
                                "multiSelect": false,
                                "idField": "value",
                                "textField": "name",
                                "enumValues": [
                                    {
                                        "value": "true",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f/control/enumValues/true", _this.lang, "true")
                                    },
                                    {
                                        "value": "false",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/6f7921ff-c6cd-46a5-b05f-9f25f02edf7f/control/enumValues/false", _this.lang, "false")
                                    }
                                ]
                            }
                        },
                        {
                            "id": "5f8710d9-80fd-4d70-9a6f-a5866e7faf64",
                            "labelCode": "MomBy11",
                            "code": "MomBy11",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64", _this.lang, "逻辑删除"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64/placeHolder", _this.lang, ""),
                            "control": {
                                "controltype": "dropdown",
                                "require": false,
                                "valueType": "2",
                                "multiSelect": false,
                                "idField": "value",
                                "textField": "name",
                                "enumValues": [
                                    {
                                        "value": "true",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64/control/enumValues/true", _this.lang, "true")
                                    },
                                    {
                                        "value": "false",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/5f8710d9-80fd-4d70-9a6f-a5866e7faf64/control/enumValues/false", _this.lang, "false")
                                    }
                                ]
                            }
                        },
                        {
                            "id": "af916bf7-dfe1-4a95-8c29-84fc89c8c256",
                            "labelCode": "MomUpdateUser",
                            "code": "MomUpdateUser",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/af916bf7-dfe1-4a95-8c29-84fc89c8c256", _this.lang, "设备更新人"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/af916bf7-dfe1-4a95-8c29-84fc89c8c256/placeHolder", _this.lang, ""),
                            "control": { "id": "af916bf7-dfe1-4a95-8c29-84fc89c8c256", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5",
                            "labelCode": "Momproductionine.Momproductionine",
                            "code": "Momproductionine",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5", _this.lang, "关联产线管理"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5/placeHolder", _this.lang, ""),
                            "control": { "id": "8a4a98bc-b8ef-4d26-84da-2eb5c5c139d5", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "7026ff8b-74f8-4378-a8b5-80f71d47d693",
                            "labelCode": "Momproductionine.Momproductionine_ID",
                            "code": "ID",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/7026ff8b-74f8-4378-a8b5-80f71d47d693", _this.lang, "主键"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/7026ff8b-74f8-4378-a8b5-80f71d47d693/placeHolder", _this.lang, ""),
                            "control": { "id": "7026ff8b-74f8-4378-a8b5-80f71d47d693", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "7be7cd48-eefe-4065-bfc5-fd539f20678e",
                            "labelCode": "Momproductionine.Momproductionine_MomLineName",
                            "code": "MomLineName",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/7be7cd48-eefe-4065-bfc5-fd539f20678e", _this.lang, "产线名称"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/7be7cd48-eefe-4065-bfc5-fd539f20678e/placeHolder", _this.lang, ""),
                            "control": { "id": "7be7cd48-eefe-4065-bfc5-fd539f20678e", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "7f5a0041-8d44-4b6d-b979-3e8bbfd0e748",
                            "labelCode": "MomEnableStatus",
                            "code": "MomEnableStatus",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748", _this.lang, "启用状态"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748/placeHolder", _this.lang, ""),
                            "control": {
                                "controltype": "dropdown",
                                "require": false,
                                "valueType": "1",
                                "multiSelect": false,
                                "idField": "value",
                                "textField": "name",
                                "enumValues": [
                                    {
                                        "value": "0",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748/control/enumValues/0", _this.lang, "启用")
                                    },
                                    {
                                        "value": "1",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/7f5a0041-8d44-4b6d-b979-3e8bbfd0e748/control/enumValues/1", _this.lang, "禁用")
                                    }
                                ]
                            }
                        },
                        {
                            "id": "fce0a42a-dd4a-46ff-96fb-72ca9c358adf",
                            "labelCode": "MomEquipment",
                            "code": "MomEquipment",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf", _this.lang, "炉型"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/placeHolder", _this.lang, ""),
                            "control": {
                                "controltype": "dropdown",
                                "require": false,
                                "valueType": "1",
                                "multiSelect": false,
                                "idField": "value",
                                "textField": "name",
                                "enumValues": [
                                    {
                                        "value": "0",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/0", _this.lang, "正火")
                                    },
                                    {
                                        "value": "1",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/1", _this.lang, "淬火")
                                    },
                                    {
                                        "value": "2",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/2", _this.lang, "回火")
                                    },
                                    {
                                        "value": "3",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/3", _this.lang, "退火")
                                    }
                                ]
                            }
                        },
                        {
                            "id": "31218955-c75b-4091-890d-c12bcc3dcc4f",
                            "labelCode": "MomEquipmentSize",
                            "code": "MomEquipmentSize",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/31218955-c75b-4091-890d-c12bcc3dcc4f", _this.lang, "设备尺寸"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/31218955-c75b-4091-890d-c12bcc3dcc4f/placeHolder", _this.lang, ""),
                            "control": { "id": "31218955-c75b-4091-890d-c12bcc3dcc4f", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "8c35a4e8-92e5-4ab6-8068-03fae6a373cd",
                            "labelCode": "MomHeatLength",
                            "code": "MomHeatLength",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/8c35a4e8-92e5-4ab6-8068-03fae6a373cd", _this.lang, "热处理长度"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/8c35a4e8-92e5-4ab6-8068-03fae6a373cd/placeHolder", _this.lang, ""),
                            "control": { "id": "8c35a4e8-92e5-4ab6-8068-03fae6a373cd", "controltype": "number", "require": false, "className": "", "textAlign": "left", "precision": 2, "isBigNumber": false }
                        },
                        {
                            "id": "b7979d0b-7504-46f5-8a04-629e3c4ed5a2",
                            "labelCode": "MomHeatHeight",
                            "code": "MomHeatHeight",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/b7979d0b-7504-46f5-8a04-629e3c4ed5a2", _this.lang, "热处理高度"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/b7979d0b-7504-46f5-8a04-629e3c4ed5a2/placeHolder", _this.lang, ""),
                            "control": { "id": "b7979d0b-7504-46f5-8a04-629e3c4ed5a2", "controltype": "number", "require": false, "className": "", "textAlign": "left", "precision": 2, "isBigNumber": false }
                        },
                        {
                            "id": "9a0f74b0-16e9-43f8-8fe2-1e1c623fa63e",
                            "labelCode": "MomHeatWidth",
                            "code": "MomHeatWidth",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/9a0f74b0-16e9-43f8-8fe2-1e1c623fa63e", _this.lang, "热处理宽度"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/9a0f74b0-16e9-43f8-8fe2-1e1c623fa63e/placeHolder", _this.lang, ""),
                            "control": { "id": "9a0f74b0-16e9-43f8-8fe2-1e1c623fa63e", "controltype": "number", "require": false, "className": "", "textAlign": "left", "precision": 2, "isBigNumber": false }
                        },
                        {
                            "id": "97ba8190-f007-4308-b9e6-c29ef0f33e46",
                            "labelCode": "MomMaxiWeighing",
                            "code": "MomMaxiWeighing",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/97ba8190-f007-4308-b9e6-c29ef0f33e46", _this.lang, "最大可承重"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/97ba8190-f007-4308-b9e6-c29ef0f33e46/placeHolder", _this.lang, ""),
                            "control": { "id": "97ba8190-f007-4308-b9e6-c29ef0f33e46", "controltype": "number", "require": false, "className": "", "textAlign": "left", "precision": 2, "isBigNumber": false }
                        }
                    ];
                    _this.presetFieldConfigsqueryscheme1 = [
                        {
                            "id": "7de89932-8422-4bb8-9e33-2be945bcab9c",
                            "labelCode": "MomEquipmentNumber",
                            "code": "MomEquipmentNumber",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/7de89932-8422-4bb8-9e33-2be945bcab9c", _this.lang, "设备编号"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/7de89932-8422-4bb8-9e33-2be945bcab9c/placeHolder", _this.lang, ""),
                            "control": { "id": "7de89932-8422-4bb8-9e33-2be945bcab9c", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "14b39f0e-e55e-4e09-ac65-43d5ba81acc2",
                            "labelCode": "MomEquipmentName",
                            "code": "MomEquipmentName",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/14b39f0e-e55e-4e09-ac65-43d5ba81acc2", _this.lang, "设备名称"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/14b39f0e-e55e-4e09-ac65-43d5ba81acc2/placeHolder", _this.lang, ""),
                            "control": { "id": "14b39f0e-e55e-4e09-ac65-43d5ba81acc2", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "31218955-c75b-4091-890d-c12bcc3dcc4f",
                            "labelCode": "MomEquipmentSize",
                            "code": "MomEquipmentSize",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/31218955-c75b-4091-890d-c12bcc3dcc4f", _this.lang, "设备尺寸"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/31218955-c75b-4091-890d-c12bcc3dcc4f/placeHolder", _this.lang, ""),
                            "control": { "id": "31218955-c75b-4091-890d-c12bcc3dcc4f", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "fce0a42a-dd4a-46ff-96fb-72ca9c358adf",
                            "labelCode": "MomEquipment",
                            "code": "MomEquipment",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf", _this.lang, "炉型"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/placeHolder", _this.lang, ""),
                            "control": {
                                "controltype": "dropdown",
                                "require": false,
                                "valueType": "1",
                                "multiSelect": false,
                                "idField": "value",
                                "textField": "name",
                                "enumValues": [
                                    {
                                        "value": "0",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/0", _this.lang, "正火")
                                    },
                                    {
                                        "value": "1",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/1", _this.lang, "淬火")
                                    },
                                    {
                                        "value": "2",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/2", _this.lang, "回火")
                                    },
                                    {
                                        "value": "3",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/fce0a42a-dd4a-46ff-96fb-72ca9c358adf/control/enumValues/3", _this.lang, "退火")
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
                    _super.prototype.ngAfterViewInit.call(this);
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
                        case 'button-edit':
                            this.viewModel.rootviewmodelopenDialog1(args);
                            break;
                    }
                };
                RootComponent.prototype.save = function (currentComponent, eventArgs) {
                    currentComponent.viewModel.Load1.call(this, eventArgs);
                };
                __decorate([
                    HostBinding('class'),
                    __metadata("design:type", Object)
                ], RootComponent.prototype, "cls", void 0);
                __decorate([
                    NgSubscription({
                        name: 'save',
                        token: 'DgYjyheatDeviceFromZ-DgYjyheatDeviceFromT-4101401609',
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [RootComponent, Object]),
                    __metadata("design:returntype", void 0)
                ], RootComponent.prototype, "save", null);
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
                            { provide: Repository, useExisting: DGMOMGLSYMXTSJSBTZRepository },
                            LangService,
                            { provide: NAMESPACE, useValue: '' },
                            { provide: ServerSideToken, useClass: BefLookupRestService },
                            { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
                            { provide: Form, useClass: RootViewmodelForm },
                            { provide: StateMachine, useClass: RootViewmodelStateMachine },
                            { provide: UIState, useClass: RootViewmodelUIState },
                            FrameworkSessionService,
                            UriService,
                            { provide: FORM_METADATA_ID_TOKEN, useValue: 'b913f0d1-9547-4221-9a7b-159f46f97188' },
                            DGMOMGLSYMXTSJSBTZProxy,
                            DGMOMGLSYMXTSJSBTZRepository,
                            { provide: ViewModel, useClass: RootViewmodel },
                            { provide: Declaration, useClass: EventDeclaration },
                            { provide: TranslateToken, useExisting: LangService },
                            { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: false },
                            { provide: WEBAPI_PREFIX_TOKEN, useFactory: ɵ0$5, deps: [GSPFrameworkCommonService] },
                            VerifyDetailService,
                            { provide: WFSubmiteService, useClass: WFSubmiteService },
                            { provide: CloudprintService, useClass: CloudprintService },
                            { provide: WFFlowchartService, useClass: WFFlowchartService },
                            FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS,
                            FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS,
                            FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS,
                            FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS,
                            AppContext,
                            ComponentManagerService,
                            { provide: PARAM_TYPE_TRANSFORM_TOKEN, useValue: false },
                            { provide: FORM_ID, useValue: "5f69f738-31d3-41cc-b052-0f383012d2be" },
                            { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
                            { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
                            { provide: FARRIS_FORM_COMPONENTS, useValue: ɵ1$3 },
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
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: submitWithBizDefKey1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: cancelSubmitWithDataId1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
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
            var DgYjyheatDeviceFromZRoutingModule = /** @class */ (function () {
                function DgYjyheatDeviceFromZRoutingModule() {
                }
                DgYjyheatDeviceFromZRoutingModule = __decorate([
                    NgModule({
                        imports: [
                            RouterModule.forChild(routes)
                        ],
                        exports: [
                            RouterModule
                        ]
                    })
                ], DgYjyheatDeviceFromZRoutingModule);
                return DgYjyheatDeviceFromZRoutingModule;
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
                                    "resourceId": "momBy10_4aeb19b1_e3oa",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momBy10_4aeb19b1_e3oa",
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
                                        "path": "momBy10",
                                        "fullPath": "MomBy10",
                                        "isExpression": false,
                                        "value": "momBy10"
                                    },
                                    "dataField": "momBy10",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "炉型",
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
                                    "updateOn": "blur",
                                    "formatter": {
                                        "type": "none"
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momEnableStatus_7f5a0041_8hj7",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momEnableStatus_7f5a0041_8hj7",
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
                                        "path": "momEnableStatus",
                                        "fullPath": "MomEnableStatus",
                                        "isExpression": false,
                                        "value": "momEnableStatus"
                                    },
                                    "dataField": "momEnableStatus",
                                    "dataType": "enum",
                                    "multiLanguage": false,
                                    "caption": "启用状态",
                                    "draggable": false,
                                    "frozen": "none",
                                    "sortable": true,
                                    "resizeable": true,
                                    "enumData": [
                                        {
                                            "name": "启用",
                                            "value": "0"
                                        },
                                        {
                                            "name": "禁用",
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
                                        "type": "none"
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momEquipmentName_14b39f0e_lv9k",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momEquipmentName_14b39f0e_lv9k",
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
                                        "path": "momEquipmentName",
                                        "fullPath": "MomEquipmentName",
                                        "isExpression": false,
                                        "value": "momEquipmentName"
                                    },
                                    "dataField": "momEquipmentName",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "设备名称",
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
                                    "resourceId": "momEquipmentNumber_7de89932_1ev1",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momEquipmentNumber_7de89932_1ev1",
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
                                        "path": "momEquipmentNumber",
                                        "fullPath": "MomEquipmentNumber",
                                        "isExpression": false,
                                        "value": "momEquipmentNumber"
                                    },
                                    "dataField": "momEquipmentNumber",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "设备编号",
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
                                    "resourceId": "momEquipmentSize_31218955_lw30",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momEquipmentSize_31218955_lw30",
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
                                        "path": "momEquipmentSize",
                                        "fullPath": "MomEquipmentSize",
                                        "isExpression": false,
                                        "value": "momEquipmentSize"
                                    },
                                    "dataField": "momEquipmentSize",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "设备尺寸",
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
                                    "resourceId": "momMaxiWeighing_97ba8190_1pvu",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momMaxiWeighing_97ba8190_1pvu",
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
                                        "path": "momMaxiWeighing",
                                        "fullPath": "MomMaxiWeighing",
                                        "isExpression": false,
                                        "value": "momMaxiWeighing"
                                    },
                                    "dataField": "momMaxiWeighing",
                                    "dataType": "number",
                                    "multiLanguage": false,
                                    "caption": "最大可承重",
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
                                        "type": "number",
                                        "precision": 2,
                                        "thousand": ",",
                                        "decimal": "."
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_bb7c1871_k824",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_bb7c1871_k824",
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
                                        "path": "momInstallationSitePlace_MomInstallationSitePlace_MomTeamName",
                                        "fullPath": "MomInstallationSitePlace.MomInstallationSitePlace_MomTeamName",
                                        "isExpression": false,
                                        "value": "momInstallationSitePlace_MomInstallationSitePlace_MomTeamName"
                                    },
                                    "dataField": "momInstallationSitePlace.momInstallationSitePlace_MomTeamName",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "班组名称",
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
                                    "resourceId": "momLationSiteJob_MomLationSiteJob_MomWorkCenterName_bd2afed0_760i",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momLationSiteJob_MomLationSiteJob_MomWorkCenterName_bd2afed0_760i",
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
                                        "path": "momLationSiteJob_MomLationSiteJob_MomWorkCenterName",
                                        "fullPath": "MomLationSiteJob.MomLationSiteJob_MomWorkCenterName",
                                        "isExpression": false,
                                        "value": "momLationSiteJob_MomLationSiteJob_MomWorkCenterName"
                                    },
                                    "dataField": "momLationSiteJob.momLationSiteJob_MomWorkCenterName",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "工作中心名称",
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
                                    "resourceId": "momHeatLength_8c35a4e8_w8uu",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momHeatLength_8c35a4e8_w8uu",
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
                                        "path": "momHeatLength",
                                        "fullPath": "MomHeatLength",
                                        "isExpression": false,
                                        "value": "momHeatLength"
                                    },
                                    "dataField": "momHeatLength",
                                    "dataType": "number",
                                    "multiLanguage": false,
                                    "caption": "热处理长度",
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
                                        "type": "number",
                                        "precision": 2,
                                        "thousand": ",",
                                        "decimal": "."
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momHeatHeight_b7979d0b_n0lk",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momHeatHeight_b7979d0b_n0lk",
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
                                        "path": "momHeatHeight",
                                        "fullPath": "MomHeatHeight",
                                        "isExpression": false,
                                        "value": "momHeatHeight"
                                    },
                                    "dataField": "momHeatHeight",
                                    "dataType": "number",
                                    "multiLanguage": false,
                                    "caption": "热处理高度",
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
                                        "type": "number",
                                        "precision": 2,
                                        "thousand": ",",
                                        "decimal": "."
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momHeatWidth_9a0f74b0_7vz7",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momHeatWidth_9a0f74b0_7vz7",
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
                                        "path": "momHeatWidth",
                                        "fullPath": "MomHeatWidth",
                                        "isExpression": false,
                                        "value": "momHeatWidth"
                                    },
                                    "dataField": "momHeatWidth",
                                    "dataType": "number",
                                    "multiLanguage": false,
                                    "caption": "热处理宽度",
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
                                        "type": "number",
                                        "precision": 2,
                                        "thousand": ",",
                                        "decimal": "."
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momRemarks_4bd74698_z8f5",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momRemarks_4bd74698_z8f5",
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
                                        "path": "momRemarks",
                                        "fullPath": "MomRemarks",
                                        "isExpression": false,
                                        "value": "momRemarks"
                                    },
                                    "dataField": "momRemarks",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "备注",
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
                                    "updateOn": "blur",
                                    "formatter": {
                                        "type": "none"
                                    }
                                }
                            ],
                            "multiSelect": false,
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
                            loadCommandFrameId: '#{root-component}'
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
                        id: 'momEquipmentNumber',
                        name: "{{momEquipmentNumber_7de89932_1ev1}}",
                        binding: 'momEquipmentNumber',
                        updateOn: 'blur',
                        defaultI18nValue: '设备编号',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momEquipmentNumber", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momEquipmentName',
                        name: "{{momEquipmentName_14b39f0e_lv9k}}",
                        binding: 'momEquipmentName',
                        updateOn: 'blur',
                        defaultI18nValue: '设备名称',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momEquipmentName", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momEnableStatus',
                        name: "{{momEnableStatus_7f5a0041_8hj7}}",
                        binding: 'momEnableStatus',
                        updateOn: 'change',
                        defaultI18nValue: '启用状态',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momEnableStatus", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momEquipmentSize',
                        name: "{{momEquipmentSize_31218955_lw30}}",
                        binding: 'momEquipmentSize',
                        updateOn: 'blur',
                        defaultI18nValue: '设备尺寸',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momEquipmentSize", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momHeatLength',
                        name: "{{momHeatLength_8c35a4e8_w8uu}}",
                        binding: 'momHeatLength',
                        updateOn: 'blur',
                        defaultI18nValue: '热处理长度',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momHeatLength", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momHeatHeight',
                        name: "{{momHeatHeight_b7979d0b_n0lk}}",
                        binding: 'momHeatHeight',
                        updateOn: 'blur',
                        defaultI18nValue: '热处理高度',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momHeatHeight", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momHeatWidth',
                        name: "{{momHeatWidth_9a0f74b0_7vz7}}",
                        binding: 'momHeatWidth',
                        updateOn: 'blur',
                        defaultI18nValue: '热处理宽度',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momHeatWidth", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momMaxiWeighing',
                        name: "{{momMaxiWeighing_97ba8190_1pvu}}",
                        binding: 'momMaxiWeighing',
                        updateOn: 'blur',
                        defaultI18nValue: '最大可承重',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momMaxiWeighing", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momRemarks',
                        name: "{{momRemarks_4bd74698_z8f5}}",
                        binding: 'momRemarks',
                        updateOn: 'blur',
                        defaultI18nValue: '备注',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momRemarks", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momInstallationSitePlace.momInstallationSitePlace_MomTeamName',
                        name: "{{momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_bb7c1871_k824}}",
                        binding: 'momInstallationSitePlace.momInstallationSitePlace_MomTeamName',
                        updateOn: 'blur',
                        defaultI18nValue: '班组名称',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momInstallationSitePlace_MomInstallationSitePlace_MomTeamName", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momLationSiteJob.momLationSiteJob_MomWorkCenterName',
                        name: "{{momLationSiteJob_MomLationSiteJob_MomWorkCenterName_bd2afed0_760i}}",
                        binding: 'momLationSiteJob.momLationSiteJob_MomWorkCenterName',
                        updateOn: 'blur',
                        defaultI18nValue: '工作中心名称',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momLationSiteJob_MomLationSiteJob_MomWorkCenterName", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momBy10',
                        name: "{{momBy10_4aeb19b1_e3oa}}",
                        binding: 'momBy10',
                        updateOn: 'blur',
                        defaultI18nValue: '炉型',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momBy10", void 0);
                DataGridComponentViewmodelForm = __decorate([
                    Injectable(),
                    NgValidateForm({
                        formGroupName: '设备台账',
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
                    _this.tabsToolbarStates = {};
                    _this.tabsToolbarVisibleStates = {};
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
                                id: 'momBy10_4aeb19b1_e3oa',
                                field: 'momBy10',
                                width: 120,
                                title: this.langService.transform("momBy10_4aeb19b1_e3oa", this.lang, "炉型"),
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
                                id: 'momEnableStatus_7f5a0041_8hj7',
                                field: 'momEnableStatus',
                                width: 120,
                                title: this.langService.transform("momEnableStatus_7f5a0041_8hj7", this.lang, "启用状态"),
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
                                                "name": this.langService.transform("GridField/momEnableStatus_7f5a0041_8hj7/enumData/0", this.lang, "启用")
                                            },
                                            {
                                                "value": "1",
                                                "name": this.langService.transform("GridField/momEnableStatus_7f5a0041_8hj7/enumData/1", this.lang, "禁用")
                                            }
                                        ]
                                    }
                                }
                            },
                            {
                                id: 'momEquipmentName_14b39f0e_lv9k',
                                field: 'momEquipmentName',
                                width: 120,
                                title: this.langService.transform("momEquipmentName_14b39f0e_lv9k", this.lang, "设备名称"),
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
                                id: 'momEquipmentNumber_7de89932_1ev1',
                                field: 'momEquipmentNumber',
                                width: 120,
                                title: this.langService.transform("momEquipmentNumber_7de89932_1ev1", this.lang, "设备编号"),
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
                                id: 'momEquipmentSize_31218955_lw30',
                                field: 'momEquipmentSize',
                                width: 120,
                                title: this.langService.transform("momEquipmentSize_31218955_lw30", this.lang, "设备尺寸"),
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
                                id: 'momMaxiWeighing_97ba8190_1pvu',
                                field: 'momMaxiWeighing',
                                width: 120,
                                title: this.langService.transform("momMaxiWeighing_97ba8190_1pvu", this.lang, "最大可承重"),
                                dataType: 'number',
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
                                formatter: { "type": "number", "options": { "precision": 2, "thousand": ",", "decimal": "." } }
                            },
                            {
                                id: 'momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_bb7c1871_k824',
                                field: 'momInstallationSitePlace.momInstallationSitePlace_MomTeamName',
                                width: 120,
                                title: this.langService.transform("momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_bb7c1871_k824", this.lang, "班组名称"),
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
                                id: 'momLationSiteJob_MomLationSiteJob_MomWorkCenterName_bd2afed0_760i',
                                field: 'momLationSiteJob.momLationSiteJob_MomWorkCenterName',
                                width: 120,
                                title: this.langService.transform("momLationSiteJob_MomLationSiteJob_MomWorkCenterName_bd2afed0_760i", this.lang, "工作中心名称"),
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
                                id: 'momHeatLength_8c35a4e8_w8uu',
                                field: 'momHeatLength',
                                width: 120,
                                title: this.langService.transform("momHeatLength_8c35a4e8_w8uu", this.lang, "热处理长度"),
                                dataType: 'number',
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
                                formatter: { "type": "number", "options": { "precision": 2, "thousand": ",", "decimal": "." } }
                            },
                            {
                                id: 'momHeatHeight_b7979d0b_n0lk',
                                field: 'momHeatHeight',
                                width: 120,
                                title: this.langService.transform("momHeatHeight_b7979d0b_n0lk", this.lang, "热处理高度"),
                                dataType: 'number',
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
                                formatter: { "type": "number", "options": { "precision": 2, "thousand": ",", "decimal": "." } }
                            },
                            {
                                id: 'momHeatWidth_9a0f74b0_7vz7',
                                field: 'momHeatWidth',
                                width: 120,
                                title: this.langService.transform("momHeatWidth_9a0f74b0_7vz7", this.lang, "热处理宽度"),
                                dataType: 'number',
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
                                formatter: { "type": "number", "options": { "precision": 2, "thousand": ",", "decimal": "." } }
                            },
                            {
                                id: 'momRemarks_4bd74698_z8f5',
                                field: 'momRemarks',
                                width: 120,
                                title: this.langService.transform("momRemarks_4bd74698_z8f5", this.lang, "备注"),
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
                            }
                        ]
                    ];
                    this.viewModel.dataGridColumns = this.dataGridColumns;
                    this.viewModel.dataGridColumnsName = "dataGridColumns";
                    this.onFormLoad();
                };
                DataGridComponent.prototype.ngAfterViewInit = function () {
                    _super.prototype.ngAfterViewInit.call(this);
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
                            { provide: Repository, useExisting: DGMOMGLSYMXTSJSBTZRepository },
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
                    component: Modalcontainer8082dgyjyheatdevicefromtRootComponent,
                    children: [],
                    resolve: {
                        'translate': Modalcontainer8082dgyjyheatdevicefromtTranslateResolveService
                    }
                }
            ];
            var Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTRoutingModule = /** @class */ (function () {
                function Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTRoutingModule() {
                }
                Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTRoutingModule = __decorate([
                    NgModule({
                        imports: [
                            RouterModule.forChild(routes$1)
                        ],
                        exports: [
                            RouterModule
                        ]
                    })
                ], Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTRoutingModule);
                return Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTRoutingModule;
            }());

            var Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodel = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodel, _super);
                function Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodel() {
                    var _this = _super !== null && _super.apply(this, arguments) || this;
                    _this.bindingPath = '/';
                    _this.dom = {};
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodel.prototype.momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged = function (commandParam) { return; };
                Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodel.prototype.basicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1 = function (commandParam) { return; };
                __decorate([
                    NgCommand({
                        name: 'momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged',
                        params: {}
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodel.prototype, "momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged", null);
                __decorate([
                    NgCommand({
                        name: 'basicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1',
                        params: {
                            id: ''
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodel.prototype, "basicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1", null);
                Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodel = __decorate([
                    Injectable()
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodel);
                return Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodel;
            }(ViewModel));

            var Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm, _super);
                function Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgFormControl({
                        id: 'momEquipmentNumber_b5dcc878_ajv3',
                        name: "{{modalcontainer_8082_dgyjyheatdevicefromt_momEquipmentNumber_b5dcc878_ajv3}}",
                        binding: 'momEquipmentNumber',
                        updateOn: 'blur',
                        defaultI18nValue: '设备编号',
                        validRules: [
                            {
                                type: 'matches',
                                constraints: [''],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm.prototype, "momEquipmentNumber", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momEquipmentName_92359b1f_hqez',
                        name: "{{modalcontainer_8082_dgyjyheatdevicefromt_momEquipmentName_92359b1f_hqez}}",
                        binding: 'momEquipmentName',
                        updateOn: 'blur',
                        defaultI18nValue: '设备名称',
                        validRules: [
                            {
                                type: 'matches',
                                constraints: [''],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm.prototype, "momEquipmentName", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momRemarks_1d5e26d8_t62p',
                        name: "{{modalcontainer_8082_dgyjyheatdevicefromt_momRemarks_1d5e26d8_t62p}}",
                        binding: 'momRemarks',
                        updateOn: 'blur',
                        defaultI18nValue: '备注',
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm.prototype, "momRemarks", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momEquipmentSize_a3453a22_5vln',
                        name: "{{modalcontainer_8082_dgyjyheatdevicefromt_momEquipmentSize_a3453a22_5vln}}",
                        binding: 'momEquipmentSize',
                        updateOn: 'blur',
                        defaultI18nValue: '炉型尺寸',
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
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm.prototype, "momEquipmentSize", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momHeatLength_03b6c777_o2ru',
                        name: "{{modalcontainer_8082_dgyjyheatdevicefromt_momHeatLength_03b6c777_o2ru}}",
                        binding: 'momHeatLength',
                        updateOn: 'blur',
                        defaultI18nValue: '热处理长度',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            },
                            {
                                type: 'minValue',
                                constraints: [0.01],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm.prototype, "momHeatLength", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momHeatHeight_5e30170b_jn5f',
                        name: "{{modalcontainer_8082_dgyjyheatdevicefromt_momHeatHeight_5e30170b_jn5f}}",
                        binding: 'momHeatHeight',
                        updateOn: 'blur',
                        defaultI18nValue: '热处理高度',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            },
                            {
                                type: 'minValue',
                                constraints: [0.01],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm.prototype, "momHeatHeight", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momHeatWidth_4b0c944d_pcl3',
                        name: "{{modalcontainer_8082_dgyjyheatdevicefromt_momHeatWidth_4b0c944d_pcl3}}",
                        binding: 'momHeatWidth',
                        updateOn: 'blur',
                        defaultI18nValue: '热处理宽度',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            },
                            {
                                type: 'minValue',
                                constraints: [0.01],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm.prototype, "momHeatWidth", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momMaxiWeighing_8ceb0ab2_xfas',
                        name: "{{modalcontainer_8082_dgyjyheatdevicefromt_momMaxiWeighing_8ceb0ab2_xfas}}",
                        binding: 'momMaxiWeighing',
                        updateOn: 'blur',
                        defaultI18nValue: '最大可承重',
                        validRules: [
                            {
                                type: 'minValue',
                                constraints: [0.01],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm.prototype, "momMaxiWeighing", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4',
                        name: "{{modalcontainer_8082_dgyjyheatdevicefromt_momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4}}",
                        binding: 'momLationSiteJob.momLationSiteJob_MomWorkCenterName',
                        updateOn: 'blur',
                        valueChanged: 'basicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1',
                        defaultI18nValue: '工作中心',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm.prototype, "momLationSiteJob_MomLationSiteJob_MomWorkCenterName", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla',
                        name: "{{modalcontainer_8082_dgyjyheatdevicefromt_momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla}}",
                        binding: 'momInstallationSitePlace.momInstallationSitePlace_MomTeamName',
                        updateOn: 'blur',
                        defaultI18nValue: '安装位置',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm.prototype, "momInstallationSitePlace_MomInstallationSitePlace_MomTeamName", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momBy10_654e9973_fylp',
                        name: "{{modalcontainer_8082_dgyjyheatdevicefromt_momBy10_654e9973_fylp}}",
                        binding: 'momBy10',
                        updateOn: 'blur',
                        defaultI18nValue: '炉型',
                        validRules: [
                            {
                                type: 'required',
                                constraints: [true],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm.prototype, "momBy10", void 0);
                Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm = __decorate([
                    Injectable(),
                    NgValidateForm({
                        formGroupName: '设备台账',
                        enableValidate: true
                    }),
                    Injectable()
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm);
                return Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm;
            }(Form));

            var Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelUIState = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelUIState, _super);
                function Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelUIState() {
                    var _this = _super !== null && _super.apply(this, arguments) || this;
                    _this.isMomInstallationSitePlaceMomInstallationSitePlaceMomTeamNameReadonly = false;
                    return _this;
                }
                __decorate([
                    NgParam({ originalDataType: "Boolean", category: "locale" }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelUIState.prototype, "isMomInstallationSitePlaceMomInstallationSitePlaceMomTeamNameReadonly", void 0);
                Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelUIState = __decorate([
                    Injectable()
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelUIState);
                return Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelUIState;
            }(UIState));

            var DgYjyheatDeviceFromTFrmControllerService = /** @class */ (function () {
                function DgYjyheatDeviceFromTFrmControllerService(frameContext, bindingData) {
                    this.frameContext = frameContext;
                    this.bindingData = bindingData;
                }
                /**
                 * 工作中心绑定字段值变化后事件
                 * @remarks
                 * @returns
                 */
                DgYjyheatDeviceFromTFrmControllerService.prototype.momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged = function () {
                    this.bindingData.setValue(['momInstallationSitePlace', 'momInstallationSitePlace'], "", true, true);
                    this.bindingData.setValue(['momInstallationSitePlace', 'momInstallationSitePlace_ID'], "", true, true);
                    this.bindingData.setValue(['momInstallationSitePlace', 'momInstallationSitePlace_MomTeamName'], "", true, true);
                };
                DgYjyheatDeviceFromTFrmControllerService = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [FrameContext,
                        BindingData])
                ], DgYjyheatDeviceFromTFrmControllerService);
                return DgYjyheatDeviceFromTFrmControllerService;
            }());

            var Modalcontainer8082dgyjyheatdevicefromtmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChangedHandler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChangedHandler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChangedHandler(_DgYjyheatDeviceFromTFrmControllerService1) {
                    var _this = _super.call(this) || this;
                    _this._DgYjyheatDeviceFromTFrmControllerService1 = _DgYjyheatDeviceFromTFrmControllerService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChangedHandler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged', function (context) {
                        var args = [];
                        return _this.invoke(_this._DgYjyheatDeviceFromTFrmControllerService1, 'momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged', args, context);
                    });
                };
                Modalcontainer8082dgyjyheatdevicefromtmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChangedHandler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged'
                    }),
                    __metadata("design:paramtypes", [DgYjyheatDeviceFromTFrmControllerService])
                ], Modalcontainer8082dgyjyheatdevicefromtmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChangedHandler);
                return Modalcontainer8082dgyjyheatdevicefromtmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChangedHandler;
            }(CommandHandler));

            var Modalcontainer8082dgyjyheatdevicefromtbasicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtbasicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1Handler, _super);
                function Modalcontainer8082dgyjyheatdevicefromtbasicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1Handler(_DgYjyheatDeviceFromTFrmControllerService1) {
                    var _this = _super.call(this) || this;
                    _this._DgYjyheatDeviceFromTFrmControllerService1 = _DgYjyheatDeviceFromTFrmControllerService1;
                    return _this;
                }
                Modalcontainer8082dgyjyheatdevicefromtbasicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged', function (context) {
                        var args = [];
                        return _this.invoke(_this._DgYjyheatDeviceFromTFrmControllerService1, 'momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged', args, context);
                    });
                };
                Modalcontainer8082dgyjyheatdevicefromtbasicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'basicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1'
                    }),
                    __metadata("design:paramtypes", [DgYjyheatDeviceFromTFrmControllerService])
                ], Modalcontainer8082dgyjyheatdevicefromtbasicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1Handler);
                return Modalcontainer8082dgyjyheatdevicefromtbasicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1Handler;
            }(CommandHandler));

            var Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent = /** @class */ (function (_super) {
                __extends(Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent, _super);
                function Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent(wizardSer, keybindingService, langService, route, router, rootElement, localizationService, frmI18nSettingService, focusInvalidService, componentManagerService, sanitizer, injector) {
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
                    _this.tabsToolbarStates = {};
                    _this.tabsToolbarVisibleStates = {};
                    _this.SectionbasicformsectionMainTitle = _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_Section/basic-form-section/mainTitle", _this.lang, "基本信息");
                    _this.SectionbasicformsectionSubTitle = _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_Section/basic-form-section/subTitle", _this.lang, "");
                    _this.LookupEditmomBy10654e9973fylpDialogTitle = _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momBy10_654e9973_fylp/dialogTitle", _this.lang, "");
                    _this.momBy10_654e9973_fylp_PlaceHolder = _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momBy10_654e9973_fylp/placeHolder", _this.lang, "");
                    _this.momBy10_654e9973_fylpQuickSelect = {
                        "enable": false,
                        "showItemsCount": 10,
                        "showMore": true
                    };
                    _this.LookupEditmomLationSiteJobMomLationSiteJobMomWorkCenterName535c139c1th4DialogTitle = _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/dialogTitle", _this.lang, "");
                    _this.momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4_PlaceHolder = _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/placeHolder", _this.lang, "");
                    _this.momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4QuickSelect = {
                        "enable": false,
                        "showItemsCount": 10,
                        "showMore": true
                    };
                    _this.LookupEditmomInstallationSitePlaceMomInstallationSitePlaceMomTeamNamedea567719slaDialogTitle = _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/dialogTitle", _this.lang, "");
                    _this.momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla_PlaceHolder = _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/placeHolder", _this.lang, "");
                    _this.momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9slaQuickSelect = {
                        "enable": false,
                        "showItemsCount": 10,
                        "showMore": true
                    };
                    _this.momHeatLength_03b6c777_o2ru_PlaceHolder = _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_NumericBox/momHeatLength_03b6c777_o2ru/placeHolder", _this.lang, "");
                    _this.momHeatLength03b6c777O2ruTextOptions = {
                        "type": "number",
                        "useThousands": true,
                        "precision": 2,
                    };
                    _this.momHeatHeight_5e30170b_jn5f_PlaceHolder = _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_NumericBox/momHeatHeight_5e30170b_jn5f/placeHolder", _this.lang, "");
                    _this.momHeatHeight5e30170bJn5fTextOptions = {
                        "type": "number",
                        "useThousands": true,
                        "precision": 2,
                    };
                    _this.momHeatWidth_4b0c944d_pcl3_PlaceHolder = _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_NumericBox/momHeatWidth_4b0c944d_pcl3/placeHolder", _this.lang, "");
                    _this.momHeatWidth4b0c944dPcl3TextOptions = {
                        "type": "number",
                        "useThousands": true,
                        "precision": 2,
                    };
                    _this.momMaxiWeighing_8ceb0ab2_xfas_PlaceHolder = _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_NumericBox/momMaxiWeighing_8ceb0ab2_xfas/placeHolder", _this.lang, "");
                    _this.momMaxiWeighing8ceb0ab2XfasTextOptions = {
                        "type": "number",
                        "useThousands": true,
                        "precision": 2,
                    };
                    _this.momEquipmentNumber_b5dcc878_ajv3_PlaceHolder = _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momEquipmentNumber_b5dcc878_ajv3/placeHolder", _this.lang, "");
                    _this.momEquipmentName_92359b1f_hqez_PlaceHolder = _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momEquipmentName_92359b1f_hqez/placeHolder", _this.lang, "");
                    _this.momEquipmentSize_a3453a22_5vln_PlaceHolder = _this.langService.transform("modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momEquipmentSize_a3453a22_5vln/placeHolder", _this.lang, "");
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
                Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent.prototype.ngOnInit = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent.prototype.ngAfterViewInit = function () {
                    _super.prototype.ngAfterViewInit.call(this);
                    this.componentManagerService.appendControl('momBy10_654e9973_fylp', this.momBy10_654e9973_fylp);
                    this.componentManagerService.appendControl('momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4', this.momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4);
                    this.componentManagerService.appendControl('momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla', this.momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla);
                };
                Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent.prototype.ngOnDestroy = function () {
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
                Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent.prototype.handleSizeChange = function (size) {
                    this.size = size;
                };
                Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent.prototype.onFormLoad = function () {
                };
                __decorate([
                    ViewChild('momBy10_654e9973_fylp'),
                    __metadata("design:type", LookupGridComponent)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent.prototype, "momBy10_654e9973_fylp", void 0);
                __decorate([
                    ViewChild('momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4'),
                    __metadata("design:type", LookupGridComponent)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent.prototype, "momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4", void 0);
                __decorate([
                    ViewChild('momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla'),
                    __metadata("design:type", LookupGridComponent)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent.prototype, "momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla", void 0);
                __decorate([
                    HostBinding('class'),
                    __metadata("design:type", Object)
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent.prototype, "cls", void 0);
                Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent = __decorate([
                    Component({
                        selector: 'app-basicformcomponent',
                        templateUrl: './basicformcomponent.html',
                        styleUrls: ['./basicformcomponent.scss'],
                        providers: [
                            FARRIS_DEVKIT_FRAME_PROVIDERS,
                            FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
                            { provide: FRAME_ID, useValue: 'DgYjyheatDeviceFromT-vv9z-component_dgyjyheatdevicefromt_basic-form-component' },
                            { provide: BindingData, useClass: BindingData },
                            { provide: Repository, useExisting: Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZRepository },
                            Modalcontainer8082dgyjyheatdevicefromtLangService,
                            { provide: NAMESPACE, useValue: 'DgYjyheatDeviceFromT-vv9z-component_dgyjyheatdevicefromt' },
                            { provide: ServerSideToken, useClass: BefLookupRestService },
                            { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
                            { provide: Form, useClass: Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm },
                            { provide: UIState, useClass: Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelUIState },
                            DgYjyheatDeviceFromTFrmControllerService,
                            { provide: ViewModel, useClass: Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodel },
                            { provide: EXCEPTION_HANDLER, useValue: null },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChangedHandler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8082dgyjyheatdevicefromtbasicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1Handler, multi: true },
                        ]
                    }),
                    __metadata("design:paramtypes", [WizardService,
                        KeybindingService,
                        Modalcontainer8082dgyjyheatdevicefromtLangService,
                        ActivatedRoute,
                        Router,
                        ElementRef,
                        LocalizationService,
                        FrmI18nSettingService,
                        FocusInvalidService,
                        ComponentManagerService,
                        DomSanitizer,
                        Injector])
                ], Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent);
                return Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent;
            }(FrameComponent));

            var Modalcontainer8082dgyjyheatdevicefromtJitMissingTranslationHandler = /** @class */ (function () {
                function Modalcontainer8082dgyjyheatdevicefromtJitMissingTranslationHandler() {
                }
                Modalcontainer8082dgyjyheatdevicefromtJitMissingTranslationHandler.prototype.handle = function (params) {
                    return "JitI18nDefaultValue";
                };
                return Modalcontainer8082dgyjyheatdevicefromtJitMissingTranslationHandler;
            }());
            var ɵ0$6 = (createTranslateLoader$1), ɵ1$4 = localStorage.getItem('languageCode') || 'zh-CHS', ɵ2$3 = function () { return window.location.protocol + "//" + window.location.hostname + ":" + window.location.port; };
            var Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTModule = /** @class */ (function () {
                function Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTModule(trans) {
                    this.trans = trans;
                }
                Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTModule = __decorate([
                    NgModule({
                        exports: [
                            Modalcontainer8082dgyjyheatdevicefromtRootComponent
                        ],
                        bootstrap: [
                            Modalcontainer8082dgyjyheatdevicefromtRootComponent
                        ],
                        entryComponents: [
                            Modalcontainer8082dgyjyheatdevicefromtRootComponent
                        ],
                        declarations: [
                            Modalcontainer8082dgyjyheatdevicefromtLangPipe,
                            Modalcontainer8082dgyjyheatdevicefromtSafeHtmlPipe,
                            Modalcontainer8082dgyjyheatdevicefromtRootComponent,
                            Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent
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
                                missingTranslationHandler: { provide: MissingTranslationHandler, useClass: Modalcontainer8082dgyjyheatdevicefromtJitMissingTranslationHandler }
                            }),
                            VerifyDetailModule,
                            FarrisTooltipModule,
                            FarrisRTFModule,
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
                            Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTRoutingModule,
                        ],
                        providers: [
                            { provide: LOCALE_ID, useValue: ɵ1$4 },
                            Modalcontainer8082dgyjyheatdevicefromtTranslateResolveService,
                            FARRIS_DEVKIT_APP_PROVIDERS,
                            FrameworkVariableService,
                            FrmI18nSettingService,
                            FileViewerService,
                            { provide: FORM_PATH_TOKEN, useValue: '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheatdevicefromt/' },
                            { provide: BE_SERVER_URI_TOKEN, useFactory: ɵ2$3 }
                        ]
                    }),
                    __metadata("design:paramtypes", [Modalcontainer8082dgyjyheatdevicefromtTranslateResolveService])
                ], Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTModule);
                return Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTModule;
            }());
            function createTranslateLoader$1(http) {
                return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheatdevicefromt/i18n/', '.json');
            }

            var JitMissingTranslationHandler = /** @class */ (function () {
                function JitMissingTranslationHandler() {
                }
                JitMissingTranslationHandler.prototype.handle = function (params) {
                    return "JitI18nDefaultValue";
                };
                return JitMissingTranslationHandler;
            }());
            var ɵ0$7 = (createTranslateLoader$2), ɵ1$5 = localStorage.getItem('languageCode') || 'zh-CHS', ɵ2$4 = function () { return window.location.protocol + "//" + window.location.hostname + ":" + window.location.port; };
            var DgYjyheatDeviceFromZModule = /** @class */ (function () {
                function DgYjyheatDeviceFromZModule(trans) {
                    this.trans = trans;
                }
                DgYjyheatDeviceFromZModule = __decorate([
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
                                    useFactory: ɵ0$7,
                                    deps: [HttpClient]
                                },
                                missingTranslationHandler: { provide: MissingTranslationHandler, useClass: JitMissingTranslationHandler }
                            }),
                            VerifyDetailModule,
                            FarrisTooltipModule,
                            FarrisRTFModule,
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
                            DgYjyheatDeviceFromZRoutingModule,
                            Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTModule,
                        ],
                        providers: [
                            { provide: LOCALE_ID, useValue: ɵ1$5 },
                            TranslateResolveService,
                            FARRIS_DEVKIT_APP_PROVIDERS,
                            FrameworkVariableService,
                            FrmI18nSettingService,
                            FileViewerService,
                            { provide: FORM_PATH_TOKEN, useValue: '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheatdevicefromz/' },
                            { provide: BE_SERVER_URI_TOKEN, useFactory: ɵ2$4 }
                        ]
                    }),
                    __metadata("design:paramtypes", [TranslateResolveService])
                ], DgYjyheatDeviceFromZModule);
                return DgYjyheatDeviceFromZModule;
            }());
            function createTranslateLoader$2(http) {
                return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheatdevicefromz/i18n/', '.json');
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
                } return ad; }, View_DatagridComponent_0, RenderType_DatagridComponent)), ɵprd(4608, null, DatagridSmartFilterService, DatagridSmartFilterService, []), ɵprd(512, null, DatagridFacadeService, DatagridFacadeService, [HttpClient]), ɵprd(512, null, DatagridService, DatagridService, []), ɵdid(4, 6275072, [[1, 4], ["dataGridDataGrid", 4]], 1, DatagridComponent, [ChangeDetectorRef, ElementRef, Injector, NgZone, DatagridFacadeService, DatagridService, ApplicationRef, DomSanitizer, Renderer2], { id: [0, "id"], autoHeight: [1, "autoHeight"], maxHeight: [2, "maxHeight"], showBorder: [3, "showBorder"], striped: [4, "striped"], headerWrap: [5, "headerWrap"], footerHeight: [6, "footerHeight"], footerDataFrom: [7, "footerDataFrom"], footerPosition: [8, "footerPosition"], rowHeight: [9, "rowHeight"], fit: [10, "fit"], fitColumns: [11, "fitColumns"], autoFitColumns: [12, "autoFitColumns"], scrollBarShowMode: [13, "scrollBarShowMode"], showLineNumber: [14, "showLineNumber"], lineNumberTitle: [15, "lineNumberTitle"], lineNumberWidth: [16, "lineNumberWidth"], lockPagination: [17, "lockPagination"], pagination: [18, "pagination"], pageList: [19, "pageList"], pageSize: [20, "pageSize"], showPageList: [21, "showPageList"], showGotoInput: [22, "showGotoInput"], multiSelect: [23, "multiSelect"], showCheckbox: [24, "showCheckbox"], showAllCheckbox: [25, "showAllCheckbox"], checkOnSelect: [26, "checkOnSelect"], selectOnCheck: [27, "selectOnCheck"], selectionMode: [28, "selectionMode"], keepSelect: [29, "keepSelect"], useBlankWhenDataIsEmpty: [30, "useBlankWhenDataIsEmpty"], emptyDataHeight: [31, "emptyDataHeight"], fields: [32, "fields"], nowrap: [33, "nowrap"], virtualized: [34, "virtualized"], virtualizedAsyncLoad: [35, "virtualizedAsyncLoad"], editMode: [36, "editMode"], enableEditCellStyle: [37, "enableEditCellStyle"], selectOnEditing: [38, "selectOnEditing"], enableDragColumn: [39, "enableDragColumn"], expandGroupRows: [40, "expandGroupRows"], groupSummaryPosition: [41, "groupSummaryPosition"], showGroupColumn: [42, "showGroupColumn"], showRowGroupPanel: [43, "showRowGroupPanel"], AutoColumnWidthUseDblclick: [44, "AutoColumnWidthUseDblclick"], mergeCell: [45, "mergeCell"], enableSimpleMode: [46, "enableSimpleMode"], enableScheme: [47, "enableScheme"], clearSelectionsWhenDataIsEmpty: [48, "clearSelectionsWhenDataIsEmpty"], enableContextMenu: [49, "enableContextMenu"], enableHighlightCell: [50, "enableHighlightCell"] }, { pageSizeChanged: "pageSizeChanged", pageChanged: "pageChanged", filterChanged: "filterChanged", selectChanged: "selectChanged", unSelect: "unSelect", scrollYLoad: "scrollYLoad", checkedChange: "checkedChange" }), ɵqud(603979776, 9, { dgColumns: 1 }), ɵpad(6, 5), ɵdid(7, 737280, null, 0, FarrisDatagridUseBindingDataDirective, [BindingData, ViewModel, DatagridComponent], null, null), ɵdid(8, 737280, null, 0, EditableDirective, [BindingData, ViewModel, DatagridComponent, DateTimeHelperService, Injector, RuntimeStateService, DialogService$1, NgZone], { gridEditable: [0, "gridEditable"], disableGroupOnEditing: [1, "disableGroupOnEditing"] }, null), ɵdid(9, 147456, null, 0, FarrisDataGridEndEditDirective, [AppContext, DatagridComponent], null, null), ɵdid(10, 16384, null, 0, FarrisDataGridRemoteSummaryDirective, [ViewModel, DatagridComponent], { remoteSummaryCommand: [0, "remoteSummaryCommand"] }, null), ɵdid(11, 4407296, null, 0, DatagridComponentRefDirective, [Injector, DatagridComponent, ElementRef, FrameContext], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_3 = "dataGrid"; var currVal_4 = false; var currVal_5 = 300; var currVal_6 = false; var currVal_7 = true; var currVal_8 = false; var currVal_9 = 29; var currVal_10 = "client"; var currVal_11 = "bottom"; var currVal_12 = 30; var currVal_13 = true; var currVal_14 = true; var currVal_15 = false; var currVal_16 = "auto"; var currVal_17 = false; var currVal_18 = _co.dataGridlineNumberTitle; var currVal_19 = 36; var currVal_20 = (_co.viewModel.stateMachine && _co.viewModel.stateMachine["editable"]); var currVal_21 = true; var currVal_22 = _ck(_v, 6, 0, 10, 20, 30, 50, 100); var currVal_23 = 20; var currVal_24 = false; var currVal_25 = false; var currVal_26 = false; var currVal_27 = false; var currVal_28 = false; var currVal_29 = false; var currVal_30 = false; var currVal_31 = "default"; var currVal_32 = true; var currVal_33 = false; var currVal_34 = 36; var currVal_35 = _co.viewModel.dataGridColumns; var currVal_36 = true; var currVal_37 = false; var currVal_38 = false; var currVal_39 = "cell"; var currVal_40 = false; var currVal_41 = false; var currVal_42 = false; var currVal_43 = true; var currVal_44 = "groupFooterRow"; var currVal_45 = true; var currVal_46 = false; var currVal_47 = true; var currVal_48 = false; var currVal_49 = false; var currVal_50 = false; var currVal_51 = true; var currVal_52 = false; var currVal_53 = false; _ck(_v, 4, 1, [currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21, currVal_22, currVal_23, currVal_24, currVal_25, currVal_26, currVal_27, currVal_28, currVal_29, currVal_30, currVal_31, currVal_32, currVal_33, currVal_34, currVal_35, currVal_36, currVal_37, currVal_38, currVal_39, currVal_40, currVal_41, currVal_42, currVal_43, currVal_44, currVal_45, currVal_46, currVal_47, currVal_48, currVal_49, currVal_50, currVal_51, currVal_52, currVal_53]); _ck(_v, 7, 0); var currVal_54 = (_co.viewModel.stateMachine && _co.viewModel.stateMachine["editable"]); var currVal_55 = true; _ck(_v, 8, 0, currVal_54, currVal_55); var currVal_56 = ""; _ck(_v, 10, 0, currVal_56); _ck(_v, 11, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 4).pos; var currVal_1 = ɵnov(_v, 4).hostCls; var currVal_2 = ɵnov(_v, 4).autoHeightCls; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2); }); }
            function View_DataGridComponent_1(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 12, "farris-section", [["class", "f-section-grid f-section-in-managelist"], ["id", "data-grid-section"], ["sectionRef", ""]], [[2, "f-section", null], [2, "f-section-maximize", null], [2, "f-section-fill", null], [2, "f-section-accordion", null], [2, "f-state-collapse", null], [2, "f-section-custom-accordion", null]], null, null, View_FarrisSectionComponent_0, RenderType_FarrisSectionComponent)), ɵdid(1, 245760, null, 7, FarrisSectionComponent, [[2, Injector]], { mainTitle: [0, "mainTitle"], subTitle: [1, "subTitle"], showHeader: [2, "showHeader"], enableMaximize: [3, "enableMaximize"], enableAccordion: [4, "enableAccordion"], fill: [5, "fill"], expandStatus: [6, "expandStatus"], index: [7, "index"] }, null), ɵqud(335544320, 2, { headerDirective: 0 }), ɵqud(335544320, 3, { headerTitleDirective: 0 }), ɵqud(335544320, 4, { headerContentDirective: 0 }), ɵqud(335544320, 5, { headerToolbarDirective: 0 }), ɵqud(335544320, 6, { extendDirective: 0 }), ɵqud(335544320, 7, { contentDirective: 0 }), ɵqud(335544320, 8, { viewChangeDirective: 0 }), ɵdid(9, 4407296, null, 0, SectionComponentRefDirective, [Injector, FarrisSectionComponent, ElementRef, FrameContext], null, null), (_l()(), ɵeld(10, 0, null, 0, 2, "div", [["class", "f-utils-fill"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_DataGridComponent_2)), ɵdid(12, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_6 = _co.SectiondatagridsectionMainTitle; var currVal_7 = _co.SectiondatagridsectionSubTitle; var currVal_8 = false; var currVal_9 = true; var currVal_10 = "default"; var currVal_11 = true; var currVal_12 = true; var currVal_13 = _co.index; _ck(_v, 1, 0, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13); _ck(_v, 9, 0); var currVal_14 = true; _ck(_v, 12, 0, currVal_14); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).baseCls; var currVal_1 = ɵnov(_v, 1).maxStatusCls; var currVal_2 = ɵnov(_v, 1).fillCls; var currVal_3 = ɵnov(_v, 1).enableAccordionCls; var currVal_4 = ɵnov(_v, 1).enableCollapseCls; var currVal_5 = ɵnov(_v, 1).enableCustomAccordionCls; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5); }); }
            function View_DataGridComponent_0(_l) { return ɵvid(0, [ɵqud(671088640, 1, { dataGridDataGrid: 0 }), (_l()(), ɵand(16777216, null, null, 1, null, View_DataGridComponent_1)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); }, null); }
            function View_DataGridComponent_Host_0(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 86, "app-datagridcomponent", [], [[8, "className", 0]], null, null, View_DataGridComponent_0, RenderType_DataGridComponent)), ɵprd(4608, null, ViewModel, DataGridComponentViewmodel, []), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(5120, null, COMMAND_HANDLERS_TOKEN, function (p0_0) { return [new ChangePage1Handler(p0_0)]; }, [CommandService]), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, GRID_SETTINGS_HTTP, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, Form, DataGridComponentViewmodelForm, []), ɵprd(4608, null, UIState, DataGridComponentViewmodelUIState, []), ɵprd(512, null, LangService, LangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(2048, null, Repository, null, [DGMOMGLSYMXTSJSBTZRepository]), ɵprd(131584, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(512, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(512, null, FormControlService, FormControlService, []), ɵprd(512, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(512, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵdid(83, 4440064, null, 0, DataGridComponent, [WizardService, KeybindingService, LangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FocusInvalidService, CommonUtils, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "data-grid-component", []), ɵprd(256, null, NAMESPACE, "", []), ɵprd(256, null, EXCEPTION_HANDLER, null, [])], function (_ck, _v) { _ck(_v, 83, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 83).cls; _ck(_v, 0, 0, currVal_0); }); }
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
                } return ad; }, View_QuerySolutionComponent_0, RenderType_QuerySolutionComponent)), ɵprd(512, null, ConvertorService, ConvertorService, []), ɵprd(512, null, ɵa$2, ɵa$2, [HttpClient]), ɵprd(512, null, ɵb$2, ɵb$2, []), ɵdid(4, 770048, null, 0, QuerySolutionComponent, [NotifyService, ComponentFactoryResolver, Injector, BsModalService, ConvertorService, SolutionService, ɵa$2, ɵb$2, LocaleService], { fieldConfigs: [0, "fieldConfigs"], presetQuerySolutionName: [1, "presetQuerySolutionName"], presetFieldConfigs: [2, "presetFieldConfigs"], isDisabled: [3, "isDisabled"], formId: [4, "formId"], isFold: [5, "isFold"], isControlInline: [6, "isControlInline"], showCompleteLabel: [7, "showCompleteLabel"], enableInitQuery: [8, "enableInitQuery"], enableHistory: [9, "enableHistory"], filterText: [10, "filterText"] }, { queryEmitter: "queryEmitter" }), ɵdid(5, 16384, null, 0, FarrisQuerySolutionEventBindDirective, [Injector, QuerySolutionComponent, FrameContext], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_1 = _co.fieldConfigsqueryscheme1; var currVal_2 = _co.QuerySolutionqueryscheme1; var currVal_3 = _co.presetFieldConfigsqueryscheme1; var currVal_4 = false; var currVal_5 = "DgYjyheatDeviceFromZ"; var currVal_6 = !true; var currVal_7 = true; var currVal_8 = false; var currVal_9 = false; var currVal_10 = false; var currVal_11 = _co.filterTextqueryscheme1; _ck(_v, 4, 1, [currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10, currVal_11]); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 4).cls; _ck(_v, 0, 0, currVal_0); }); }
            function View_RootComponent_2(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "farris-section", [["class", "f-section-scheme f-section-in-managelist"], ["id", "query-scheme-section"], ["sectionRef", ""]], [[2, "f-section", null], [2, "f-section-maximize", null], [2, "f-section-fill", null], [2, "f-section-accordion", null], [2, "f-state-collapse", null], [2, "f-section-custom-accordion", null]], null, null, View_FarrisSectionComponent_0, RenderType_FarrisSectionComponent)), ɵdid(1, 245760, null, 7, FarrisSectionComponent, [[2, Injector]], { mainTitle: [0, "mainTitle"], subTitle: [1, "subTitle"], showHeader: [2, "showHeader"], enableMaximize: [3, "enableMaximize"], enableAccordion: [4, "enableAccordion"], fill: [5, "fill"], expandStatus: [6, "expandStatus"], index: [7, "index"] }, null), ɵqud(335544320, 1, { headerDirective: 0 }), ɵqud(335544320, 2, { headerTitleDirective: 0 }), ɵqud(335544320, 3, { headerContentDirective: 0 }), ɵqud(335544320, 4, { headerToolbarDirective: 0 }), ɵqud(335544320, 5, { extendDirective: 0 }), ɵqud(335544320, 6, { contentDirective: 0 }), ɵqud(335544320, 7, { viewChangeDirective: 0 }), ɵdid(9, 4407296, null, 0, SectionComponentRefDirective, [Injector, FarrisSectionComponent, ElementRef, FrameContext], null, null), (_l()(), ɵand(16777216, null, 0, 1, null, View_RootComponent_3)), ɵdid(11, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_6 = _co.SectionqueryschemesectionMainTitle; var currVal_7 = _co.SectionqueryschemesectionSubTitle; var currVal_8 = false; var currVal_9 = false; var currVal_10 = "default"; var currVal_11 = false; var currVal_12 = true; var currVal_13 = _co.index; _ck(_v, 1, 0, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13); _ck(_v, 9, 0); var currVal_14 = true; _ck(_v, 11, 0, currVal_14); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).baseCls; var currVal_1 = ɵnov(_v, 1).maxStatusCls; var currVal_2 = ɵnov(_v, 1).fillCls; var currVal_3 = ɵnov(_v, 1).enableAccordionCls; var currVal_4 = ɵnov(_v, 1).enableCollapseCls; var currVal_5 = ɵnov(_v, 1).enableCustomAccordionCls; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5); }); }
            function View_RootComponent_6(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "div", [["class", "f-title"], ["id", "header-title-container"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 1, "span", [["class", "f-title-icon f-text-orna-manage"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 0, "i", [["class", "f-icon f-icon-page-title-administer"]], null, null, null, null, null)), (_l()(), ɵeld(3, 0, null, null, 2, "h4", [["class", "f-title-text"]], null, null, null, null, null)), (_l()(), ɵted(4, null, ["", ""])), ɵppd(5, 3)], null, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 4, 0, _ck(_v, 5, 0, ɵnov(_v.parent.parent.parent.parent, 0), "title", _co.lang, "\u70ED\u5904\u7406\u8BBE\u5907")); _ck(_v, 4, 0, currVal_0); }); }
            function View_RootComponent_7(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 3, "f-response-toolbar", [["class", "col-7 f-toolbar"], ["id", "page-header-toolbar"]], [[2, "f-response-toolbar", null], [2, "position-relative", null]], [[null, "rtClickEvent"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("rtClickEvent" === en)) {
                    var pd_0 = (_co.pageHeaderToolbarClickHandler($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_ResponseToolbarComponent_0, RenderType_ResponseToolbarComponent)), ɵdid(1, 13090816, [["responsebar", 4]], 0, ResponseToolbarComponent, [ElementRef, Renderer2, ChangeDetectorRef, LocaleService], { datas: [0, "datas"], btnState: [1, "btnState"], btnVisible: [2, "btnVisible"], buttonSize: [3, "buttonSize"], popDirection: [4, "popDirection"] }, { rtClickEvent: "rtClickEvent" }), ɵppd(2, 3), ɵppd(3, 3)], function (_ck, _v) { var _co = _v.component; var currVal_2 = _co.pageHeaderToolbarToolbarItems; var currVal_3 = ɵunv(_v, 1, 1, _ck(_v, 2, 0, ɵnov(_v.parent.parent.parent.parent, 1), _co.pageHeaderToolbarToolbarItemsStates, "page-header-toolbar", _co.tracker["page-header-toolbar"])); var currVal_4 = ɵunv(_v, 1, 2, _ck(_v, 3, 0, ɵnov(_v.parent.parent.parent.parent, 2), _co.pageHeaderToolbarToolbarItemsVisibleStates, "page-header-toolbar", _co.tracker["page-header-toolbar"])); var currVal_5 = "default"; var currVal_6 = "default"; _ck(_v, 1, 0, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).frtCls; var currVal_1 = ɵnov(_v, 1).prCls; _ck(_v, 0, 0, currVal_0, currVal_1); }); }
            function View_RootComponent_5(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 4, "div", [["class", "f-page-header-base"], ["id", "header-nav"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_6)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_7)), ɵdid(4, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); var currVal_1 = true; _ck(_v, 4, 0, currVal_1); }, null); }
            function View_RootComponent_4(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 2, "div", [["class", "f-page-header"], ["id", "page-header"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_5)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); }, null); }
            function View_RootComponent_8(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 87, "div", [["class", "f-page-main"], ["id", "page-main"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 86, "app-datagridcomponent", [], [[8, "className", 0]], null, null, View_DataGridComponent_0, RenderType_DataGridComponent)), ɵprd(4608, null, ViewModel, DataGridComponentViewmodel, []), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(5120, null, COMMAND_HANDLERS_TOKEN, function (p0_0) { return [new ChangePage1Handler(p0_0)]; }, [CommandService]), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, GRID_SETTINGS_HTTP, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, Form, DataGridComponentViewmodelForm, []), ɵprd(4608, null, UIState, DataGridComponentViewmodelUIState, []), ɵprd(512, null, LangService, LangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(2048, null, Repository, null, [DGMOMGLSYMXTSJSBTZRepository]), ɵprd(131584, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(512, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(512, null, FormControlService, FormControlService, []), ɵprd(512, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(512, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵdid(84, 4440064, null, 0, DataGridComponent, [WizardService, KeybindingService, LangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FocusInvalidService, CommonUtils, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "data-grid-component", []), ɵprd(256, null, NAMESPACE, "", []), ɵprd(256, null, EXCEPTION_HANDLER, null, [])], function (_ck, _v) { _ck(_v, 84, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 84).cls; _ck(_v, 1, 0, currVal_0); }); }
            function View_RootComponent_1(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 9, "div", [["class", "f-page f-page-is-managelist f-page-has-scheme"], ["id", "root-layout"]], [[2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "submit"], [null, "reset"]], function (_v, en, $event) { var ad = true; if (("submit" === en)) {
                    var pd_0 = (ɵnov(_v, 1).onSubmit($event) !== false);
                    ad = (pd_0 && ad);
                } if (("reset" === en)) {
                    var pd_1 = (ɵnov(_v, 1).onReset() !== false);
                    ad = (pd_1 && ad);
                } return ad; }, null, null)), ɵdid(1, 540672, null, 0, FormGroupDirective, [[8, null], [8, null]], { form: [0, "form"] }, null), ɵprd(2048, null, ControlContainer, null, [FormGroupDirective]), ɵdid(3, 16384, null, 0, NgControlStatusGroup, [[4, ControlContainer]], null, null), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_2)), ɵdid(5, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_4)), ɵdid(7, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_8)), ɵdid(9, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_7 = _co.viewModel.form; _ck(_v, 1, 0, currVal_7); var currVal_8 = true; _ck(_v, 5, 0, currVal_8); var currVal_9 = true; _ck(_v, 7, 0, currVal_9); var currVal_10 = true; _ck(_v, 9, 0, currVal_10); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 3).ngClassUntouched; var currVal_1 = ɵnov(_v, 3).ngClassTouched; var currVal_2 = ɵnov(_v, 3).ngClassPristine; var currVal_3 = ɵnov(_v, 3).ngClassDirty; var currVal_4 = ɵnov(_v, 3).ngClassValid; var currVal_5 = ɵnov(_v, 3).ngClassInvalid; var currVal_6 = ɵnov(_v, 3).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }); }
            function View_RootComponent_0(_l) { return ɵvid(0, [ɵpid(0, LangPipe, [TranslateService, HttpClient]), ɵpid(0, ToolbarUsabilityPipe, [Injector, FormElementRegistry, ViewRuleRegistry, FrameContext]), ɵpid(0, ToolbarVisibilityPipe, [Injector, FormElementRegistry, ViewRuleRegistry, FrameContext]), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_1)), ɵdid(4, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 4, 0, currVal_0); }, null); }
            function View_RootComponent_Host_0(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 140, "app-rootcomponent", [], [[8, "className", 0]], null, null, View_RootComponent_0, RenderType_RootComponent)), ɵprd(135680, null, DGMOMGLSYMXTSJSBTZRepository, DGMOMGLSYMXTSJSBTZRepository, [Injector]), ɵprd(6144, null, Repository, null, [DGMOMGLSYMXTSJSBTZRepository]), ɵprd(135680, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, ViewModel, RootViewmodel, []), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(135680, null, AppContext, AppContext, [[2, Injector], [2, AppContextManager], [3, AppContext]]), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(5120, null, COMMAND_HANDLERS_TOKEN, function (p0_0, p0_1, p1_0, p1_1, p2_0, p2_1, p3_0, p3_1, p4_0, p4_1, p4_2, p5_0, p5_1, p5_2, p6_0, p6_1, p7_0, p7_1, p8_0, p8_1, p8_2, p9_0, p9_1, p9_2, p10_0) { return [new Load1Handler(p0_0, p0_1), new Search1Handler(p1_0, p1_1), new RemoveRows1Handler(p2_0, p2_1), new Add1Handler(p3_0, p3_1), new View1Handler(p4_0, p4_1, p4_2), new Edit1Handler(p5_0, p5_1, p5_2), new Remove1Handler(p6_0, p6_1), new Filter1Handler(p7_0, p7_1), new submitWithBizDefKey1Handler(p8_0, p8_1, p8_2), new cancelSubmitWithDataId1Handler(p9_0, p9_1, p9_2), new rootviewmodelopenDialog1Handler(p10_0)]; }, [ChangeItemService, ListDataService, ListDataService, FilterService, DataGridService, ListDataService, NavigationMiddlewareService, NavigationService, NavigationMiddlewareService, DataCheckService, NavigationService, NavigationMiddlewareService, DataCheckService, NavigationService, DataGridService, ListDataService, ChangeItemService, ListDataService, WfTaskHandlerService, CardDataService, StateMachineService, WfTaskHandlerService, CardDataService, StateMachineService, DialogService]), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(4608, null, FormControlService, FormControlService, []), ɵprd(4608, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(4608, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, WFSubmiteService, WFSubmiteService, [Injector, ComponentFactoryResolver, BsModalService, [2, I18nService$1]]), ɵprd(4608, null, WFFlowchartService, WFFlowchartService, [MessagerService, Injector, ComponentFactoryResolver, BsModalService]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, CloudprintService, CloudprintService, [ɵa$1, ComponentFactoryResolver, ɵb$1, ɵc$1, Injector, ApplicationRef, NotifyService, AppService, [2, ɵl], BsModalService]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, FrameworkSessionService, FrameworkSessionService, [[2, SessionService]]), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, ComponentManagerService, ComponentManagerService, []), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(5120, null, RESOLVER_TOKEN, function (p0_0) { return [new EntityDependencyResolver(p0_0), new StateDependencyResolver(), new CommentDependencyResolver()]; }, [Repository]), ɵprd(4608, null, ResolverRegistry, ResolverRegistry, [Injector, [2, RESOLVER_TOKEN]]), ɵprd(4608, null, ResolveService, ResolveService, [Injector, ResolverRegistry]), ɵprd(4608, null, ExpressionExecutor, ExpressionExecutor, []), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, Form, RootViewmodelForm, []), ɵprd(4608, null, UIState, RootViewmodelUIState, []), ɵprd(4608, null, UriService, UriService, [BE_SERVER_URI_TOKEN]), ɵprd(4608, null, DGMOMGLSYMXTSJSBTZProxy, DGMOMGLSYMXTSJSBTZProxy, [HttpClient, UriService]), ɵprd(4608, null, Declaration, EventDeclaration, []), ɵprd(6144, null, TranslateToken, null, [LangService]), ɵprd(5120, null, WEBAPI_PREFIX_TOKEN, ɵ0$5, [GSPFrameworkCommonService]), ɵprd(4608, null, ExpressionResult, ExpressionResult, [Injector]), ɵprd(5120, null, LISTENER_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p0_4, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2, p3_3, p4_0, p4_1, p4_2, p4_3) { return [new UIStateChangeListener(p0_0, p0_1, p0_2, p0_3, p0_4), new RepositoryChangeListener(p1_0, p1_1, p1_2), new BindingDataChangeListener(p2_0, p2_1, p2_2), new StateMachineChangeListener(p3_0, p3_1, p3_2, p3_3), new ExpressionResultChangeListener(p4_0, p4_1, p4_2, p4_3)]; }, [Injector, UIState, NAMESPACE, FRAME_ID, BindingData, Injector, Repository, NAMESPACE, Injector, BindingData, NAMESPACE, Injector, [2, StateMachine], NAMESPACE, FRAME_ID, Injector, ExpressionResult, NAMESPACE, FRAME_ID]), ɵprd(4608, null, ViewRuleRegistry, ViewRuleRegistry, []), ɵprd(5120, null, FORM_RULE_RESOLVERS_TOKEN, function () { return [new BindingDataFormRuleResolver(), new ExpressionFormRuleResolver(), new StateMachineFormRuleResolver(), new StaticFormRuleResolver(), new UIStateFormRuleResolver()]; }, []), ɵprd(4608, null, FormRuleResolverRegistry, FormRuleResolverRegistry, [Injector, FORM_RULE_RESOLVERS_TOKEN]), ɵprd(4608, null, FormRuleResolverService, FormRuleResolverService, [Injector, FormRuleResolverRegistry]), ɵprd(4608, null, FormRuleDependencyRegistry, FormRuleDependencyRegistry, []), ɵprd(4608, null, FormElementRegistry, FormElementRegistry, [Injector, ELEMENT_MANIFEST_SERVICE_TOKEN, FormRuleResolverService, FormRuleDependencyRegistry]), ɵprd(5120, null, EFFECTOR_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2, p3_3, p4_0, p4_1, p4_2, p4_3, p5_0, p5_1, p5_2, p5_3, p5_4, p6_0, p6_1, p6_2, p6_3, p6_4, p7_0, p7_1, p7_2, p7_3, p7_4, p7_5) { return [new RepositoryEffector(p0_0, p0_1, p0_2, p0_3), new UIStateEffector(p1_0, p1_1, p1_2), new ReadonlyEffector(p2_0, p2_1, p2_2), new DependencyEffector(p3_0, p3_1, p3_2, p3_3), new RelativeEffector(p4_0, p4_1, p4_2, p4_3), new ValidateEffector(p5_0, p5_1, p5_2, p5_3, p5_4), new RequiredEffector(p6_0, p6_1, p6_2, p6_3, p6_4), new VisibleEffector(p7_0, p7_1, p7_2, p7_3, p7_4, p7_5)]; }, [Injector, Repository, NAMESPACE, BindingData, Injector, UIState, NAMESPACE, Injector, NAMESPACE, FrameContext, Injector, Repository, NAMESPACE, BindingData, Injector, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN, NAMESPACE, Injector, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN, NAMESPACE, FrameContext, Injector, Repository, NAMESPACE, FrameContext, [2, ViewRuleRegistry], Injector, NAMESPACE, FrameContext, Repository, [2, FormElementRegistry], [2, ViewRuleRegistry]]), ɵprd(4608, null, ListenerRegistry, ListenerRegistry, [[2, LISTENER_TOKEN], [2, Injector]]), ɵprd(4608, null, Listeners, Listeners, [[2, ListenerRegistry]]), ɵprd(4608, null, EffectorRegistry, EffectorRegistry, [Injector, [2, EFFECTOR_TOKEN]]), ɵprd(4608, null, EffectorFactory, EffectorFactory, [Injector, EffectorRegistry]), ɵprd(4608, null, ExpressionRegistry, ExpressionRegistry, [Injector, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, [2, TranslateToken]]), ɵprd(4608, null, ExpressionEventEmitter, ExpressionEventEmitter, [Listeners]), ɵprd(4608, null, ExpressionManager, ExpressionManager, [Injector, ResolveService, ExpressionExecutor, ExpressionRegistry, ExpressionResult, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN]), ɵprd(4608, null, ExpressionResultFactory, ExpressionResultFactory, [Injector, ExpressionRegistry, ExpressionManager, ExpressionResult]), ɵprd(5120, null, EVENT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p0_4, p0_5, p0_6, p1_0, p1_1, p1_2, p1_3, p1_4, p1_5, p1_6, p2_0, p2_1, p2_2, p2_3, p2_4, p2_5, p2_6, p3_0, p3_1, p3_2, p3_3, p3_4, p3_5, p3_6, p4_0, p4_1, p4_2, p4_3, p4_4, p4_5, p4_6, p5_0, p5_1, p5_2, p5_3, p5_4, p5_5, p5_6, p6_0, p6_1, p6_2, p6_3, p6_4, p6_5, p6_6, p7_0, p7_1, p7_2, p7_3, p7_4, p7_5, p7_6, p8_0, p8_1, p8_2, p8_3, p8_4, p8_5, p8_6, p9_0, p9_1, p9_2, p9_3, p9_4, p9_5, p9_6, p10_0, p10_1, p10_2, p10_3, p10_4, p10_5, p10_6) { return [new RepositoryAddEntityEventHandler(p0_0, p0_1, p0_2, p0_3, p0_4, p0_5, p0_6), new RepositoryRemoveEntityEventHandler(p1_0, p1_1, p1_2, p1_3, p1_4, p1_5, p1_6), new EntityValueChangedEventHandler(p2_0, p2_1, p2_2, p2_3, p2_4, p2_5, p2_6), new StateValueChangedEventHandler(p3_0, p3_1, p3_2, p3_3, p3_4, p3_5, p3_6), new RepositoryLoadEventHandler(p4_0, p4_1, p4_2, p4_3, p4_4, p4_5, p4_6), new EntityUpdateEventHandler(p5_0, p5_1, p5_2, p5_3, p5_4, p5_5, p5_6), new BindingDataAppendObjectEventHandler(p6_0, p6_1, p6_2, p6_3, p6_4, p6_5, p6_6), new BindingDataValueChangeEventHandler(p7_0, p7_1, p7_2, p7_3, p7_4, p7_5, p7_6), new BindingDataRemoveObjectEventHandler(p8_0, p8_1, p8_2, p8_3, p8_4, p8_5, p8_6), new BindingDataLoadEventHandler(p9_0, p9_1, p9_2, p9_3, p9_4, p9_5, p9_6), new BindingDataSelectionChangedEventHandler(p10_0, p10_1, p10_2, p10_3, p10_4, p10_5, p10_6)]; }, [Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult]), ɵprd(4608, null, EventHandlerRegistry, EventHandlerRegistry, [[2, EVENT_HANDLER_TOKEN]]), ɵprd(4608, null, ExpressionEngineImpl, ExpressionEngineImpl, [Injector, ExpressionRegistry, ExpressionEventEmitter, ResolverRegistry, EventHandlerRegistry, ResolveService]), ɵprd(4608, null, EventsEmitter, EventsEmitter, [Listeners]), ɵprd(4608, null, BindingPathParser, BindingPathParser, [Injector]), ɵprd(5120, null, FORM_ELEMENT_FILTERS_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2) { return [new BindingDataEventFormElementFilter(p0_0, p0_1, p0_2, p0_3), new StateChangeEventFormElementFilter(p1_0, p1_1, p1_2), new StateMachineChangeFormElementFilter(p2_0, p2_1, p2_2), new ExpressionResultChangeEventFormElementFilter(p3_0, p3_1, p3_2)]; }, [Injector, FormRuleDependencyRegistry, FormElementRegistry, BindingPathParser, Injector, FormRuleDependencyRegistry, FormElementRegistry, Injector, FormRuleDependencyRegistry, FormElementRegistry, Injector, FormRuleDependencyRegistry, FormElementRegistry]), ɵprd(4608, null, FormElementFilterRegistry, FormElementFilterRegistry, [Injector, FORM_ELEMENT_FILTERS_TOKEN]), ɵprd(4608, null, FormElementFilterService, FormElementFilterService, [FormElementFilterRegistry]), ɵprd(4608, null, ViewTracker, ViewTracker, [Injector, EventsEmitter, FormElementFilterService, ChangeDetectorRef, [2, FormElementRegistry]]), ɵprd(5120, null, VIEW_RULE_EFFECTOR_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p1_0, p1_1, p1_2, p1_3, p2_0, p2_1, p2_2, p2_3) { return [new ReadonlyViewRuleEffector(p0_0, p0_1, p0_2, p0_3), new RequiredViewRuleEffector(p1_0, p1_1, p1_2, p1_3), new VisibleViewRuleEffector(p2_0, p2_1, p2_2, p2_3)]; }, [Injector, BindingPathParser, FrameContext, NAMESPACE, Injector, BindingPathParser, FrameContext, NAMESPACE, Injector, BindingPathParser, FrameContext, NAMESPACE]), ɵprd(4608, null, ViewRuleEffectorRegistry, ViewRuleEffectorRegistry, [Injector, VIEW_RULE_EFFECTOR_TOKEN]), ɵprd(4608, null, ViewRuleEngine, ViewRuleEngine, [Injector, ViewRuleRegistry, FormElementRegistry, ViewRuleEffectorRegistry, ViewTracker, BindingPathParser]), ɵprd(4608, null, EXCEPTION_HANDLER, ExceptionHandler, [FormErrorService, [2, LanguageService], AppContext]), ɵprd(4608, null, BACK_END_MESSAGE_HANDLER_TOKEN, BackEndMessageHandler, [Injector, FrameContext, TranslateToken]), ɵprd(512, null, LangService, LangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(512, null, VerifyDetailService, VerifyDetailService, [ComponentFactoryResolver, Injector, ApplicationRef]), ɵprd(512, null, StateMachine, RootViewmodelStateMachine, []), ɵdid(131, 4440064, null, 0, RootComponent, [WizardService, KeybindingService, LangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FrameworkService, ApplicationParamService, VerifyDetailService, StateMachine, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "root-component", []), ɵprd(256, null, NAMESPACE, "", []), ɵprd(256, null, FORM_METADATA_ID_TOKEN, "b913f0d1-9547-4221-9a7b-159f46f97188", []), ɵprd(256, null, ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, false, []), ɵprd(256, null, PARAM_TYPE_TRANSFORM_TOKEN, false, []), ɵprd(256, null, FORM_ID, "5f69f738-31d3-41cc-b052-0f383012d2be", []), ɵprd(256, null, BE_SESSION_HANDLING_STRATEGY_TOKEN, "SeparatedSession", []), ɵprd(256, null, FARRIS_FORM_COMPONENTS, ɵ1$3, []), ɵprd(256, null, CHANGE_SET_POLICY_TOKEN, "valid", [])], function (_ck, _v) { _ck(_v, 131, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 131).cls; _ck(_v, 0, 0, currVal_0); }); }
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
            var styles_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent = [styles$3];
            var RenderType_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent = ɵcrt({ encapsulation: 0, styles: styles_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent, data: {} });
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_4(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_5(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "input", [["class", "form-control"], ["formControlName", "momEquipmentNumber"], ["id", "momEquipmentNumber_b5dcc878_ajv3"], ["input-end-edit", ""], ["maxlength", "36"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3)], function (_ck, _v) { var currVal_10 = "36"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "momEquipmentNumber"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = true; var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momEquipmentNumber_b5dcc878_ajv3/placeHolder", _co.lang, "")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_6(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momEquipmentNumber"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momEquipmentNumber"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_3(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momEquipmentNumber_b5dcc878_ajv3"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_4)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_5)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_6)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = false; _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momEquipmentNumber"); _ck(_v, 16, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momEquipmentNumber_b5dcc878_ajv3", _co.lang, "\u8BBE\u5907\u7F16\u53F7")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momEquipmentNumber_b5dcc878_ajv3", _co.lang, "\u8BBE\u5907\u7F16\u53F7")); _ck(_v, 10, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_6); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_8(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_9(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "input", [["class", "form-control"], ["formControlName", "momEquipmentName"], ["id", "momEquipmentName_92359b1f_hqez"], ["input-end-edit", ""], ["maxlength", "36"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3)], function (_ck, _v) { var currVal_10 = "36"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "momEquipmentName"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = true; var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momEquipmentName_92359b1f_hqez/placeHolder", _co.lang, "")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_10(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momEquipmentName"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momEquipmentName"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_7(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momEquipmentName_92359b1f_hqez"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_8)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_9)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_10)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = false; _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momEquipmentName"); _ck(_v, 16, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momEquipmentName_92359b1f_hqez", _co.lang, "\u8BBE\u5907\u540D\u79F0")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momEquipmentName_92359b1f_hqez", _co.lang, "\u8BBE\u5907\u540D\u79F0")); _ck(_v, 10, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_6); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_12(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_13(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 15, "farris-combo-lookup", [["comboLookupRef", ""], ["formControlName", "momBy10"], ["id", "momBy10_654e9973_fylp"], ["input-end-edit", ""]], [[2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], null, null, View_ComboLookupComponent_0, RenderType_ComboLookupComponent)), ɵprd(4608, null, LookupUtils, LookupUtils, [CommonUtils, RuntimeStateService, NgZone]), ɵprd(512, null, ComboService, ComboService, [HttpClient, LoadingService, Injector]), ɵdid(3, 4440064, null, 0, ComboLookupComponent, [ElementRef, ChangeDetectorRef, DOCUMENT, Renderer2, ComboService, Injector], { disabled: [0, "disabled"], readonly: [1, "readonly"], editable: [2, "editable"], placeholder: [3, "placeholder"], autoWidth: [4, "autoWidth"], enableClear: [5, "enableClear"], mapFields: [6, "mapFields"], nosearch: [7, "nosearch"], context: [8, "context"], idField: [9, "idField"], valueField: [10, "valueField"], textField: [11, "textField"], multiSelect: [12, "multiSelect"], uri: [13, "uri"], treeToList: [14, "treeToList"], navTreeToList: [15, "navTreeToList"], showHeader: [16, "showHeader"], displayType: [17, "displayType"], expandLevel: [18, "expandLevel"], loadTreeDataType: [19, "loadTreeDataType"], enableFullTree: [20, "enableFullTree"] }, null), ɵppd(4, 3), ɵpod(5, { "momLX": 0 }), ɵpod(6, { "enableExtendLoadMethod": 0 }), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [ComboLookupComponent]), ɵdid(8, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"], isDisabled: [1, "isDisabled"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(10, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(11, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(12, 4407296, null, 0, ComboLookupComponentRefDirective, [Injector, ComboLookupComponent, ElementRef, FrameContext], null, null), ɵdid(13, 81920, null, 0, ComboLookupDataMappingDirective, [[2, ViewModel], [6, ComboLookupComponent]], { mapfields: [0, "mapfields"] }, null), ɵpod(14, { "momLX": 0 }), ɵdid(15, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_7 = false; var currVal_8 = !_co.viewModel.stateMachine["editable"]; var currVal_9 = false; var currVal_10 = ɵinlineInterpolate(1, "", ɵunv(_v, 3, 3, _ck(_v, 4, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momBy10_654e9973_fylp/placeHolder", _co.lang, "")), ""); var currVal_11 = true; var currVal_12 = true; var currVal_13 = _ck(_v, 5, 0, "momBy10"); var currVal_14 = false; var currVal_15 = _ck(_v, 6, 0, true); var currVal_16 = "id"; var currVal_17 = "momLX"; var currVal_18 = "momLX"; var currVal_19 = true; var currVal_20 = "DGMOMGLSYMXTSJSBTZ.momBy10"; var currVal_21 = false; var currVal_22 = false; var currVal_23 = true; var currVal_24 = "LOOKUPLIST"; var currVal_25 = (0 - 1); var currVal_26 = "default"; var currVal_27 = false; _ck(_v, 3, 1, [currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21, currVal_22, currVal_23, currVal_24, currVal_25, currVal_26, currVal_27]); var currVal_28 = "momBy10"; var currVal_29 = false; _ck(_v, 8, 0, currVal_28, currVal_29); _ck(_v, 11, 0); _ck(_v, 12, 0); var currVal_30 = _ck(_v, 14, 0, "momBy10"); _ck(_v, 13, 0, currVal_30); var currVal_31 = (0 - 1); _ck(_v, 15, 0, currVal_31); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 10).ngClassUntouched; var currVal_1 = ɵnov(_v, 10).ngClassTouched; var currVal_2 = ɵnov(_v, 10).ngClassPristine; var currVal_3 = ɵnov(_v, 10).ngClassDirty; var currVal_4 = ɵnov(_v, 10).ngClassValid; var currVal_5 = ɵnov(_v, 10).ngClassInvalid; var currVal_6 = ɵnov(_v, 10).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_14(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momBy10"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momBy10"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_11(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momBy10_654e9973_fylp"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_12)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_13)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_14)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = true; _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momBy10"); _ck(_v, 16, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momBy10_654e9973_fylp", _co.lang, "\u7089\u578B")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momBy10_654e9973_fylp", _co.lang, "\u7089\u578B")); _ck(_v, 10, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_6); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_16(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_17(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "input", [["class", "form-control"], ["formControlName", "momEquipmentSize"], ["id", "momEquipmentSize_a3453a22_5vln"], ["input-end-edit", ""], ["maxlength", "255"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3)], function (_ck, _v) { var currVal_10 = "255"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "momEquipmentSize"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = !_co.viewModel.stateMachine["editable"]; var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_TextBox/momEquipmentSize_a3453a22_5vln/placeHolder", _co.lang, "")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_18(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momEquipmentSize"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momEquipmentSize"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_15(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momEquipmentSize_a3453a22_5vln"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_16)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_17)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_18)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = true; _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momEquipmentSize"); _ck(_v, 16, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momEquipmentSize_a3453a22_5vln", _co.lang, "\u7089\u578B\u5C3A\u5BF8")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momEquipmentSize_a3453a22_5vln", _co.lang, "\u7089\u578B\u5C3A\u5BF8")); _ck(_v, 10, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_6); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_20(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_21(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 15, "farris-combo-lookup", [["comboLookupRef", ""], ["formControlName", "momLationSiteJob_MomLationSiteJob_MomWorkCenterName"], ["id", "momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4"], ["input-end-edit", ""]], [[2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], null, null, View_ComboLookupComponent_0, RenderType_ComboLookupComponent)), ɵprd(4608, null, LookupUtils, LookupUtils, [CommonUtils, RuntimeStateService, NgZone]), ɵprd(512, null, ComboService, ComboService, [HttpClient, LoadingService, Injector]), ɵdid(3, 4440064, null, 0, ComboLookupComponent, [ElementRef, ChangeDetectorRef, DOCUMENT, Renderer2, ComboService, Injector], { disabled: [0, "disabled"], readonly: [1, "readonly"], editable: [2, "editable"], placeholder: [3, "placeholder"], autoWidth: [4, "autoWidth"], enableClear: [5, "enableClear"], mapFields: [6, "mapFields"], nosearch: [7, "nosearch"], context: [8, "context"], idField: [9, "idField"], valueField: [10, "valueField"], textField: [11, "textField"], multiSelect: [12, "multiSelect"], uri: [13, "uri"], treeToList: [14, "treeToList"], navTreeToList: [15, "navTreeToList"], showHeader: [16, "showHeader"], displayType: [17, "displayType"], expandLevel: [18, "expandLevel"], loadTreeDataType: [19, "loadTreeDataType"], enableFullTree: [20, "enableFullTree"] }, null), ɵppd(4, 3), ɵpod(5, { "id": 0, "momWorkCenterName": 1 }), ɵpod(6, { "enableExtendLoadMethod": 0 }), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [ComboLookupComponent]), ɵdid(8, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"], isDisabled: [1, "isDisabled"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(10, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(11, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(12, 4407296, null, 0, ComboLookupComponentRefDirective, [Injector, ComboLookupComponent, ElementRef, FrameContext], null, null), ɵdid(13, 81920, null, 0, ComboLookupDataMappingDirective, [[2, ViewModel], [6, ComboLookupComponent]], { mapfields: [0, "mapfields"] }, null), ɵpod(14, { "id": 0, "momWorkCenterName": 1 }), ɵdid(15, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_7 = false; var currVal_8 = !_co.viewModel.stateMachine["editable"]; var currVal_9 = false; var currVal_10 = ɵinlineInterpolate(1, "", ɵunv(_v, 3, 3, _ck(_v, 4, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/placeHolder", _co.lang, "")), ""); var currVal_11 = true; var currVal_12 = true; var currVal_13 = _ck(_v, 5, 0, "momLationSiteJob.momLationSiteJob,momLationSiteJob.momLationSiteJob_ID", "momLationSiteJob.momLationSiteJob_MomWorkCenterName"); var currVal_14 = false; var currVal_15 = _ck(_v, 6, 0, true); var currVal_16 = "id"; var currVal_17 = "id"; var currVal_18 = "momWorkCenterName"; var currVal_19 = false; var currVal_20 = "DGMOMGLSYMXTSJSBTZ.momLationSiteJob_MomLationSiteJob_MomWorkCenterName"; var currVal_21 = false; var currVal_22 = false; var currVal_23 = true; var currVal_24 = "LOOKUPLIST"; var currVal_25 = (0 - 1); var currVal_26 = "default"; var currVal_27 = false; _ck(_v, 3, 1, [currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21, currVal_22, currVal_23, currVal_24, currVal_25, currVal_26, currVal_27]); var currVal_28 = "momLationSiteJob_MomLationSiteJob_MomWorkCenterName"; var currVal_29 = false; _ck(_v, 8, 0, currVal_28, currVal_29); _ck(_v, 11, 0); _ck(_v, 12, 0); var currVal_30 = _ck(_v, 14, 0, "momLationSiteJob.momLationSiteJob,momLationSiteJob.momLationSiteJob_ID", "momLationSiteJob.momLationSiteJob_MomWorkCenterName"); _ck(_v, 13, 0, currVal_30); var currVal_31 = (0 - 1); _ck(_v, 15, 0, currVal_31); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 10).ngClassUntouched; var currVal_1 = ɵnov(_v, 10).ngClassTouched; var currVal_2 = ɵnov(_v, 10).ngClassPristine; var currVal_3 = ɵnov(_v, 10).ngClassDirty; var currVal_4 = ɵnov(_v, 10).ngClassValid; var currVal_5 = ɵnov(_v, 10).ngClassInvalid; var currVal_6 = ɵnov(_v, 10).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_22(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momLationSiteJob_MomLationSiteJob_MomWorkCenterName"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momLationSiteJob_MomLationSiteJob_MomWorkCenterName"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_19(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_20)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_21)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_22)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = true; _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momLationSiteJob_MomLationSiteJob_MomWorkCenterName"); _ck(_v, 16, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4", _co.lang, "\u5DE5\u4F5C\u4E2D\u5FC3")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4", _co.lang, "\u5DE5\u4F5C\u4E2D\u5FC3")); _ck(_v, 10, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_6); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_24(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_25(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 15, "farris-combo-lookup", [["comboLookupRef", ""], ["formControlName", "momInstallationSitePlace_MomInstallationSitePlace_MomTeamName"], ["id", "momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla"], ["input-end-edit", ""]], [[2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], null, null, View_ComboLookupComponent_0, RenderType_ComboLookupComponent)), ɵprd(4608, null, LookupUtils, LookupUtils, [CommonUtils, RuntimeStateService, NgZone]), ɵprd(512, null, ComboService, ComboService, [HttpClient, LoadingService, Injector]), ɵdid(3, 4440064, null, 0, ComboLookupComponent, [ElementRef, ChangeDetectorRef, DOCUMENT, Renderer2, ComboService, Injector], { disabled: [0, "disabled"], readonly: [1, "readonly"], editable: [2, "editable"], placeholder: [3, "placeholder"], autoWidth: [4, "autoWidth"], enableClear: [5, "enableClear"], mapFields: [6, "mapFields"], nosearch: [7, "nosearch"], context: [8, "context"], idField: [9, "idField"], valueField: [10, "valueField"], textField: [11, "textField"], multiSelect: [12, "multiSelect"], uri: [13, "uri"], treeToList: [14, "treeToList"], navTreeToList: [15, "navTreeToList"], showHeader: [16, "showHeader"], displayType: [17, "displayType"], expandLevel: [18, "expandLevel"], loadTreeDataType: [19, "loadTreeDataType"], enableFullTree: [20, "enableFullTree"] }, null), ɵppd(4, 3), ɵpod(5, { "id": 0, "momTeamName": 1 }), ɵpod(6, { "enableExtendLoadMethod": 0 }), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [ComboLookupComponent]), ɵdid(8, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"], isDisabled: [1, "isDisabled"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(10, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(11, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(12, 4407296, null, 0, ComboLookupComponentRefDirective, [Injector, ComboLookupComponent, ElementRef, FrameContext], null, null), ɵdid(13, 81920, null, 0, ComboLookupDataMappingDirective, [[2, ViewModel], [6, ComboLookupComponent]], { mapfields: [0, "mapfields"] }, null), ɵpod(14, { "id": 0, "momTeamName": 1 }), ɵdid(15, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_7 = false; var currVal_8 = _co.viewModel.expressionResult["dea56771-997b-4df3-8832-0e796ac92bd3_readonly"]; var currVal_9 = false; var currVal_10 = ɵinlineInterpolate(1, "", ɵunv(_v, 3, 3, _ck(_v, 4, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_LookupEdit/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/placeHolder", _co.lang, "")), ""); var currVal_11 = true; var currVal_12 = true; var currVal_13 = _ck(_v, 5, 0, "momInstallationSitePlace.momInstallationSitePlace,momInstallationSitePlace.momInstallationSitePlace_ID", "momInstallationSitePlace.momInstallationSitePlace_MomTeamName"); var currVal_14 = false; var currVal_15 = _ck(_v, 6, 0, true); var currVal_16 = "id"; var currVal_17 = "id"; var currVal_18 = "momTeamName"; var currVal_19 = false; var currVal_20 = "DGMOMGLSYMXTSJSBTZ.momInstallationSitePlace_MomInstallationSitePlace_MomTeamName"; var currVal_21 = false; var currVal_22 = false; var currVal_23 = true; var currVal_24 = "LOOKUPLIST"; var currVal_25 = (0 - 1); var currVal_26 = "default"; var currVal_27 = false; _ck(_v, 3, 1, [currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21, currVal_22, currVal_23, currVal_24, currVal_25, currVal_26, currVal_27]); var currVal_28 = "momInstallationSitePlace_MomInstallationSitePlace_MomTeamName"; var currVal_29 = false; _ck(_v, 8, 0, currVal_28, currVal_29); _ck(_v, 11, 0); _ck(_v, 12, 0); var currVal_30 = _ck(_v, 14, 0, "momInstallationSitePlace.momInstallationSitePlace,momInstallationSitePlace.momInstallationSitePlace_ID", "momInstallationSitePlace.momInstallationSitePlace_MomTeamName"); _ck(_v, 13, 0, currVal_30); var currVal_31 = (0 - 1); _ck(_v, 15, 0, currVal_31); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 10).ngClassUntouched; var currVal_1 = ɵnov(_v, 10).ngClassTouched; var currVal_2 = ɵnov(_v, 10).ngClassPristine; var currVal_3 = ɵnov(_v, 10).ngClassDirty; var currVal_4 = ɵnov(_v, 10).ngClassValid; var currVal_5 = ɵnov(_v, 10).ngClassInvalid; var currVal_6 = ɵnov(_v, 10).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_26(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momInstallationSitePlace_MomInstallationSitePlace_MomTeamName"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momInstallationSitePlace_MomInstallationSitePlace_MomTeamName"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_23(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_24)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_25)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_26)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = true; _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momInstallationSitePlace_MomInstallationSitePlace_MomTeamName"); _ck(_v, 16, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla", _co.lang, "\u5B89\u88C5\u4F4D\u7F6E")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla", _co.lang, "\u5B89\u88C5\u4F4D\u7F6E")); _ck(_v, 10, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_6); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_28(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_29(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 9, "farris-number-spinner", [["formControlName", "momHeatLength"], ["id", "momHeatLength_03b6c777_o2ru"], ["input-end-edit", ""], ["numberSpinnerRef", ""]], [[2, "f-cmp-number-spinner", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], null, null, View_NumberSpinnerComponent_0, RenderType_NumberSpinnerComponent)), ɵdid(1, 4964352, null, 0, NumberSpinnerComponent, [ElementRef, Renderer2, Injector], { readonly: [0, "readonly"], placeholder: [1, "placeholder"], step: [2, "step"], min: [3, "min"], bigNumber: [4, "bigNumber"], showButton: [5, "showButton"], useThousands: [6, "useThousands"], textAlign: [7, "textAlign"], canNull: [8, "canNull"], precision: [9, "precision"], showZero: [10, "showZero"] }, null), ɵppd(2, 3), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [NumberSpinnerComponent]), ɵdid(4, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(6, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(7, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(8, 4407296, null, 0, NumberSpinnerComponentRefDirective, [Injector, NumberSpinnerComponent, ElementRef, FrameContext], null, null), ɵdid(9, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = !_co.viewModel.stateMachine["editable"]; var currVal_9 = ɵinlineInterpolate(1, "", ɵunv(_v, 1, 1, _ck(_v, 2, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_NumberSpinner/momHeatLength_03b6c777_o2ru/placeHolder", _co.lang, "")), ""); var currVal_10 = 1; var currVal_11 = 0.01; var currVal_12 = false; var currVal_13 = true; var currVal_14 = true; var currVal_15 = "left"; var currVal_16 = true; var currVal_17 = 2; var currVal_18 = true; _ck(_v, 1, 1, [currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18]); var currVal_19 = "momHeatLength"; _ck(_v, 4, 0, currVal_19); _ck(_v, 7, 0); _ck(_v, 8, 0); var currVal_20 = (0 - 1); _ck(_v, 9, 0, currVal_20); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).hostClass; var currVal_1 = ɵnov(_v, 6).ngClassUntouched; var currVal_2 = ɵnov(_v, 6).ngClassTouched; var currVal_3 = ɵnov(_v, 6).ngClassPristine; var currVal_4 = ɵnov(_v, 6).ngClassDirty; var currVal_5 = ɵnov(_v, 6).ngClassValid; var currVal_6 = ɵnov(_v, 6).ngClassInvalid; var currVal_7 = ɵnov(_v, 6).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_30(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momHeatLength"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"], textAlign: [3, "textAlign"], option: [4, "option"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "number"; var currVal_11 = "left"; var currVal_12 = _co.momHeatLength03b6c777O2ruTextOptions; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12); var currVal_13 = "momHeatLength"; _ck(_v, 3, 0, currVal_13); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_27(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momHeatLength_03b6c777_o2ru"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_28)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_29)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_30)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = true; _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momHeatLength"); _ck(_v, 16, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momHeatLength_03b6c777_o2ru", _co.lang, "\u70ED\u5904\u7406\u957F\u5EA6")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momHeatLength_03b6c777_o2ru", _co.lang, "\u70ED\u5904\u7406\u957F\u5EA6")); _ck(_v, 10, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_6); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_32(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_33(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 9, "farris-number-spinner", [["formControlName", "momHeatHeight"], ["id", "momHeatHeight_5e30170b_jn5f"], ["input-end-edit", ""], ["numberSpinnerRef", ""]], [[2, "f-cmp-number-spinner", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], null, null, View_NumberSpinnerComponent_0, RenderType_NumberSpinnerComponent)), ɵdid(1, 4964352, null, 0, NumberSpinnerComponent, [ElementRef, Renderer2, Injector], { readonly: [0, "readonly"], placeholder: [1, "placeholder"], step: [2, "step"], min: [3, "min"], bigNumber: [4, "bigNumber"], showButton: [5, "showButton"], useThousands: [6, "useThousands"], textAlign: [7, "textAlign"], canNull: [8, "canNull"], precision: [9, "precision"], showZero: [10, "showZero"] }, null), ɵppd(2, 3), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [NumberSpinnerComponent]), ɵdid(4, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(6, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(7, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(8, 4407296, null, 0, NumberSpinnerComponentRefDirective, [Injector, NumberSpinnerComponent, ElementRef, FrameContext], null, null), ɵdid(9, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = !_co.viewModel.stateMachine["editable"]; var currVal_9 = ɵinlineInterpolate(1, "", ɵunv(_v, 1, 1, _ck(_v, 2, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_NumberSpinner/momHeatHeight_5e30170b_jn5f/placeHolder", _co.lang, "")), ""); var currVal_10 = 1; var currVal_11 = 0.01; var currVal_12 = false; var currVal_13 = true; var currVal_14 = true; var currVal_15 = "left"; var currVal_16 = true; var currVal_17 = 2; var currVal_18 = true; _ck(_v, 1, 1, [currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18]); var currVal_19 = "momHeatHeight"; _ck(_v, 4, 0, currVal_19); _ck(_v, 7, 0); _ck(_v, 8, 0); var currVal_20 = (0 - 1); _ck(_v, 9, 0, currVal_20); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).hostClass; var currVal_1 = ɵnov(_v, 6).ngClassUntouched; var currVal_2 = ɵnov(_v, 6).ngClassTouched; var currVal_3 = ɵnov(_v, 6).ngClassPristine; var currVal_4 = ɵnov(_v, 6).ngClassDirty; var currVal_5 = ɵnov(_v, 6).ngClassValid; var currVal_6 = ɵnov(_v, 6).ngClassInvalid; var currVal_7 = ɵnov(_v, 6).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_34(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momHeatHeight"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"], textAlign: [3, "textAlign"], option: [4, "option"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "number"; var currVal_11 = "left"; var currVal_12 = _co.momHeatHeight5e30170bJn5fTextOptions; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12); var currVal_13 = "momHeatHeight"; _ck(_v, 3, 0, currVal_13); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_31(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momHeatHeight_5e30170b_jn5f"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_32)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_33)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_34)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = true; _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momHeatHeight"); _ck(_v, 16, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momHeatHeight_5e30170b_jn5f", _co.lang, "\u70ED\u5904\u7406\u9AD8\u5EA6")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momHeatHeight_5e30170b_jn5f", _co.lang, "\u70ED\u5904\u7406\u9AD8\u5EA6")); _ck(_v, 10, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_6); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_36(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_37(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 9, "farris-number-spinner", [["formControlName", "momHeatWidth"], ["id", "momHeatWidth_4b0c944d_pcl3"], ["input-end-edit", ""], ["numberSpinnerRef", ""]], [[2, "f-cmp-number-spinner", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], null, null, View_NumberSpinnerComponent_0, RenderType_NumberSpinnerComponent)), ɵdid(1, 4964352, null, 0, NumberSpinnerComponent, [ElementRef, Renderer2, Injector], { readonly: [0, "readonly"], placeholder: [1, "placeholder"], step: [2, "step"], min: [3, "min"], bigNumber: [4, "bigNumber"], showButton: [5, "showButton"], useThousands: [6, "useThousands"], textAlign: [7, "textAlign"], canNull: [8, "canNull"], precision: [9, "precision"], showZero: [10, "showZero"] }, null), ɵppd(2, 3), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [NumberSpinnerComponent]), ɵdid(4, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(6, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(7, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(8, 4407296, null, 0, NumberSpinnerComponentRefDirective, [Injector, NumberSpinnerComponent, ElementRef, FrameContext], null, null), ɵdid(9, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = !_co.viewModel.stateMachine["editable"]; var currVal_9 = ɵinlineInterpolate(1, "", ɵunv(_v, 1, 1, _ck(_v, 2, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_NumberSpinner/momHeatWidth_4b0c944d_pcl3/placeHolder", _co.lang, "")), ""); var currVal_10 = 1; var currVal_11 = 0.01; var currVal_12 = false; var currVal_13 = true; var currVal_14 = true; var currVal_15 = "left"; var currVal_16 = true; var currVal_17 = 2; var currVal_18 = true; _ck(_v, 1, 1, [currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18]); var currVal_19 = "momHeatWidth"; _ck(_v, 4, 0, currVal_19); _ck(_v, 7, 0); _ck(_v, 8, 0); var currVal_20 = (0 - 1); _ck(_v, 9, 0, currVal_20); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).hostClass; var currVal_1 = ɵnov(_v, 6).ngClassUntouched; var currVal_2 = ɵnov(_v, 6).ngClassTouched; var currVal_3 = ɵnov(_v, 6).ngClassPristine; var currVal_4 = ɵnov(_v, 6).ngClassDirty; var currVal_5 = ɵnov(_v, 6).ngClassValid; var currVal_6 = ɵnov(_v, 6).ngClassInvalid; var currVal_7 = ɵnov(_v, 6).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_38(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momHeatWidth"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"], textAlign: [3, "textAlign"], option: [4, "option"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "number"; var currVal_11 = "left"; var currVal_12 = _co.momHeatWidth4b0c944dPcl3TextOptions; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12); var currVal_13 = "momHeatWidth"; _ck(_v, 3, 0, currVal_13); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_35(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momHeatWidth_4b0c944d_pcl3"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_36)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_37)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_38)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = true; _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momHeatWidth"); _ck(_v, 16, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momHeatWidth_4b0c944d_pcl3", _co.lang, "\u70ED\u5904\u7406\u5BBD\u5EA6")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momHeatWidth_4b0c944d_pcl3", _co.lang, "\u70ED\u5904\u7406\u5BBD\u5EA6")); _ck(_v, 10, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_6); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_40(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_41(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 9, "farris-number-spinner", [["formControlName", "momMaxiWeighing"], ["id", "momMaxiWeighing_8ceb0ab2_xfas"], ["input-end-edit", ""], ["numberSpinnerRef", ""]], [[2, "f-cmp-number-spinner", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], null, null, View_NumberSpinnerComponent_0, RenderType_NumberSpinnerComponent)), ɵdid(1, 4964352, null, 0, NumberSpinnerComponent, [ElementRef, Renderer2, Injector], { readonly: [0, "readonly"], placeholder: [1, "placeholder"], step: [2, "step"], min: [3, "min"], bigNumber: [4, "bigNumber"], showButton: [5, "showButton"], useThousands: [6, "useThousands"], textAlign: [7, "textAlign"], canNull: [8, "canNull"], precision: [9, "precision"], showZero: [10, "showZero"] }, null), ɵppd(2, 3), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [NumberSpinnerComponent]), ɵdid(4, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(6, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(7, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(8, 4407296, null, 0, NumberSpinnerComponentRefDirective, [Injector, NumberSpinnerComponent, ElementRef, FrameContext], null, null), ɵdid(9, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = !_co.viewModel.stateMachine["editable"]; var currVal_9 = ɵinlineInterpolate(1, "", ɵunv(_v, 1, 1, _ck(_v, 2, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_NumberSpinner/momMaxiWeighing_8ceb0ab2_xfas/placeHolder", _co.lang, "")), ""); var currVal_10 = 1; var currVal_11 = 0.01; var currVal_12 = false; var currVal_13 = true; var currVal_14 = true; var currVal_15 = "left"; var currVal_16 = true; var currVal_17 = 2; var currVal_18 = true; _ck(_v, 1, 1, [currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18]); var currVal_19 = "momMaxiWeighing"; _ck(_v, 4, 0, currVal_19); _ck(_v, 7, 0); _ck(_v, 8, 0); var currVal_20 = (0 - 1); _ck(_v, 9, 0, currVal_20); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).hostClass; var currVal_1 = ɵnov(_v, 6).ngClassUntouched; var currVal_2 = ɵnov(_v, 6).ngClassTouched; var currVal_3 = ɵnov(_v, 6).ngClassPristine; var currVal_4 = ɵnov(_v, 6).ngClassDirty; var currVal_5 = ɵnov(_v, 6).ngClassValid; var currVal_6 = ɵnov(_v, 6).ngClassInvalid; var currVal_7 = ɵnov(_v, 6).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_42(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momMaxiWeighing"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"], textAlign: [3, "textAlign"], option: [4, "option"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "number"; var currVal_11 = "left"; var currVal_12 = _co.momMaxiWeighing8ceb0ab2XfasTextOptions; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12); var currVal_13 = "momMaxiWeighing"; _ck(_v, 3, 0, currVal_13); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_39(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "momMaxiWeighing_8ceb0ab2_xfas"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_40)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_41)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_42)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = false; _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momMaxiWeighing"); _ck(_v, 16, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momMaxiWeighing_8ceb0ab2_xfas", _co.lang, "\u6700\u5927\u53EF\u627F\u91CD")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momMaxiWeighing_8ceb0ab2_xfas", _co.lang, "\u6700\u5927\u53EF\u627F\u91CD")); _ck(_v, 10, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_6); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_44(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_45(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 12, "textarea", [["class", "form-control"], ["formControlName", "momRemarks"], ["id", "momRemarks_1d5e26d8_t62p"], ["input-end-edit", ""], ["kendoTextArea", ""], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [2, "k-textarea", null], [1, "dir", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"], [null, "change"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } if (("input" === en)) {
                    var pd_4 = (ɵnov(_v, 8).onInput() !== false);
                    ad = (pd_4 && ad);
                } if (("change" === en)) {
                    var pd_5 = (ɵnov(_v, 8).onValueChange() !== false);
                    ad = (pd_5 && ad);
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 737280, null, 0, TextAreaDirective, [Renderer2, ElementRef, NgZone, ChangeDetectorRef, Injector, [2, RTL]], null, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0, p1_0) { return [p0_0, p1_0]; }, [DefaultValueAccessor, TextAreaDirective]), ɵdid(4, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(6, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(7, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(8, 4800512, null, 0, TextareaAutoSizeDirective, [ElementRef, NgControl, Injector], { enable: [0, "enable"], maxHeight: [1, "maxHeight"] }, null), ɵdid(9, 4931584, null, 0, TextareaWordcountDirective, [ElementRef, Renderer2, Injector], { useWordCount: [0, "useWordCount"], countType: [1, "countType"], onlyShowInDialog: [2, "onlyShowInDialog"] }, null), ɵdid(10, 4931584, null, 0, TextareaZoomDirective, [ElementRef, Renderer2, Injector, [2, TextareaWordcountDirective]], { useZoom: [0, "useZoom"] }, null), ɵdid(11, 4931584, null, 0, TextareaCommentsDirective, [Injector, ElementRef, Renderer2, LocaleService, ComponentFactoryResolver], { useComments: [0, "useComments"], maxHeight: [1, "maxHeight"] }, null), ɵppd(12, 3)], function (_ck, _v) { _ck(_v, 2, 0); var currVal_11 = "momRemarks"; _ck(_v, 4, 0, currVal_11); _ck(_v, 7, 0); var currVal_12 = false; var currVal_13 = 500; _ck(_v, 8, 0, currVal_12, currVal_13); var currVal_14 = false; var currVal_15 = "surplus"; var currVal_16 = false; _ck(_v, 9, 0, currVal_14, currVal_15, currVal_16); var currVal_17 = false; _ck(_v, 10, 0, currVal_17); var currVal_18 = false; var currVal_19 = 500; _ck(_v, 11, 0, currVal_18, currVal_19); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = !_co.viewModel.stateMachine["editable"]; var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_MultiTextBox/momRemarks_1d5e26d8_t62p/placeHolder", _co.lang, "")), ""); var currVal_2 = ɵnov(_v, 2).elementClass; var currVal_3 = ɵnov(_v, 2).direction; var currVal_4 = ɵnov(_v, 6).ngClassUntouched; var currVal_5 = ɵnov(_v, 6).ngClassTouched; var currVal_6 = ɵnov(_v, 6).ngClassPristine; var currVal_7 = ɵnov(_v, 6).ngClassDirty; var currVal_8 = ɵnov(_v, 6).ngClassValid; var currVal_9 = ɵnov(_v, 6).ngClassInvalid; var currVal_10 = ɵnov(_v, 6).ngClassPending; _ck(_v, 0, 1, [currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10]); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_46(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 6, "farris-text", [["formControlName", "momRemarks"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { isTextArea: [0, "isTextArea"], autoSize: [1, "autoSize"], maxHeight: [2, "maxHeight"], type: [3, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(6, 4931584, null, 0, TextareaZoomDirective, [ElementRef, Renderer2, Injector, [2, TextareaWordcountDirective]], { useZoom: [0, "useZoom"] }, null)], function (_ck, _v) { var currVal_8 = true; var currVal_9 = false; var currVal_10 = 500; var currVal_11 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11); var currVal_12 = "momRemarks"; _ck(_v, 3, 0, currVal_12); var currVal_13 = false; _ck(_v, 6, 0, currVal_13); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_43(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label col-form-label-multi"], ["for", "momRemarks_1d5e26d8_t62p"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_44)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_45)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_46)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = false; _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momRemarks"); _ck(_v, 16, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momRemarks_1d5e26d8_t62p", _co.lang, "\u5907\u6CE8")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 0), "modalcontainer_8082_dgyjyheatdevicefromt_momRemarks_1d5e26d8_t62p", _co.lang, "\u5907\u6CE8")); _ck(_v, 10, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_6); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_2(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 25, "div", [["class", "f-form-layout farris-form farris-form-controls-inline"], ["id", "basic-form-layout"]], [[2, "farris-form-controls-inline", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "submit"], [null, "reset"]], function (_v, en, $event) { var ad = true; if (("submit" === en)) {
                    var pd_0 = (ɵnov(_v, 1).onSubmit($event) !== false);
                    ad = (pd_0 && ad);
                } if (("reset" === en)) {
                    var pd_1 = (ɵnov(_v, 1).onReset() !== false);
                    ad = (pd_1 && ad);
                } return ad; }, null, null)), ɵdid(1, 540672, null, 0, FormGroupDirective, [[8, null], [8, null]], { form: [0, "form"] }, null), ɵprd(2048, null, ControlContainer, null, [FormGroupDirective]), ɵdid(3, 16384, null, 0, NgControlStatusGroup, [[4, ControlContainer]], null, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_3)), ɵdid(5, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_7)), ɵdid(7, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_11)), ɵdid(9, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_15)), ɵdid(11, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_19)), ɵdid(13, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_23)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_27)), ɵdid(17, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_31)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_35)), ɵdid(21, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_39)), ɵdid(23, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_43)), ɵdid(25, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = _co.viewModel.form; _ck(_v, 1, 0, currVal_8); var currVal_9 = true; _ck(_v, 5, 0, currVal_9); var currVal_10 = true; _ck(_v, 7, 0, currVal_10); var currVal_11 = true; _ck(_v, 9, 0, currVal_11); var currVal_12 = true; _ck(_v, 11, 0, currVal_12); var currVal_13 = true; _ck(_v, 13, 0, currVal_13); var currVal_14 = true; _ck(_v, 15, 0, currVal_14); var currVal_15 = true; _ck(_v, 17, 0, currVal_15); var currVal_16 = true; _ck(_v, 19, 0, currVal_16); var currVal_17 = true; _ck(_v, 21, 0, currVal_17); var currVal_18 = true; _ck(_v, 23, 0, currVal_18); var currVal_19 = true; _ck(_v, 25, 0, currVal_19); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ((_co.lang === "zh-CHS") || (_co.lang === "zh-CHT")); var currVal_1 = ɵnov(_v, 3).ngClassUntouched; var currVal_2 = ɵnov(_v, 3).ngClassTouched; var currVal_3 = ɵnov(_v, 3).ngClassPristine; var currVal_4 = ɵnov(_v, 3).ngClassDirty; var currVal_5 = ɵnov(_v, 3).ngClassValid; var currVal_6 = ɵnov(_v, 3).ngClassInvalid; var currVal_7 = ɵnov(_v, 3).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_1(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "farris-section", [["class", "f-section-form f-section-in-mainsubcard"], ["id", "basic-form-section"], ["sectionRef", ""]], [[2, "f-section", null], [2, "f-section-maximize", null], [2, "f-section-fill", null], [2, "f-section-accordion", null], [2, "f-state-collapse", null], [2, "f-section-custom-accordion", null]], null, null, View_FarrisSectionComponent_0, RenderType_FarrisSectionComponent)), ɵdid(1, 245760, null, 7, FarrisSectionComponent, [[2, Injector]], { mainTitle: [0, "mainTitle"], subTitle: [1, "subTitle"], showHeader: [2, "showHeader"], enableMaximize: [3, "enableMaximize"], fill: [4, "fill"], expandStatus: [5, "expandStatus"], index: [6, "index"] }, null), ɵqud(335544320, 4, { headerDirective: 0 }), ɵqud(335544320, 5, { headerTitleDirective: 0 }), ɵqud(335544320, 6, { headerContentDirective: 0 }), ɵqud(335544320, 7, { headerToolbarDirective: 0 }), ɵqud(335544320, 8, { extendDirective: 0 }), ɵqud(335544320, 9, { contentDirective: 0 }), ɵqud(335544320, 10, { viewChangeDirective: 0 }), ɵdid(9, 4407296, null, 0, SectionComponentRefDirective, [Injector, FarrisSectionComponent, ElementRef, FrameContext], null, null), (_l()(), ɵand(16777216, null, 0, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_2)), ɵdid(11, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_6 = _co.SectionbasicformsectionMainTitle; var currVal_7 = _co.SectionbasicformsectionSubTitle; var currVal_8 = true; var currVal_9 = false; var currVal_10 = false; var currVal_11 = true; var currVal_12 = _co.index; _ck(_v, 1, 0, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12); _ck(_v, 9, 0); var currVal_13 = true; _ck(_v, 11, 0, currVal_13); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).baseCls; var currVal_1 = ɵnov(_v, 1).maxStatusCls; var currVal_2 = ɵnov(_v, 1).fillCls; var currVal_3 = ɵnov(_v, 1).enableAccordionCls; var currVal_4 = ɵnov(_v, 1).enableCollapseCls; var currVal_5 = ɵnov(_v, 1).enableCustomAccordionCls; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_0(_l) { return ɵvid(0, [ɵpid(0, Modalcontainer8082dgyjyheatdevicefromtLangPipe, [TranslateService, HttpClient]), ɵqud(402653184, 1, { momBy10_654e9973_fylp: 0 }), ɵqud(402653184, 2, { momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4: 0 }), ɵqud(402653184, 3, { momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla: 0 }), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_1)), ɵdid(5, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 5, 0, currVal_0); }, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_Host_0(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 86, "app-basicformcomponent", [], [[8, "className", 0]], null, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_0, RenderType_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent)), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, DgYjyheatDeviceFromTFrmControllerService, DgYjyheatDeviceFromTFrmControllerService, [FrameContext, BindingData]), ɵprd(5120, null, COMMAND_HANDLERS_TOKEN, function (p0_0, p1_0) { return [new Modalcontainer8082dgyjyheatdevicefromtmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChangedHandler(p0_0), new Modalcontainer8082dgyjyheatdevicefromtbasicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1Handler(p1_0)]; }, [DgYjyheatDeviceFromTFrmControllerService, DgYjyheatDeviceFromTFrmControllerService]), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, ViewModel, Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodel, []), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, Form, Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm, []), ɵprd(4608, null, UIState, Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelUIState, []), ɵprd(512, null, Modalcontainer8082dgyjyheatdevicefromtLangService, Modalcontainer8082dgyjyheatdevicefromtLangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(2048, null, Repository, null, [Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZRepository]), ɵprd(131584, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(512, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(512, null, FormControlService, FormControlService, []), ɵprd(512, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(512, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵdid(83, 4440064, null, 0, Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent, [WizardService, KeybindingService, Modalcontainer8082dgyjyheatdevicefromtLangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FocusInvalidService, ComponentManagerService, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "DgYjyheatDeviceFromT-vv9z-component_dgyjyheatdevicefromt_basic-form-component", []), ɵprd(256, null, NAMESPACE, "DgYjyheatDeviceFromT-vv9z-component_dgyjyheatdevicefromt", []), ɵprd(256, null, EXCEPTION_HANDLER, null, [])], function (_ck, _v) { _ck(_v, 83, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 83).cls; _ck(_v, 0, 0, currVal_0); }); }
            var Modalcontainer8082dgyjyheatdevicefromtBasicFormComponentNgFactory = ɵccf("app-basicformcomponent", Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_Host_0, {}, {}, []);

            /**
             * @fileoverview This file was generated by the Angular template compiler. Do not edit.
             *
             * @suppress {suspiciousCode,uselessCode,missingProperties,missingOverride,checkTypes}
             * tslint:disable
             */ 
            var styles_Modalcontainer8082dgyjyheatdevicefromtRootComponent = [styles$2];
            var RenderType_Modalcontainer8082dgyjyheatdevicefromtRootComponent = ɵcrt({ encapsulation: 0, styles: styles_Modalcontainer8082dgyjyheatdevicefromtRootComponent, data: {} });
            function View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_4(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 12, "div", [["class", "f-title"], ["id", "header-title-container"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 1, "span", [["class", "f-title-icon f-text-orna-bill"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 0, "i", [["class", "f-icon f-icon-page-title-record"]], null, null, null, null, null)), (_l()(), ɵeld(3, 0, null, null, 2, "h4", [["class", "f-title-text"]], null, null, null, null, null)), (_l()(), ɵted(4, null, ["", ""])), ɵppd(5, 3), (_l()(), ɵeld(6, 0, null, null, 6, "div", [["class", "f-title-pagination"]], null, null, null, null, null)), (_l()(), ɵeld(7, 0, null, null, 2, "span", [["class", "f-icon f-icon-arrow-w"]], null, [[null, "click"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("click" === en)) {
                    var pd_0 = ((_co.viewModel.stateMachine["canEdit"] && _co.viewModel.ChangeItem1()) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, null, null)), ɵdid(8, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(9, { "f-state-disabled": 0 }), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "f-icon f-icon-arrow-e"]], null, [[null, "click"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("click" === en)) {
                    var pd_0 = ((_co.viewModel.stateMachine["canEdit"] && _co.viewModel.ChangeItem2()) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, null, null)), ɵdid(11, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(12, { "f-state-disabled": 0 })], function (_ck, _v) { var _co = _v.component; var currVal_1 = "f-icon f-icon-arrow-w"; var currVal_2 = _ck(_v, 9, 0, !_co.viewModel.stateMachine["canEdit"]); _ck(_v, 8, 0, currVal_1, currVal_2); var currVal_3 = "f-icon f-icon-arrow-e"; var currVal_4 = _ck(_v, 12, 0, !_co.viewModel.stateMachine["canEdit"]); _ck(_v, 11, 0, currVal_3, currVal_4); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 4, 0, _ck(_v, 5, 0, ɵnov(_v.parent.parent.parent.parent, 0), "title", _co.lang, "\u70ED\u5904\u7406\u8BBE\u5907\u7EF4\u62A4")); _ck(_v, 4, 0, currVal_0); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_5(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 3, "f-response-toolbar", [["class", "col-7 f-toolbar"], ["id", "page-header-toolbar"]], [[2, "f-response-toolbar", null], [2, "position-relative", null]], [[null, "rtClickEvent"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("rtClickEvent" === en)) {
                    var pd_0 = (_co.pageHeaderToolbarClickHandler($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_ResponseToolbarComponent_0, RenderType_ResponseToolbarComponent)), ɵdid(1, 13090816, [["responsebar", 4]], 0, ResponseToolbarComponent, [ElementRef, Renderer2, ChangeDetectorRef, LocaleService], { datas: [0, "datas"], btnState: [1, "btnState"], btnVisible: [2, "btnVisible"], buttonSize: [3, "buttonSize"], popDirection: [4, "popDirection"] }, { rtClickEvent: "rtClickEvent" }), ɵppd(2, 3), ɵppd(3, 3)], function (_ck, _v) { var _co = _v.component; var currVal_2 = _co.pageHeaderToolbarToolbarItems; var currVal_3 = ɵunv(_v, 1, 1, _ck(_v, 2, 0, ɵnov(_v.parent.parent.parent.parent, 1), _co.pageHeaderToolbarToolbarItemsStates, "page-header-toolbar", _co.tracker["page-header-toolbar"])); var currVal_4 = ɵunv(_v, 1, 2, _ck(_v, 3, 0, ɵnov(_v.parent.parent.parent.parent, 2), _co.pageHeaderToolbarToolbarItemsVisibleStates, "page-header-toolbar", _co.tracker["page-header-toolbar"])); var currVal_5 = "default"; var currVal_6 = "default"; _ck(_v, 1, 0, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).frtCls; var currVal_1 = ɵnov(_v, 1).prCls; _ck(_v, 0, 0, currVal_0, currVal_1); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_3(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 4, "div", [["class", "f-page-header-base"], ["id", "header-nav"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_4)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_5)), ɵdid(4, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); var currVal_1 = true; _ck(_v, 4, 0, currVal_1); }, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_2(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 2, "div", [["class", "f-page-header"], ["id", "page-header"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_3)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); }, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_7(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 87, "div", [["class", "f-struct-like-card"], ["id", "like-card-container"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 86, "app-basicformcomponent", [], [[8, "className", 0]], null, null, View_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent_0, RenderType_Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent)), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, DgYjyheatDeviceFromTFrmControllerService, DgYjyheatDeviceFromTFrmControllerService, [FrameContext, BindingData]), ɵprd(5120, null, COMMAND_HANDLERS_TOKEN, function (p0_0, p1_0) { return [new Modalcontainer8082dgyjyheatdevicefromtmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChangedHandler(p0_0), new Modalcontainer8082dgyjyheatdevicefromtbasicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1Handler(p1_0)]; }, [DgYjyheatDeviceFromTFrmControllerService, DgYjyheatDeviceFromTFrmControllerService]), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, ViewModel, Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodel, []), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, Form, Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelForm, []), ɵprd(4608, null, UIState, Modalcontainer8082dgyjyheatdevicefromtBasicFormViewmodelUIState, []), ɵprd(512, null, Modalcontainer8082dgyjyheatdevicefromtLangService, Modalcontainer8082dgyjyheatdevicefromtLangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(2048, null, Repository, null, [Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZRepository]), ɵprd(131584, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(512, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(512, null, FormControlService, FormControlService, []), ɵprd(512, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(512, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵdid(84, 4440064, null, 0, Modalcontainer8082dgyjyheatdevicefromtBasicFormComponent, [WizardService, KeybindingService, Modalcontainer8082dgyjyheatdevicefromtLangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FocusInvalidService, ComponentManagerService, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "DgYjyheatDeviceFromT-vv9z-component_dgyjyheatdevicefromt_basic-form-component", []), ɵprd(256, null, NAMESPACE, "DgYjyheatDeviceFromT-vv9z-component_dgyjyheatdevicefromt", []), ɵprd(256, null, EXCEPTION_HANDLER, null, [])], function (_ck, _v) { _ck(_v, 84, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 84).cls; _ck(_v, 1, 0, currVal_0); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_6(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 2, "div", [["class", "f-page-main"], ["id", "main-container"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_7)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); }, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_1(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 7, "div", [["class", "f-page f-page-card f-page-is-mainsubcard"], ["id", "root-layout"]], [[2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "submit"], [null, "reset"]], function (_v, en, $event) { var ad = true; if (("submit" === en)) {
                    var pd_0 = (ɵnov(_v, 1).onSubmit($event) !== false);
                    ad = (pd_0 && ad);
                } if (("reset" === en)) {
                    var pd_1 = (ɵnov(_v, 1).onReset() !== false);
                    ad = (pd_1 && ad);
                } return ad; }, null, null)), ɵdid(1, 540672, null, 0, FormGroupDirective, [[8, null], [8, null]], { form: [0, "form"] }, null), ɵprd(2048, null, ControlContainer, null, [FormGroupDirective]), ɵdid(3, 16384, null, 0, NgControlStatusGroup, [[4, ControlContainer]], null, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_2)), ɵdid(5, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_6)), ɵdid(7, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_7 = _co.viewModel.form; _ck(_v, 1, 0, currVal_7); var currVal_8 = true; _ck(_v, 5, 0, currVal_8); var currVal_9 = true; _ck(_v, 7, 0, currVal_9); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 3).ngClassUntouched; var currVal_1 = ɵnov(_v, 3).ngClassTouched; var currVal_2 = ɵnov(_v, 3).ngClassPristine; var currVal_3 = ɵnov(_v, 3).ngClassDirty; var currVal_4 = ɵnov(_v, 3).ngClassValid; var currVal_5 = ɵnov(_v, 3).ngClassInvalid; var currVal_6 = ɵnov(_v, 3).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }); }
            function View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_0(_l) { return ɵvid(0, [ɵpid(0, Modalcontainer8082dgyjyheatdevicefromtLangPipe, [TranslateService, HttpClient]), ɵpid(0, ToolbarUsabilityPipe, [Injector, FormElementRegistry, ViewRuleRegistry, FrameContext]), ɵpid(0, ToolbarVisibilityPipe, [Injector, FormElementRegistry, ViewRuleRegistry, FrameContext]), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_1)), ɵdid(4, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 4, 0, currVal_0); }, null); }
            function View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_Host_0(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 134, "app-dgyjyheatdevicefromtvv9zcomponentdgyjyheatdevicefromtrootcomponent", [], [[8, "className", 0]], null, null, View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_0, RenderType_Modalcontainer8082dgyjyheatdevicefromtRootComponent)), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(135680, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(4608, null, ViewModel, Modalcontainer8082dgyjyheatdevicefromtRootViewmodel, []), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(135680, null, Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZRepository, Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZRepository, [Injector]), ɵprd(6144, null, Repository, null, [Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZRepository]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(5120, null, COMMAND_HANDLERS_TOKEN, function (p0_0, p0_1, p1_0, p1_1, p2_0, p2_1, p3_0, p3_1, p4_0, p4_1, p5_0, p5_1, p6_0, p6_1, p6_2, p6_3, p7_0, p7_1, p7_2, p7_3, p7_4, p8_0, p8_1, p8_2, p8_3, p9_0, p9_1, p9_2, p9_3, p10_0, p10_1, p10_2, p11_0, p11_1, p11_2, p12_0, p12_1, p12_2, p12_3, p12_4, p13_0, p13_1) { return [new Modalcontainer8082dgyjyheatdevicefromtLoad1Handler(p0_0, p0_1), new Modalcontainer8082dgyjyheatdevicefromtLoadAndAdd1Handler(p1_0, p1_1), new Modalcontainer8082dgyjyheatdevicefromtLoadAndView1Handler(p2_0, p2_1), new Modalcontainer8082dgyjyheatdevicefromtLoadAndEdit1Handler(p3_0, p3_1), new Modalcontainer8082dgyjyheatdevicefromtAdd1Handler(p4_0, p4_1), new Modalcontainer8082dgyjyheatdevicefromtEdit1Handler(p5_0, p5_1), new Modalcontainer8082dgyjyheatdevicefromtSave1Handler(p6_0, p6_1, p6_2, p6_3), new Modalcontainer8082dgyjyheatdevicefromtCancel1Handler(p7_0, p7_1, p7_2, p7_3, p7_4), new Modalcontainer8082dgyjyheatdevicefromtChangeItem1Handler(p8_0, p8_1, p8_2, p8_3), new Modalcontainer8082dgyjyheatdevicefromtChangeItem2Handler(p9_0, p9_1, p9_2, p9_3), new Modalcontainer8082dgyjyheatdevicefromtsubmitWithBizDefKey1Handler(p10_0, p10_1, p10_2), new Modalcontainer8082dgyjyheatdevicefromtcancelSubmitWithDataId1Handler(p11_0, p11_1, p11_2), new Modalcontainer8082dgyjyheatdevicefromtrootviewmodelSaveAndClose1Handler(p12_0, p12_1, p12_2, p12_3, p12_4), new Modalcontainer8082dgyjyheatdevicefromtrootviewmodelClose1Handler(p13_0, p13_1)]; }, [NavigationMiddlewareService, CommandService, CardDataService, StateMachineService, CardDataService, StateMachineService, CardDataService, StateMachineService, CardDataService, StateMachineService, CardDataService, StateMachineService, ValidationService, EndEditService, CardDataService, StateMachineService, ValidationService, EndEditService, PaginationService, CardDataService, StateMachineService, ChangeItemService, PaginationService, CardDataService, StateMachineService, ChangeItemService, PaginationService, CardDataService, StateMachineService, WfTaskHandlerService, CardDataService, StateMachineService, WfTaskHandlerService, CardDataService, StateMachineService, ValidationService, ListDataService, EndEditService, NavigationService, StateMachineService, EndEditService, NavigationService]), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(4608, null, FormControlService, FormControlService, []), ɵprd(4608, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(4608, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, WFSubmiteService, WFSubmiteService, [Injector, ComponentFactoryResolver, BsModalService, [2, I18nService$1]]), ɵprd(4608, null, WFFlowchartService, WFFlowchartService, [MessagerService, Injector, ComponentFactoryResolver, BsModalService]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, CloudprintService, CloudprintService, [ɵa$1, ComponentFactoryResolver, ɵb$1, ɵc$1, Injector, ApplicationRef, NotifyService, AppService, [2, ɵl], BsModalService]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, FrameworkSessionService, FrameworkSessionService, [[2, SessionService]]), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(5120, null, RESOLVER_TOKEN, function (p0_0) { return [new EntityDependencyResolver(p0_0), new StateDependencyResolver(), new CommentDependencyResolver()]; }, [Repository]), ɵprd(4608, null, ResolverRegistry, ResolverRegistry, [Injector, [2, RESOLVER_TOKEN]]), ɵprd(4608, null, ResolveService, ResolveService, [Injector, ResolverRegistry]), ɵprd(4608, null, ExpressionExecutor, ExpressionExecutor, []), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, Form, Modalcontainer8082dgyjyheatdevicefromtRootViewmodelForm, []), ɵprd(4608, null, UIState, Modalcontainer8082dgyjyheatdevicefromtRootViewmodelUIState, []), ɵprd(4608, null, UriService, UriService, [BE_SERVER_URI_TOKEN]), ɵprd(4608, null, Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZProxy, Modalcontainer8082dgyjyheatdevicefromtDGMOMGLSYMXTSJSBTZProxy, [HttpClient, UriService]), ɵprd(4608, null, Declaration, Modalcontainer8082dgyjyheatdevicefromtEventDeclaration, []), ɵprd(6144, null, TranslateToken, null, [Modalcontainer8082dgyjyheatdevicefromtLangService]), ɵprd(5120, null, WEBAPI_PREFIX_TOKEN, ɵ0$4, [GSPFrameworkCommonService]), ɵprd(4608, null, ExpressionResult, ExpressionResult, [Injector]), ɵprd(5120, null, LISTENER_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p0_4, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2, p3_3, p4_0, p4_1, p4_2, p4_3) { return [new UIStateChangeListener(p0_0, p0_1, p0_2, p0_3, p0_4), new RepositoryChangeListener(p1_0, p1_1, p1_2), new BindingDataChangeListener(p2_0, p2_1, p2_2), new StateMachineChangeListener(p3_0, p3_1, p3_2, p3_3), new ExpressionResultChangeListener(p4_0, p4_1, p4_2, p4_3)]; }, [Injector, UIState, NAMESPACE, FRAME_ID, BindingData, Injector, Repository, NAMESPACE, Injector, BindingData, NAMESPACE, Injector, [2, StateMachine], NAMESPACE, FRAME_ID, Injector, ExpressionResult, NAMESPACE, FRAME_ID]), ɵprd(4608, null, ViewRuleRegistry, ViewRuleRegistry, []), ɵprd(5120, null, FORM_RULE_RESOLVERS_TOKEN, function () { return [new BindingDataFormRuleResolver(), new ExpressionFormRuleResolver(), new StateMachineFormRuleResolver(), new StaticFormRuleResolver(), new UIStateFormRuleResolver()]; }, []), ɵprd(4608, null, FormRuleResolverRegistry, FormRuleResolverRegistry, [Injector, FORM_RULE_RESOLVERS_TOKEN]), ɵprd(4608, null, FormRuleResolverService, FormRuleResolverService, [Injector, FormRuleResolverRegistry]), ɵprd(4608, null, FormRuleDependencyRegistry, FormRuleDependencyRegistry, []), ɵprd(4608, null, FormElementRegistry, FormElementRegistry, [Injector, ELEMENT_MANIFEST_SERVICE_TOKEN, FormRuleResolverService, FormRuleDependencyRegistry]), ɵprd(5120, null, EFFECTOR_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2, p3_3, p4_0, p4_1, p4_2, p4_3, p5_0, p5_1, p5_2, p5_3, p5_4, p6_0, p6_1, p6_2, p6_3, p6_4, p7_0, p7_1, p7_2, p7_3, p7_4, p7_5) { return [new RepositoryEffector(p0_0, p0_1, p0_2, p0_3), new UIStateEffector(p1_0, p1_1, p1_2), new ReadonlyEffector(p2_0, p2_1, p2_2), new DependencyEffector(p3_0, p3_1, p3_2, p3_3), new RelativeEffector(p4_0, p4_1, p4_2, p4_3), new ValidateEffector(p5_0, p5_1, p5_2, p5_3, p5_4), new RequiredEffector(p6_0, p6_1, p6_2, p6_3, p6_4), new VisibleEffector(p7_0, p7_1, p7_2, p7_3, p7_4, p7_5)]; }, [Injector, Repository, NAMESPACE, BindingData, Injector, UIState, NAMESPACE, Injector, NAMESPACE, FrameContext, Injector, Repository, NAMESPACE, BindingData, Injector, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN, NAMESPACE, Injector, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN, NAMESPACE, FrameContext, Injector, Repository, NAMESPACE, FrameContext, [2, ViewRuleRegistry], Injector, NAMESPACE, FrameContext, Repository, [2, FormElementRegistry], [2, ViewRuleRegistry]]), ɵprd(4608, null, ListenerRegistry, ListenerRegistry, [[2, LISTENER_TOKEN], [2, Injector]]), ɵprd(4608, null, Listeners, Listeners, [[2, ListenerRegistry]]), ɵprd(4608, null, EffectorRegistry, EffectorRegistry, [Injector, [2, EFFECTOR_TOKEN]]), ɵprd(4608, null, EffectorFactory, EffectorFactory, [Injector, EffectorRegistry]), ɵprd(4608, null, ExpressionRegistry, ExpressionRegistry, [Injector, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, [2, TranslateToken]]), ɵprd(4608, null, ExpressionEventEmitter, ExpressionEventEmitter, [Listeners]), ɵprd(4608, null, ExpressionManager, ExpressionManager, [Injector, ResolveService, ExpressionExecutor, ExpressionRegistry, ExpressionResult, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN]), ɵprd(4608, null, ExpressionResultFactory, ExpressionResultFactory, [Injector, ExpressionRegistry, ExpressionManager, ExpressionResult]), ɵprd(5120, null, EVENT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p0_4, p0_5, p0_6, p1_0, p1_1, p1_2, p1_3, p1_4, p1_5, p1_6, p2_0, p2_1, p2_2, p2_3, p2_4, p2_5, p2_6, p3_0, p3_1, p3_2, p3_3, p3_4, p3_5, p3_6, p4_0, p4_1, p4_2, p4_3, p4_4, p4_5, p4_6, p5_0, p5_1, p5_2, p5_3, p5_4, p5_5, p5_6, p6_0, p6_1, p6_2, p6_3, p6_4, p6_5, p6_6, p7_0, p7_1, p7_2, p7_3, p7_4, p7_5, p7_6, p8_0, p8_1, p8_2, p8_3, p8_4, p8_5, p8_6, p9_0, p9_1, p9_2, p9_3, p9_4, p9_5, p9_6, p10_0, p10_1, p10_2, p10_3, p10_4, p10_5, p10_6) { return [new RepositoryAddEntityEventHandler(p0_0, p0_1, p0_2, p0_3, p0_4, p0_5, p0_6), new RepositoryRemoveEntityEventHandler(p1_0, p1_1, p1_2, p1_3, p1_4, p1_5, p1_6), new EntityValueChangedEventHandler(p2_0, p2_1, p2_2, p2_3, p2_4, p2_5, p2_6), new StateValueChangedEventHandler(p3_0, p3_1, p3_2, p3_3, p3_4, p3_5, p3_6), new RepositoryLoadEventHandler(p4_0, p4_1, p4_2, p4_3, p4_4, p4_5, p4_6), new EntityUpdateEventHandler(p5_0, p5_1, p5_2, p5_3, p5_4, p5_5, p5_6), new BindingDataAppendObjectEventHandler(p6_0, p6_1, p6_2, p6_3, p6_4, p6_5, p6_6), new BindingDataValueChangeEventHandler(p7_0, p7_1, p7_2, p7_3, p7_4, p7_5, p7_6), new BindingDataRemoveObjectEventHandler(p8_0, p8_1, p8_2, p8_3, p8_4, p8_5, p8_6), new BindingDataLoadEventHandler(p9_0, p9_1, p9_2, p9_3, p9_4, p9_5, p9_6), new BindingDataSelectionChangedEventHandler(p10_0, p10_1, p10_2, p10_3, p10_4, p10_5, p10_6)]; }, [Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult]), ɵprd(4608, null, EventHandlerRegistry, EventHandlerRegistry, [[2, EVENT_HANDLER_TOKEN]]), ɵprd(4608, null, ExpressionEngineImpl, ExpressionEngineImpl, [Injector, ExpressionRegistry, ExpressionEventEmitter, ResolverRegistry, EventHandlerRegistry, ResolveService]), ɵprd(4608, null, EventsEmitter, EventsEmitter, [Listeners]), ɵprd(4608, null, BindingPathParser, BindingPathParser, [Injector]), ɵprd(5120, null, FORM_ELEMENT_FILTERS_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2) { return [new BindingDataEventFormElementFilter(p0_0, p0_1, p0_2, p0_3), new StateChangeEventFormElementFilter(p1_0, p1_1, p1_2), new StateMachineChangeFormElementFilter(p2_0, p2_1, p2_2), new ExpressionResultChangeEventFormElementFilter(p3_0, p3_1, p3_2)]; }, [Injector, FormRuleDependencyRegistry, FormElementRegistry, BindingPathParser, Injector, FormRuleDependencyRegistry, FormElementRegistry, Injector, FormRuleDependencyRegistry, FormElementRegistry, Injector, FormRuleDependencyRegistry, FormElementRegistry]), ɵprd(4608, null, FormElementFilterRegistry, FormElementFilterRegistry, [Injector, FORM_ELEMENT_FILTERS_TOKEN]), ɵprd(4608, null, FormElementFilterService, FormElementFilterService, [FormElementFilterRegistry]), ɵprd(4608, null, ViewTracker, ViewTracker, [Injector, EventsEmitter, FormElementFilterService, ChangeDetectorRef, [2, FormElementRegistry]]), ɵprd(5120, null, VIEW_RULE_EFFECTOR_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p1_0, p1_1, p1_2, p1_3, p2_0, p2_1, p2_2, p2_3) { return [new ReadonlyViewRuleEffector(p0_0, p0_1, p0_2, p0_3), new RequiredViewRuleEffector(p1_0, p1_1, p1_2, p1_3), new VisibleViewRuleEffector(p2_0, p2_1, p2_2, p2_3)]; }, [Injector, BindingPathParser, FrameContext, NAMESPACE, Injector, BindingPathParser, FrameContext, NAMESPACE, Injector, BindingPathParser, FrameContext, NAMESPACE]), ɵprd(4608, null, ViewRuleEffectorRegistry, ViewRuleEffectorRegistry, [Injector, VIEW_RULE_EFFECTOR_TOKEN]), ɵprd(4608, null, ViewRuleEngine, ViewRuleEngine, [Injector, ViewRuleRegistry, FormElementRegistry, ViewRuleEffectorRegistry, ViewTracker, BindingPathParser]), ɵprd(4608, null, BACK_END_MESSAGE_HANDLER_TOKEN, BackEndMessageHandler, [Injector, FrameContext, TranslateToken]), ɵprd(512, null, Modalcontainer8082dgyjyheatdevicefromtLangService, Modalcontainer8082dgyjyheatdevicefromtLangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(512, null, VerifyDetailService, VerifyDetailService, [ComponentFactoryResolver, Injector, ApplicationRef]), ɵprd(512, null, StateMachine, Modalcontainer8082dgyjyheatdevicefromtRootViewmodelStateMachine, []), ɵdid(128, 4440064, null, 0, Modalcontainer8082dgyjyheatdevicefromtRootComponent, [WizardService, KeybindingService, Modalcontainer8082dgyjyheatdevicefromtLangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FrameworkService, ApplicationParamService, VerifyDetailService, StateMachine, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "DgYjyheatDeviceFromT-vv9z-component_dgyjyheatdevicefromt_root-component", []), ɵprd(256, null, NAMESPACE, "DgYjyheatDeviceFromT-vv9z-component_dgyjyheatdevicefromt", []), ɵprd(256, null, FORM_METADATA_ID_TOKEN, "0df9c9fe-ce62-4488-b587-103808e7b534", []), ɵprd(256, null, ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, true, []), ɵprd(256, null, EXCEPTION_HANDLER, null, []), ɵprd(256, null, CHANGE_SET_POLICY_TOKEN, "valid", [])], function (_ck, _v) { _ck(_v, 128, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 128).cls; _ck(_v, 0, 0, currVal_0); }); }
            var Modalcontainer8082dgyjyheatdevicefromtRootComponentNgFactory = ɵccf("app-dgyjyheatdevicefromtvv9zcomponentdgyjyheatdevicefromtrootcomponent", Modalcontainer8082dgyjyheatdevicefromtRootComponent, View_Modalcontainer8082dgyjyheatdevicefromtRootComponent_Host_0, {}, {}, []);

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
            var DgYjyheatDeviceFromZModuleNgFactory = exports('DgYjyheatDeviceFromZModuleNgFactory', ɵcmf(DgYjyheatDeviceFromZModule, [RootComponent], function (_l) { return ɵmod([ɵmpd(512, ComponentFactoryResolver, ɵCodegenComponentFactoryResolver, [[8, [LoadingComponentNgFactory, TooltipComponentNgFactory, ModalBackdropComponentNgFactory, ModalContainerComponentNgFactory, MessagerComponentNgFactory, NotifyContainerComponentNgFactory, PopoverContainerComponentNgFactory, SingleListComponentNgFactory, PopupComponentNgFactory, ɵbNgFactory, ɵiNgFactory, ɵwNgFactory, ɵbfNgFactory, ɵcNgFactory, ɵeNgFactory, ɵbbNgFactory, ɵbcNgFactory, FileListComponentNgFactory, WfApprovalLogsComponentNgFactory, TimePickerPanelComponentNgFactory, CalendarComponentNgFactory, FarrisContextMenuComponentNgFactory, SearchPanelComponentNgFactory, SearchFieldPanelComponentNgFactory, DataTableComponentNgFactory, TreeTableComponentNgFactory, LookupLeftComponentNgFactory, LookupTabsComponentNgFactory, LookupQuickSelectPanelComponentNgFactory, LookupAdvancedLayoutComponentNgFactory, LookupFilterBarComponentNgFactory, FilterPanelComponentNgFactory, NgbTooltipWindowNgFactory, ɵaNgFactory, UIFlowchartComponentNgFactory, ɵEmptyOutletComponentNgFactory, LanguageTextPanelComponentNgFactory, EnumEditorComponentNgFactory, FilterEditorComponentNgFactory, SortEditorComponentNgFactory, ɵlNgFactory, DatagridTextboxComponentNgFactory, DatagridTextareaComponentNgFactory, ɵaNgFactory$1, ɵbNgFactory$1, ɵcNgFactory$1, ɵdNgFactory, ɵeNgFactory$1, ɵfNgFactory, ɵgNgFactory, ɵhNgFactory, ɵiNgFactory$1, ɵjNgFactory, ɵkNgFactory, DatagridEnumEditorComponentNgFactory, DatagridSortEditorComponentNgFactory, DatagridFilterEditorComponentNgFactory, TaskExecuteComponentNgFactory, TaskAssigninfoComponentNgFactory, ProcessSelectorComponentNgFactory, AssigneeInfoComponentNgFactory, TaskCommentComponentNgFactory, CommentManageComponentNgFactory, VerifyDetailComponentNgFactory, StringFilterCellComponentNgFactory, NumericFilterCellComponentNgFactory, BooleanFilterCellComponentNgFactory, DateFilterCellComponentNgFactory, StringFilterMenuComponentNgFactory, NumericFilterMenuComponentNgFactory, DateFilterMenuComponentNgFactory, BooleanFilterMenuComponentNgFactory, FileUploadComponentNgFactory, UploadDialogComponentNgFactory, ɵbNgFactory$2, QueryConditionComponentNgFactory, OrganizationSelectorComponentNgFactory, GridOrganizationSelectorComponentNgFactory, ɵcNgFactory$2, ɵeNgFactory$2, ProcessSelectorComponentNgFactory$1, WfWorkitemHandleComponentNgFactory, UserHelperComponentNgFactory, TaskAssignComponentNgFactory, TaskSignaddComponentNgFactory, TaskTransferComponentNgFactory, ɵaNgFactory$2, FilterRowComponentNgFactory, FilterTextboxComponentNgFactory, FilterCheckboxComponentNgFactory, ConditionEditorComponentNgFactory, FilterDatalistComponentNgFactory, FilterRowPanelComponentNgFactory, FilterRowEditorComponentNgFactory, FilterSelectComponentNgFactory, ɵdNgFactory$1, ɵfNgFactory$1, ɵgNgFactory$1, ɵhNgFactory$1, ɵiNgFactory$2, ɵbNgFactory$3, ɵcNgFactory$3, ɵdNgFactory$2, ɵeNgFactory$3, ɵfNgFactory$2, ɵgNgFactory$2, ɵhNgFactory$2, BatchEditDialogComponentNgFactory, ResultConfirmComponentNgFactory, DiscussionPersonnelComponentNgFactory, MultiDownloadInfoComponentNgFactory, PreviewTextboxComponentNgFactory, PreviewComboListComponentNgFactory, DatagridSettingsComponentNgFactory, SimpleColumnsComponentNgFactory, NewSchemeComponentNgFactory, SchemeListComponentNgFactory, NewHeaderFormComponentNgFactory, SetColumnsComponentNgFactory, PreviewMultiHeadersComponentNgFactory, FEPageModalComponentNgFactory, FEModalBackdropComponentNgFactory, ɵaNgFactory$3, FeatureEditorComponentNgFactory, RootComponentNgFactory, Modalcontainer8082dgyjyheatdevicefromtRootComponentNgFactory]], [3, ComponentFactoryResolver], NgModuleRef]), ɵmpd(4608, NgLocalization, NgLocaleLocalization, [LOCALE_ID, [2, ɵangular_packages_common_common_a]]), ɵmpd(4608, ɵangular_packages_forms_forms_j, ɵangular_packages_forms_forms_j, []), ɵmpd(4608, FormBuilder, FormBuilder, []), ɵmpd(4608, CommonUtils, CommonUtils, []), ɵmpd(4608, RuntimeStateService, RuntimeStateService, [CommonUtils]), ɵmpd(4608, IdService, IdService, []), ɵmpd(4608, OverLayHiddenService, OverLayHiddenService, []), ɵmpd(4608, DialogService$1, DialogService$1, []), ɵmpd(135680, GridComponent, GridComponent, [BrowserSupportService, SelectionService, ElementRef, GroupInfoService, GroupsService, ChangeNotificationService, DetailsService, EditService$1, FilterService$1, PDFService, ResponsiveService, Renderer2, ExcelService, NgZone, ScrollSyncService, DomEventsService, ColumnResizingService, ChangeDetectorRef, ColumnReorderService, ColumnInfoService, NavigationService$1, SortService, LocalizationService$1]), ɵmpd(4608, DateTimeHelperService, DateTimeHelperService, []), ɵmpd(4608, NumberHelperService, NumberHelperService, []), ɵmpd(4608, FarrisKendoGridFormatService, FarrisKendoGridFormatService, [DateTimeHelperService, NumberHelperService]), ɵmpd(4608, FarrisTreetableFormatService, FarrisTreetableFormatService, []), ɵmpd(4608, LocaleService, LocaleService, [LOCALE_ID, CommonUtils, [2, FARRIS_LOCAL_CUSTOM_DATA]]), ɵmpd(4608, AttentionService, AttentionService, [RendererFactory2, NgZone]), ɵmpd(4608, PositioningService, PositioningService, [RendererFactory2, PLATFORM_ID]), ɵmpd(4608, ComponentLoaderFactory, ComponentLoaderFactory, [ComponentFactoryResolver, NgZone, Injector, PositioningService, ApplicationRef]), ɵmpd(4608, BsModalService, BsModalService, [RendererFactory2, ComponentLoaderFactory, NgZone]), ɵmpd(4608, NotifyService, NotifyService, [ComponentFactoryResolver, Injector, ApplicationRef]), ɵmpd(4608, PaginationService$1, PaginationService$1, []), ɵmpd(4608, PopoverConfig, PopoverConfig, []), ɵmpd(4608, MessagerService, MessagerService, [BsModalService, Injector]), ɵmpd(4608, ColumnFormatService, ColumnFormatService, [DateTimeHelperService, NumberHelperService]), ɵmpd(4608, HttpXsrfTokenExtractor, ɵangular_packages_common_http_http_g, [DOCUMENT, PLATFORM_ID, ɵangular_packages_common_http_http_e]), ɵmpd(4608, ɵangular_packages_common_http_http_h, ɵangular_packages_common_http_http_h, [HttpXsrfTokenExtractor, ɵangular_packages_common_http_http_f]), ɵmpd(5120, HTTP_INTERCEPTORS, function (p0_0) { return [p0_0]; }, [ɵangular_packages_common_http_http_h]), ɵmpd(4608, LoadingService, LoadingService, [ApplicationRef, ComponentFactoryResolver, Injector]), ɵmpd(4608, ComboLocaleService, ComboLocaleService, [LocaleService]), ɵmpd(4608, PopupService, PopupService, [ApplicationRef, ComponentFactoryResolver, Injector, [2, POPUP_CONTAINER]]), ɵmpd(4608, ɵj, ɵj, []), ɵmpd(4608, ɵs, ɵs, []), ɵmpd(4608, ɵn, ɵn, []), ɵmpd(4608, ɵu, ɵu, []), ɵmpd(4608, ɵv, ɵv, [ɵu]), ɵmpd(4608, SessionService, SessionService, []), ɵmpd(4608, HttpService, HttpService, [HttpClient, SessionService]), ɵmpd(4608, ɵo, ɵo, []), ɵmpd(4608, ɵz, ɵz, []), ɵmpd(4608, ɵd, ɵd, [HttpService, HttpClient, ɵz]), ɵmpd(4608, ɵa$4, ɵa$4, [HttpService, HttpClient]), ɵmpd(4608, ɵy, ɵy, []), ɵmpd(4608, ɵa$1, ɵa$1, [HttpClient]), ɵmpd(4608, ɵb$1, ɵb$1, [HttpClient]), ɵmpd(4608, ɵc$1, ɵc$1, [HttpClient]), ɵmpd(4608, FrameworkVariableService, FrameworkVariableService, []), ɵmpd(4608, CookieService, CookieService, [DOCUMENT, PLATFORM_ID]), ɵmpd(4608, LanguageService$1, LanguageService$1, [CookieService]), ɵmpd(4608, FrmI18nSettingService, FrmI18nSettingService, [FrameworkVariableService, LanguageService$1, HttpService]), ɵmpd(4608, AppService, AppService, [HttpService, SessionService, [2, FrmI18nSettingService]]), ɵmpd(4608, CloudprintService, CloudprintService, [ɵa$1, ComponentFactoryResolver, ɵb$1, ɵc$1, Injector, ApplicationRef, NotifyService, AppService, [2, ɵl], BsModalService]), ɵmpd(4608, WindowContainerService, WindowContainerService, []), ɵmpd(4608, WindowService, WindowService, [ComponentFactoryResolver, WindowContainerService]), ɵmpd(4608, WfApprovalLogsService, WfApprovalLogsService, [MessagerService, Injector, ComponentFactoryResolver, BsModalService]), ɵmpd(4608, NgbDropdownConfig, NgbDropdownConfig, []), ɵmpd(4608, FarrisContextMenuService, FarrisContextMenuService, [ComponentFactoryResolver, Injector]), ɵmpd(4608, TreetableService, TreetableService, []), ɵmpd(4608, ResizeService, ResizeService, []), ɵmpd(4608, TTHotkeys, TTHotkeys, [EventManager]), ɵmpd(4608, QuerySolutionService, QuerySolutionService, []), ɵmpd(4608, FilterService$2, FilterService$2, []), ɵmpd(4608, ConvertorService$1, ConvertorService$1, []), ɵmpd(4608, SolutionService$1, SolutionService$1, []), ɵmpd(4608, ErrorHandler, ɵt, []), ɵmpd(4608, ValidatorMessagerService, ValidatorMessagerService, []), ɵmpd(4608, NgbTooltipConfig, NgbTooltipConfig, []), ɵmpd(4608, TabService, TabService, [[2, TabConfig]]), ɵmpd(4608, UiFlowchartService, UiFlowchartService, [HttpService]), ɵmpd(4608, WFFlowchartService, WFFlowchartService, [MessagerService, Injector, ComponentFactoryResolver, BsModalService]), ɵmpd(4608, TaskService, TaskService, [HttpService, MessagerService]), ɵmpd(4608, I18nService$2, I18nService$2, []), ɵmpd(4608, CacheStorageAbstract, CacheMemoryStorage, []), ɵmpd(4608, CacheService, CacheService, [[2, CacheStorageAbstract]]), ɵmpd(4608, FrmEventBus, FrmEventBus, []), ɵmpd(4608, FuncsService, FuncsService, [[2, FrameworkVariableService]]), ɵmpd(4608, FrameworkService, FrameworkService, [HttpService, Router, CacheService, SessionService, FrmEventBus, FuncsService, LoadingService$1, [2, AppService], [2, FrmI18nSettingService]]), ɵmpd(4608, WfTaskHandlerService, WfTaskHandlerService, [WfApprovalLogsService, WFFlowchartService, Injector, ComponentFactoryResolver, BsModalService, TaskService, NotifyService, I18nService$2, FrameworkService, ApplicationRef]), ɵmpd(4608, AppContextManager, AppContextManager, []), ɵmpd(135680, AppContext, AppContext, [[2, Injector], [2, AppContextManager], [3, AppContext]]), ɵmpd(4608, FormLoadingService, FormLoadingService, [LoadingService, [2, HideEventService], [2, AppContext]]), ɵmpd(4608, LanguageService, LanguageService, [[2, LOCALE_ID]]), ɵmpd(4608, FormMessageService, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵmpd(4608, FormNotifyService, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵmpd(4608, FormErrorService, FormErrorService, [FormMessageService, [2, LanguageService]]), ɵmpd(4608, WizardService, WizardService, []), ɵmpd(4608, FormWizardService, FormWizardService, [WizardService]), ɵmpd(4608, CheckService, CheckService, []), ɵmpd(4608, DataCheckService, DataCheckService, [FormMessageService, FormNotifyService, [2, LanguageService]]), ɵmpd(4608, FrameEventBus, FrameEventBus, []), ɵmpd(4608, EventService, EventService, [FrameEventBus]), ɵmpd(4608, ComponentManagerService, ComponentManagerService, []), ɵmpd(4608, FilterService, FilterService, []), ɵmpd(4608, KeybindingService, KeybindingService, []), ɵmpd(4608, QuerystringService, QuerystringService, []), ɵmpd(4608, RuntimeFrameworkService, RuntimeFrameworkService, []), ɵmpd(4608, ParamService, ParamService, [QuerystringService, RuntimeFrameworkService]), ɵmpd(4608, MenuStateService, MenuStateService, []), ɵmpd(4608, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵmpd(4608, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵmpd(4608, RouterParamService, RouterParamService, []), ɵmpd(4608, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵmpd(4608, ApplicationParamService, ApplicationParamService, [[2, ParamService], [2, RuntimeFrameworkService]]), ɵmpd(4608, FilterConditionService, FilterConditionService, []), ɵmpd(4608, UserSettingsToken, UserSettingsService, [Injector, [2, FrmI18nSettingService]]), ɵmpd(4608, VerifyDetailService, VerifyDetailService, [ComponentFactoryResolver, Injector, ApplicationRef]), ɵmpd(4608, BasePathService, BasePathService, []), ɵmpd(4608, GSPFrameworkCommonService, GSPFrameworkCommonService, []), ɵmpd(4608, IntlService, CldrIntlService, [LOCALE_ID]), ɵmpd(4608, DOMService, DOMService, []), ɵmpd(4608, CenturyViewService, CenturyViewService, []), ɵmpd(4608, DecadeViewService, DecadeViewService, []), ɵmpd(4608, MonthViewService, MonthViewService, [IntlService]), ɵmpd(4608, YearViewService, YearViewService, [IntlService]), ɵmpd(4608, WeekNamesService, WeekNamesService, [IntlService]), ɵmpd(135680, ResizeBatchService, ResizeBatchService, [NgZone]), ɵmpd(4608, NavigationService$2, NavigationService$2, [BusViewService]), ɵmpd(4608, DOMService$1, DOMService$1, []), ɵmpd(4608, HoursService, HoursService, [IntlService]), ɵmpd(4608, MinutesService, MinutesService, [IntlService]), ɵmpd(4608, SecondsService, SecondsService, [IntlService]), ɵmpd(4608, DayPeriodService, DayPeriodService, [IntlService]), ɵmpd(4608, UploadService, UploadService, [HttpService, HttpClient]), ɵmpd(4608, DownloadService, DownloadService, []), ɵmpd(4608, UploadDialogService, UploadDialogService, [BsModalService, ComponentFactoryResolver, Injector]), ɵmpd(4608, SolutionService, SolutionService, [NotifyService]), ɵmpd(4608, ConvertorService, ConvertorService, []), ɵmpd(4608, StateService, StateService, [NotifyService, LocaleService]), ɵmpd(4608, TaskCommentService, TaskCommentService, [HttpService]), ɵmpd(4608, TaskCommentUIState, TaskCommentUIState, []), ɵmpd(4608, TaskCommentViewModel, TaskCommentViewModel, [TaskCommentUIState, HttpService]), ɵmpd(4608, I18nService$3, I18nService$3, []), ɵmpd(4608, TaskCommentRepository, TaskCommentRepository, []), ɵmpd(4608, TaskService$1, TaskService$1, [HttpService]), ɵmpd(4608, UserService, UserService, [HttpClient, HttpService, SessionService]), ɵmpd(4608, I18nService$1, I18nService$1, []), ɵmpd(4608, WFSubmiteService, WFSubmiteService, [Injector, ComponentFactoryResolver, BsModalService, [2, I18nService$1]]), ɵmpd(4608, CloudPrintAttachmentService, CloudPrintAttachmentService, [ɵa$1, ComponentFactoryResolver, Injector, ApplicationRef, NotifyService, AppService, BsModalService, HttpClient, CloudprintService]), ɵmpd(4608, ɵe, ɵe, [HttpClient]), ɵmpd(4608, ViewChangeService, ViewChangeService, []), ɵmpd(4608, ViewChangeManageService, ViewChangeManageService, []), ɵmpd(4608, ConvertorService$2, ConvertorService$2, []), ɵmpd(4608, SolutionService$2, SolutionService$2, []), ɵmpd(4608, QuerySolutionService$1, QuerySolutionService$1, []), ɵmpd(135680, FarrisScrollSpyService, FarrisScrollSpyService, [NgZone]), ɵmpd(4608, DiscussionListService, DiscussionListService, []), ɵmpd(4608, FFileUploadAdaptUnifileConfigService, FFileUploadAdaptUnifileConfigService, [[2, FFileUploadAdaptUnifileConfigToken]]), ɵmpd(4608, UploadServerService, FfileuploadAdaptUnifileService, [UploadService, FFileUploadAdaptUnifileConfigService, [2, Injector]]), ɵmpd(4608, FFileUploaderService, FFileUploaderService, [[2, UploadServerService], [2, Injector]]), ɵmpd(4608, FileViewerService, FileViewerService, [BsModalService, ComponentFactoryResolver, Injector, ɵa$4, MessagerService, CloudprintService, AppService]), ɵmpd(4608, FfilepreviewAdaptUnifileService, FfilepreviewAdaptUnifileService, [FileViewerService, FFileUploadAdaptUnifileConfigService, [2, DownloadService], [2, Injector]]), ɵmpd(4608, EditorService, EditorService, []), ɵmpd(4608, I18nService, I18nService, [[2, LOCALE_ID]]), ɵmpd(4608, FEScrollCollapsibleAreaService, FEScrollCollapsibleAreaService, []), ɵmpd(4608, GRID_SETTINGS_SERVICE, DatagridSettingsService, [Injector, BsModalService, MessagerService, IdService, LocaleService]), ɵmpd(4608, WindowVariableService, WindowVariableService, []), ɵmpd(4608, TabEntityService, TabEntityService, []), ɵmpd(4608, FEPageModalService, FEPageModalService, [RendererFactory2, [2, ComponentLoaderFactory], Injector, NgZone]), ɵmpd(4608, EventBus, EventBus, []), ɵmpd(4608, Subscription, Subscription, []), ɵmpd(4608, RestfulService, RestfulService, [HttpClient]), ɵmpd(5120, VARIABLE_PARSERS, function () { return [new FrameIdVariableParser(), new ɵa$5(), new EventParamVariableParser(), new DataVariableParser(), new UIStateVariableParser(), new StateMachineVariableParser(), new CommandVariableParser(), new FrameIdVariableParser(), new ɵa$5(), new EventParamVariableParser(), new DataVariableParser(), new UIStateVariableParser(), new StateMachineVariableParser(), new CommandVariableParser()]; }, []), ɵmpd(4608, VariableParseService, VariableParseService, [VARIABLE_PARSERS]), ɵmpd(5120, BE_SERVER_URI_TOKEN, ɵ2$4, []), ɵmpd(1073742336, CommonModule, CommonModule, []), ɵmpd(1073742336, ɵangular_packages_forms_forms_bc, ɵangular_packages_forms_forms_bc, []), ɵmpd(1073742336, FormsModule, FormsModule, []), ɵmpd(1073742336, ReactiveFormsModule, ReactiveFormsModule, []), ɵmpd(1073742336, PanelBarModule, PanelBarModule, []), ɵmpd(1073742336, SplitterModule$1, SplitterModule$1, []), ɵmpd(1073742336, TabStripModule, TabStripModule, []), ɵmpd(1073742336, LayoutModule, LayoutModule, []), ɵmpd(1073742336, FarrisCommonModule, FarrisCommonModule, []), ɵmpd(1073742336, KendoBindingModule, KendoBindingModule, []), ɵmpd(1073742336, FlexLayoutModule, FlexLayoutModule, []), ɵmpd(1073742336, LocaleModule, LocaleModule, []), ɵmpd(1073742336, LoadingModule, LoadingModule, []), ɵmpd(1073742336, PerfectScrollbarModule, PerfectScrollbarModule, []), ɵmpd(1073742336, AngularDraggableModule, AngularDraggableModule, []), ɵmpd(1073742336, FAreaResponseModule, FAreaResponseModule, []), ɵmpd(1073742336, FarrisTooltipModule, FarrisTooltipModule, []), ɵmpd(1073742336, ModalModule, ModalModule, []), ɵmpd(1073742336, MessagerModule, MessagerModule, []), ɵmpd(1073742336, NotifyModule, NotifyModule, []), ɵmpd(1073742336, PaginationModule, PaginationModule, []), ɵmpd(1073742336, PopoverModule, PopoverModule, []), ɵmpd(1073742336, InputGroupModule, InputGroupModule, []), ɵmpd(1073742336, DateHelperModule, DateHelperModule, []), ɵmpd(1073742336, NumberHelperModule, NumberHelperModule, []), ɵmpd(1073742336, DataColumnModule, DataColumnModule, []), ɵmpd(1073742336, FarrisFormsModule, FarrisFormsModule, []), ɵmpd(1073742336, DataTableModule, DataTableModule, []), ɵmpd(1073742336, FarrisDialogModule, FarrisDialogModule, []), ɵmpd(1073742336, HttpClientXsrfModule, HttpClientXsrfModule, []), ɵmpd(1073742336, HttpClientModule, HttpClientModule, []), ɵmpd(1073742336, DatalistModule, DatalistModule, []), ɵmpd(1073742336, ComboListModule, ComboListModule, []), ɵmpd(1073742336, ButtonModule, ButtonModule, []), ɵmpd(1073742336, ButtonGroupModule, ButtonGroupModule, []), ɵmpd(1073742336, PopupModule, PopupModule, []), ɵmpd(1073742336, ListModule, ListModule, []), ɵmpd(1073742336, SplitButtonModule, SplitButtonModule, []), ɵmpd(1073742336, DropDownButtonModule, DropDownButtonModule, []), ɵmpd(1073742336, ButtonsModule, ButtonsModule, []), ɵmpd(1073742336, ɵf, ɵf, []), ɵmpd(1073742336, ɵh, ɵh, []), ɵmpd(1073742336, ɵbe, ɵbe, []), ɵmpd(1073742336, ɵg, ɵg, []), ɵmpd(1073742336, ɵt$1, ɵt$1, []), ɵmpd(1073742336, ɵbg, ɵbg, []), ɵmpd(1073742336, ɵbh, ɵbh, []), ɵmpd(1073742336, FileListModule, FileListModule, []), ɵmpd(1073742336, WfApprovalLogsModule, WfApprovalLogsModule, []), ɵmpd(1073742336, LayoutModule$1, LayoutModule$1, []), ɵmpd(1073742336, FDropdownDirectiveTypeModule, FDropdownDirectiveTypeModule, []), ɵmpd(1073742336, NgbDropdownModule, NgbDropdownModule, []), ɵmpd(1073742336, FarrisSectionModule, FarrisSectionModule, []), ɵmpd(1073742336, NgxPaginationModule, NgxPaginationModule, []), ɵmpd(1073742336, ScrollbarModule, ScrollbarModule, []), ɵmpd(1073742336, TimePickerModule, TimePickerModule, []), ɵmpd(1073742336, FarrisDatePickerModule, FarrisDatePickerModule, []), ɵmpd(1073742336, FarrisContextMenuModule, FarrisContextMenuModule, []), ɵmpd(1073742336, TreeTableModule, TreeTableModule, []), ɵmpd(1073742336, SwitchModule, SwitchModule, []), ɵmpd(1073742336, NumberSpinnerModule, NumberSpinnerModule, []), ɵmpd(1073742336, SearchBoxModule, SearchBoxModule, []), ɵmpd(1073742336, LookupModule, LookupModule, []), ɵmpd(1073742336, FilterConditionModule, FilterConditionModule, []), ɵmpd(1073742336, FilterPanelModule, FilterPanelModule, []), ɵmpd(1073742336, FarrisSidebarModule, FarrisSidebarModule, []), ɵmpd(1073742336, SimpleFilterModule, SimpleFilterModule, []), ɵmpd(1073742336, DatagridSmartFilterModule, DatagridSmartFilterModule, []), ɵmpd(1073742336, DatagridModule, DatagridModule, []), ɵmpd(1073742336, NgbTooltipModule, NgbTooltipModule, []), ɵmpd(1073742336, FarrisTabsModule, FarrisTabsModule, []), ɵmpd(1073742336, SplitterModule, SplitterModule, []), ɵmpd(1073742336, UiFlowchartModule, UiFlowchartModule, []), ɵmpd(1073742336, RouterModule, RouterModule, [[2, ɵangular_packages_router_router_a], [2, Router]]), ɵmpd(1073742336, CommonSharedModule, CommonSharedModule, []), ɵmpd(1073742336, TaskImplApiModule, TaskImplApiModule, []), ɵmpd(1073742336, WfSignModule, WfSignModule, []), ɵmpd(1073742336, AvatarModule, AvatarModule, []), ɵmpd(1073742336, ComboLookupModule, ComboLookupModule, []), ɵmpd(1073742336, LanguageTextboxModule, LanguageTextboxModule, []), ɵmpd(1073742336, EnumEditorModule, EnumEditorModule, []), ɵmpd(1073742336, FilterModule, FilterModule, []), ɵmpd(1073742336, SorterModule, SorterModule, []), ɵmpd(1073742336, DatagridEditorsModule, DatagridEditorsModule, []), ɵmpd(1073742336, WfTaskHandlerModule, WfTaskHandlerModule, []), ɵmpd(512, WorkFlowMessageService, WorkFlowMessageService, []), ɵmpd(512, WorkFlowMessage, WorkFlowMessage, [Injector, WorkFlowMessageService]), ɵmpd(1073742336, CommandServicesModule, CommandServicesModule, [WorkFlowMessage]), ɵmpd(1073742336, FResponseToolbarModule, FResponseToolbarModule, []), ɵmpd(1073742336, FormMessageModule, FormMessageModule, []), ɵmpd(1073742336, TranslateModule, TranslateModule, []), ɵmpd(1073742336, VerifyDetailModule, VerifyDetailModule, []), ɵmpd(1073742336, FarrisRTFModule, FarrisRTFModule, []), ɵmpd(1073742336, SharedModule, SharedModule, []), ɵmpd(1073742336, DragAndDropModule, DragAndDropModule, []), ɵmpd(1073742336, GroupModule, GroupModule, []), ɵmpd(1073742336, EventsModule, EventsModule, []), ɵmpd(1073742336, NumericTextBoxModule, NumericTextBoxModule, []), ɵmpd(1073742336, IntlModule, IntlModule, []), ɵmpd(1073742336, EventsModule$1, EventsModule$1, []), ɵmpd(1073742336, DateInputModule, DateInputModule, []), ɵmpd(1073742336, CalendarCommonModule, CalendarCommonModule, []), ɵmpd(1073742336, TemplatesModule, TemplatesModule, []), ɵmpd(1073742336, VirtualizationModule, VirtualizationModule, []), ɵmpd(1073742336, CalendarModule$1, CalendarModule$1, []), ɵmpd(1073742336, DatePickerModule, DatePickerModule, []), ɵmpd(1073742336, BodyModule, BodyModule, []), ɵmpd(1073742336, ResizeSensorModule, ResizeSensorModule, []), ɵmpd(1073742336, SharedDirectivesModule, SharedDirectivesModule, []), ɵmpd(1073742336, SharedModule$1, SharedModule$1, []), ɵmpd(1073742336, DropDownListModule, DropDownListModule, []), ɵmpd(1073742336, AutoCompleteModule, AutoCompleteModule, []), ɵmpd(1073742336, TextBoxModule, TextBoxModule, []), ɵmpd(1073742336, DraggableModule, DraggableModule, []), ɵmpd(1073742336, SliderModule, SliderModule, []), ɵmpd(1073742336, SwitchModule$1, SwitchModule$1, []), ɵmpd(1073742336, MaskedTextBoxModule, MaskedTextBoxModule, []), ɵmpd(1073742336, InputsModule, InputsModule, []), ɵmpd(1073742336, SharedFilterModule, SharedFilterModule, []), ɵmpd(1073742336, RowFilterModule, RowFilterModule, []), ɵmpd(1073742336, FilterMenuModule, FilterMenuModule, []), ɵmpd(1073742336, ColumnMenuModule, ColumnMenuModule, []), ɵmpd(1073742336, HeaderModule, HeaderModule, []), ɵmpd(1073742336, FooterModule, FooterModule, []), ɵmpd(1073742336, PagerModule, PagerModule, []), ɵmpd(1073742336, GridModule, GridModule, []), ɵmpd(1073742336, MultiViewCalendarModule, MultiViewCalendarModule, []), ɵmpd(1073742336, CalendarsModule, CalendarsModule, []), ɵmpd(1073742336, TimePickerModule$1, TimePickerModule$1, []), ɵmpd(1073742336, DateRangeModule, DateRangeModule, []), ɵmpd(1073742336, DateInputsModule, DateInputsModule, []), ɵmpd(1073742336, ComboBoxModule, ComboBoxModule, []), ɵmpd(1073742336, MultiSelectModule$1, MultiSelectModule$1, []), ɵmpd(1073742336, DropDownsModule, DropDownsModule, []), ɵmpd(1073742336, FarrisTagModule, FarrisTagModule, []), ɵmpd(1073742336, ProgressModule, ProgressModule, []), ɵmpd(1073742336, UploadModule, UploadModule, []), ɵmpd(1073742336, UploadDialogMoudle, UploadDialogMoudle, []), ɵmpd(1073742336, FieldGroupModule, FieldGroupModule, []), ɵmpd(1073742336, FarrisTimeSpinnerModule, FarrisTimeSpinnerModule, []), ɵmpd(1073742336, ProgressStepModule, ProgressStepModule, []), ɵmpd(1073742336, WizardModule, WizardModule, []), ɵmpd(1073742336, MultiSelectModule, MultiSelectModule, []), ɵmpd(1073742336, QueryConditionModule, QueryConditionModule, []), ɵmpd(1073742336, OrganizationSelectorModule, OrganizationSelectorModule, []), ɵmpd(1073742336, QuerySolutionModule, QuerySolutionModule, []), ɵmpd(1073742336, FarrisButtonModule, FarrisButtonModule, []), ɵmpd(1073742336, ListViewModule, ListViewModule, []), ɵmpd(1073742336, ListNavModule, ListNavModule, []), ɵmpd(1073742336, TextModule, TextModule, []), ɵmpd(1073742336, WFCommentModule, WFCommentModule, []), ɵmpd(1073742336, WFRuntimeModule, WFRuntimeModule, []), ɵmpd(1073742336, DatagridFilterRowModule, DatagridFilterRowModule, []), ɵmpd(1073742336, FarrisPanelModule, FarrisPanelModule, []), ɵmpd(1073742336, CloudPrintModule, CloudPrintModule, []), ɵmpd(1073742336, FarrisHtmlEditorModule, FarrisHtmlEditorModule, []), ɵmpd(1073742336, ViewChangeModule, ViewChangeModule, []), ɵmpd(1073742336, ListFilterModule, ListFilterModule, []), ɵmpd(1073742336, CalendarModule, CalendarModule, []), ɵmpd(1073742336, ScrollspyModule, ScrollspyModule, []), ɵmpd(1073742336, DynamicControlGroupModule, DynamicControlGroupModule, []), ɵmpd(1073742336, FarrisFooterModule, FarrisFooterModule, []), ɵmpd(1073742336, BatchEditDialogModule, BatchEditDialogModule, []), ɵmpd(1073742336, TreeModule, TreeModule, []), ɵmpd(1073742336, DiscussionGroupModule, DiscussionGroupModule, []), ɵmpd(1073742336, NavModule, NavModule, []), ɵmpd(1073742336, TagsModule, TagsModule, []), ɵmpd(1073742336, FFileUploadModule, FFileUploadModule, []), ɵmpd(1073742336, FfileuploadAdaptUnifileModule, FfileuploadAdaptUnifileModule, []), ɵmpd(1073742336, DatagridSettingsModule, DatagridSettingsModule, []), ɵmpd(1073742336, EditorModule, EditorModule, []), ɵmpd(1073742336, FrmCommonModule, FrmCommonModule, []), ɵmpd(1073742336, FEHeaderFooterModule, FEHeaderFooterModule, []), ɵmpd(1073742336, FEPageModalModule, FEPageModalModule, []), ɵmpd(1073742336, FeatureEditorModule, FeatureEditorModule, []), ɵmpd(1073742336, FEScrollCollapsibleAreaModule, FEScrollCollapsibleAreaModule, []), ɵmpd(1073742336, DgYjyheatDeviceFromZRoutingModule, DgYjyheatDeviceFromZRoutingModule, []), ɵmpd(1073742336, Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTRoutingModule, Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTRoutingModule, []), ɵmpd(512, TranslateStore, TranslateStore, []), ɵmpd(512, ɵangular_packages_common_http_http_d, ɵangular_packages_common_http_http_d, []), ɵmpd(2048, XhrFactory, null, [ɵangular_packages_common_http_http_d]), ɵmpd(512, HttpXhrBackend, HttpXhrBackend, [XhrFactory]), ɵmpd(2048, HttpBackend, null, [HttpXhrBackend]), ɵmpd(512, HttpHandler, ɵHttpInterceptingHandler, [HttpBackend, Injector]), ɵmpd(512, HttpClient, HttpClient, [HttpHandler]), ɵmpd(1024, TranslateLoader, ɵ0$7, [HttpClient]), ɵmpd(512, TranslateCompiler, TranslateFakeCompiler, []), ɵmpd(512, TranslateParser, TranslateDefaultParser, []), ɵmpd(512, MissingTranslationHandler, JitMissingTranslationHandler, []), ɵmpd(256, USE_DEFAULT_LANG, undefined, []), ɵmpd(256, USE_STORE, undefined, []), ɵmpd(512, TranslateService, TranslateService, [TranslateStore, TranslateLoader, TranslateCompiler, TranslateParser, MissingTranslationHandler, USE_DEFAULT_LANG, USE_STORE]), ɵmpd(512, Modalcontainer8082dgyjyheatdevicefromtTranslateResolveService, Modalcontainer8082dgyjyheatdevicefromtTranslateResolveService, [TranslateService, HttpClient]), ɵmpd(1073742336, Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTModule, Modalcontainer8082dgyjyheatdevicefromtDgYjyheatDeviceFromTModule, [Modalcontainer8082dgyjyheatdevicefromtTranslateResolveService]), ɵmpd(512, TranslateResolveService, TranslateResolveService, [TranslateService, HttpClient]), ɵmpd(1073742336, DgYjyheatDeviceFromZModule, DgYjyheatDeviceFromZModule, [TranslateResolveService]), ɵmpd(256, LOCALE_ID, ɵ1$5, []), ɵmpd(256, FARRIS_LOCAL_CUSTOM_DATA, {}, []), ɵmpd(256, MESSAGER_DEFAULT_CONFIG, MessagerDefaultConfig, []), ɵmpd(256, ɵangular_packages_common_http_http_e, "XSRF-TOKEN", []), ɵmpd(256, ɵangular_packages_common_http_http_f, "X-XSRF-TOKEN", []), ɵmpd(256, LOADING_DEFAULT_CONFIG, loaddingDefaultConfig, []), ɵmpd(256, SWITCH_OPTIONS, {}, []), ɵmpd(256, SCROLLBAR_CONFIG, { minScrollbarLength: 20 }, []), ɵmpd(256, TabConfig, undefined, []), ɵmpd(1024, GRID_EDITORS, function () { return [{ name: "textarea", value: DatagridTextareaComponent }, { name: "textbox", value: DatagridTextboxComponent }, { name: "checkbox", value: ɵa$6 }, { name: "datepicker", value: ɵb$3 }, { name: "input-group", value: ɵc$2 }, { name: "select", value: ɵd$1 }, { name: "lookup", value: ɵe$1 }, { name: "numberbox", value: ɵf$1 }, { name: "combolist", value: ɵg$1 }, { name: "switch", value: ɵh$1 }, { name: "timepicker", value: ɵi }, { name: "combo-lookup", value: ɵj$1 }, { name: "language-textbox", value: ɵk }, { name: "enum-editor", value: DatagridEnumEditorComponent }, { name: "filter-editor", value: DatagridFilterEditorComponent }, { name: "sort-editor", value: DatagridSortEditorComponent }, { name: "textarea", value: DatagridTextareaComponent }, { name: "textbox", value: DatagridTextboxComponent }, { name: "checkbox", value: ɵa$6 }, { name: "datepicker", value: ɵb$3 }, { name: "input-group", value: ɵc$2 }, { name: "select", value: ɵd$1 }, { name: "lookup", value: ɵe$1 }, { name: "numberbox", value: ɵf$1 }, { name: "combolist", value: ɵg$1 }, { name: "switch", value: ɵh$1 }, { name: "timepicker", value: ɵi }, { name: "combo-lookup", value: ɵj$1 }, { name: "language-textbox", value: ɵk }, { name: "enum-editor", value: DatagridEnumEditorComponent }, { name: "filter-editor", value: DatagridFilterEditorComponent }, { name: "sort-editor", value: DatagridSortEditorComponent }, { name: "textarea", value: DatagridTextareaComponent }, { name: "textbox", value: DatagridTextboxComponent }, { name: "checkbox", value: ɵa$6 }, { name: "datepicker", value: ɵb$3 }, { name: "input-group", value: ɵc$2 }, { name: "select", value: ɵd$1 }, { name: "lookup", value: ɵe$1 }, { name: "numberbox", value: ɵf$1 }, { name: "combolist", value: ɵg$1 }, { name: "switch", value: ɵh$1 }, { name: "timepicker", value: ɵi }, { name: "combo-lookup", value: ɵj$1 }, { name: "language-textbox", value: ɵk }, { name: "enum-editor", value: DatagridEnumEditorComponent }, { name: "filter-editor", value: DatagridFilterEditorComponent }, { name: "sort-editor", value: DatagridSortEditorComponent }]; }, []), ɵmpd(256, TOUCH_ENABLED, touchEnabled, []), ɵmpd(256, TOUCH_ENABLED$1, touchEnabled$1, []), ɵmpd(256, GRID_FILTER_ROW, FilterRowComponent, []), ɵmpd(256, ɵb$4, { modules: defaultModules }, []), ɵmpd(256, FFileUploadAPIServiceToken, null, []), ɵmpd(1024, ROUTES, function () { return [[{ path: "", component: RootComponent, children: [], resolve: { "translate": TranslateResolveService } }], [{ path: "", component: Modalcontainer8082dgyjyheatdevicefromtRootComponent, children: [], resolve: { "translate": Modalcontainer8082dgyjyheatdevicefromtTranslateResolveService } }]]; }, []), ɵmpd(256, TINYMCE_SCRIPT_SRC, "/platform/common/web/assets/tinymce/tinymce.min.js", []), ɵmpd(256, FORM_PATH_TOKEN, "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheatdevicefromz/", [])]); }));

        }
    };
});
