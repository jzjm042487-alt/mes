/*! UPDATE TIME: 2025/8/12 09:55:57 */
System.register(['@angular/core', 'tslib', '@angular/common', '@angular/forms', '@farris/kendo-binding', '@progress/kendo-angular-layout', '@farris/ui-flex-layout', '@farris/ui-forms', '@farris/ui-forms/validation-message', '@farris/ui-loading', '@farris/ui-messager', '@farris/ui-notify', '@farris/ui-response-toolbar', '@farris/bef', '@ngx-translate/core', '@ngx-translate/http-loader', 'rxjs', 'rxjs/operators', '@angular/common/http', '@angular/platform-browser', '@farris/rtf', '@farris/devkit', '@farris/command-services', '@farris/ui-verify-detail', '@ecp-caf/caf-common', '@gsp-sys/rtf-common', '@farris/ui-tooltip', '@progress/kendo-angular-grid', '@progress/kendo-angular-dateinputs', '@farris/ui-common', '@farris/ui-common/date', '@progress/kendo-angular-dropdowns', '@progress/kendo-angular-buttons', '@progress/kendo-angular-inputs', '@progress/kendo-angular-intl', '@progress/kendo-angular-intl/locales/zh/all', '@farris/ui-lookup', '@farris/ui-treetable', '@farris/ui-field-group', '@farris/ui-tabs', '@farris/ui-tag', '@farris/ui-sidebar', '@gsp-svc/formdoc-upload', '@farris/ui-section', '@farris/ui-datepicker', '@farris/ui-time-spinner', '@farris/ui-datagrid', '@farris/ui-wizard', '@gsp-cmp/querysolution', '@farris/ui-button', '@farris/ui-list-view', '@farris/ui-time-picker', '@farris/ui-draggable', '@farris/ui-splitter', '@farris/ui-list-nav', '@farris/ui-text', '@gsp-wf/rtdevkit', '@farris/ui-multi-select', '@farris/ui-input-group', '@farris/ui-combo-list', '@farris/ui-html-editor', '@gsp-svc/cloudprint', '@farris/ui-datagrid-editors', '@farris/ui-view-change', '@farris/ui-switch', '@farris/ui-list-filter', '@farris/ui-filter', '@farris/ui-avatar', '@farris/ui-calendar', '@gsp-wf/ui-flowchart', '@farris/ui-number-spinner', '@farris/ui-combo-lookup', '@farris/ui-scrollspy', '@gsp-svc/file-viewer', '@farris/ui-language-textbox', '@farris/dynamic-control-group', '@farris/ui-batch-edit-dialog', '@farris/ui-datagrid-filter', '@farris/ui-datagrid-settings', '@farris/ui-footer', '@farris/discussion-group', '@farris/ui-nav', '@farris/tags', '@farris/ui-editor', '@farris/extend-fileupload-adapt-unifile', '@farris/extend-header-footer', '@farris/extend-page-modal', '@farris/ui-feature-editor', '@farris/extend-scroll-collapsible-area', '@angular/router', '@farris/ui-loading/farris-ui-loading.ngfactory', '@farris/ui-tooltip/farris-ui-tooltip.ngfactory', '@farris/ui-modal/farris-ui-modal.ngfactory', '@farris/ui-messager/farris-ui-messager.ngfactory', '@farris/ui-notify/farris-ui-notify.ngfactory', '@farris/ui-popover/farris-ui-popover.ngfactory', '@farris/ui-forms/farris-ui-forms.ngfactory', '@progress/kendo-angular-popup.ngfactory', '@gsp-svc/file-viewer/gsp-svc-file-viewer.ngfactory', '@gsp-wf/wf-approval-logs/gsp-wf-wf-approval-logs.ngfactory', '@farris/ui-time-picker/farris-ui-time-picker.ngfactory', '@farris/ui-datepicker/farris-ui-datepicker.ngfactory', '@farris/ui-context-menu/farris-ui-context-menu.ngfactory', '@farris/ui-search-box/farris-ui-search-box.ngfactory', '@farris/ui-datatable/farris-ui-datatable.ngfactory', '@farris/ui-treetable/farris-ui-treetable.ngfactory', '@farris/ui-lookup/farris-ui-lookup.ngfactory', '@farris/ui-filter-panel/farris-ui-filter-panel.ngfactory', '@farris/ui-tabs/farris-ui-tabs.ngfactory', '@farris/ui-splitter/farris-ui-splitter.ngfactory', '@gsp-wf/ui-flowchart/gsp-wf-ui-flowchart.ngfactory', '@farris/ui-language-textbox/farris-ui-language-textbox.ngfactory', '@farris/ui-enum-editor/farris-ui-enum-editor.ngfactory', '@farris/ui-filter-editor/farris-ui-filter-editor.ngfactory', '@farris/ui-sort-editor/farris-ui-sort-editor.ngfactory', '@farris/ui-datagrid-editors/farris-ui-datagrid-editors.ngfactory', '@gsp-wf/wf-task-handler/gsp-wf-wf-task-handler.ngfactory', '@farris/ui-verify-detail/farris-ui-verify-detail.ngfactory', '@progress/kendo-angular-grid.ngfactory', '@gsp-svc/formdoc-upload/gsp-svc-formdoc-upload.ngfactory', '@farris/component-querycondition/farris-component-querycondition.ngfactory', '@farris/ui-organization-selector/farris-ui-organization-selector.ngfactory', '@gsp-cmp/querysolution/gsp-cmp-querysolution.ngfactory', '@gsp-wf/rtdevkit/gsp-wf-rtdevkit.ngfactory', '@farris/ui-datagrid-filter/farris-ui-datagrid-filter.ngfactory', '@gsp-svc/cloudprint/gsp-svc-cloudprint.ngfactory', '@farris/dynamic-control-group/farris-dynamic-control-group.ngfactory', '@farris/ui-batch-edit-dialog/farris-ui-batch-edit-dialog.ngfactory', '@farris/discussion-group/farris-discussion-group.ngfactory', '@farris/extend-file-upload/farris-extend-file-upload.ngfactory', '@farris/ui-datagrid-settings/farris-ui-datagrid-settings.ngfactory', '@farris/extend-page-modal/farris-extend-page-modal.ngfactory', '@farris/ui-feature-editor/farris-ui-feature-editor.ngfactory', '@farris/component-querycondition', '@farris/ui-modal', '@farris/ui-locale', '@farris/ui-section/farris-ui-section.ngfactory', '@farris/ui-response-toolbar/farris-ui-response-toolbar.ngfactory', '@farris/ui-datagrid/farris-ui-datagrid.ngfactory', '@farris/ui-dialog', '@gsp-wf/wf-task-handler', '@farris/ui-text/farris-ui-text.ngfactory', '@farris/ui-common/number', '@farris/ui-forms/validation-message/farris-ui-forms-validation-message.ngfactory', '@farris/ui-number-spinner/farris-ui-number-spinner.ngfactory', '@farris/ui-combo-lookup/farris-ui-combo-lookup.ngfactory', '@progress/kendo-angular-l10n', '@farris/ui-modal/positioning', '@farris/ui-modal/component-loader', '@farris/ui-pagination', '@farris/ui-popover', '@farris/ui-common/column', '@progress/kendo-angular-popup', '@progress/kendo-angular-dialog', '@gsp-wf/wf-approval-logs', '@farris/ui-context-menu', '@farris/ui-common/events', '@farris/ui-filter-condition', '@progress/kendo-angular-resize-sensor', '@gsp-wf/ui-comment', '@farris/extend-file-upload', '@farris/ui-perfect-scrollbar', '@farris/ui-area-response', '@farris/ui-datatable', '@farris/ui-datalist', '@farris/ui-layout', '@farris/ui-dropdown', '@farris/ui-search-box', '@farris/ui-filter-panel', '@gsp-wf/task-impl-api', '@gsp-wf/wf-sign', '@farris/ui-enum-editor', '@farris/ui-filter-editor', '@farris/ui-sort-editor', '@farris/ui-progress', '@farris/ui-progress-step', '@farris/ui-organization-selector', '@farris/ui-panel', '@farris/ui-tree'], function (exports, module) {
    'use strict';
    var Pipe, Injectable, Injector, HostBinding, Component, ElementRef, NgModule, ViewChild, TemplateRef, LOCALE_ID, ɵcmf, ɵmod, ɵmpd, ComponentFactoryResolver, ɵCodegenComponentFactoryResolver, NgModuleRef, ɵcrt, ɵccf, ɵvid, ɵeld, ɵdid, ViewContainerRef, ChangeDetectorRef, ɵprd, ApplicationRef, ɵnov, ɵqud, ɵand, ɵted, NgZone, Renderer2, ɵpad, ɵpid, ɵppd, ɵunv, IterableDiffers, KeyValueDiffers, ɵpod, ɵinlineInterpolate, Inject, InjectionToken, PLATFORM_ID, RendererFactory2, ErrorHandler, __decorate, __metadata, __extends, CommonModule, NgIf, NgClass, DOCUMENT, isPlatformBrowser, NgLocalization, NgLocaleLocalization, ɵangular_packages_common_common_a, FormControl, FormsModule, ReactiveFormsModule, FormGroupDirective, ControlContainer, NgControlStatusGroup, DefaultValueAccessor, COMPOSITION_BUFFER_MODE, MaxLengthValidator, NG_VALIDATORS, NG_VALUE_ACCESSOR, FormControlName, ɵangular_packages_forms_forms_k, NgControl, NgControlStatus, ɵangular_packages_forms_forms_j, FormBuilder, ɵangular_packages_forms_forms_bc, DateConverter, KendoBindingModule, SectionComponentRefDirective, FarrisDatagridUseBindingDataDirective, EditableDirective, FarrisDataGridEndEditDirective, FarrisDataGridRemoteSummaryDirective, DatagridComponentRefDirective, ToolbarUsabilityPipe, ToolbarVisibilityPipe, FarrisQuerySolutionEventBindDirective, ElementVisibilityPipe, ElementRequiredPipe, ElementReadonlyPipe, InputEndEditDirective, NumberSpinnerComponentRefDirective, ComboLookupComponentRefDirective, ComboLookupDataMappingDirective, FarrisKendoGridFormatService, FarrisTreetableFormatService, LayoutModule, PanelBarModule, SplitterModule$1, TabStripModule, FlexLayoutModule, FarrisFormsModule, TextareaAutoSizeDirective, TextareaWordcountDirective, TextareaZoomDirective, TextareaCommentsDirective, FormMessageModule, ValidationMessageComponent, LoadingModule, LoadingService, LOADING_DEFAULT_CONFIG, loaddingDefaultConfig, MessagerModule, MessagerService, MESSAGER_DEFAULT_CONFIG, MessagerDefaultConfig, NotifyModule, NotifyService, FResponseToolbarModule, ResponseToolbarComponent, Uri, UriService, BefProxy, BefRepository, BefLookupRestService, DefaultComboHttpService, FrameworkSessionService, BE_SESSION_HANDLING_STRATEGY_TOKEN, BE_SERVER_URI_TOKEN, TranslateService, TranslateModule, TranslateLoader, MissingTranslationHandler, TranslateStore, TranslateCompiler, TranslateFakeCompiler, TranslateParser, TranslateDefaultParser, USE_DEFAULT_LANG, USE_STORE, TranslateHttpLoader, of, Observable, switchMap, catchError, tap, HttpClient, HttpXsrfTokenExtractor, ɵangular_packages_common_http_http_g, ɵangular_packages_common_http_http_e, ɵangular_packages_common_http_http_h, ɵangular_packages_common_http_http_f, HTTP_INTERCEPTORS, HttpClientXsrfModule, HttpClientModule, ɵangular_packages_common_http_http_d, XhrFactory, HttpXhrBackend, HttpBackend, HttpHandler, ɵHttpInterceptingHandler, DomSanitizer, EventManager, BasePathService, GSPFrameworkCommonService, resolveBasePath, FarrisRTFModule, Declaration, NgCommand, ViewModel, NgField, NgEntity, Entity, NgObject, NgRepository, NgValidateForm, Form, NgState, State, NgRenderState, StateMachine, UIState, NgCommandHandler, CommandHandler, FrameContext, NgDeclaration, NgAction, FARRIS_DEVKIT_FRAME_PROVIDERS, FRAME_ID, BindingData, Repository, NAMESPACE, FORM_METADATA_ID_TOKEN, TranslateToken, ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS, FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS, EXCEPTION_HANDLER, CHANGE_SET_POLICY_TOKEN, BACK_END_MESSAGE_HANDLER_TOKEN, COMMAND_HANDLERS_TOKEN, FrameComponent, NgSubscription, AppContext, PARAM_TYPE_TRANSFORM_TOKEN, FORM_ID, NgFormControl, FARRIS_DEVKIT_APP_PROVIDERS, FORM_PATH_TOKEN, CommandHandlerRegistry, CommandHandlerExtenderRegistry, COMMAND_HANDLER_EXTENDERS_TOKEN, CommandHandlerFactory, VariableParseService, CommandBus, RouterParamService, ResolveService, ExpressionExecutor, FORM_MANIFEST_SERVICE_TOKEN, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN, FRAME_COMPONENT_INIT_HANDLER_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, ELEMENT_MANIFEST_SERVICE_TOKEN, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, UserSettingsToken, AppContextManager, RESOLVER_TOKEN, EntityDependencyResolver, StateDependencyResolver, CommentDependencyResolver, ResolverRegistry, ExpressionResult, LISTENER_TOKEN, UIStateChangeListener, RepositoryChangeListener, BindingDataChangeListener, StateMachineChangeListener, ExpressionResultChangeListener, ViewRuleRegistry, FORM_RULE_RESOLVERS_TOKEN, BindingDataFormRuleResolver, ExpressionFormRuleResolver, StateMachineFormRuleResolver, StaticFormRuleResolver, UIStateFormRuleResolver, FormRuleResolverRegistry, FormRuleResolverService, FormRuleDependencyRegistry, FormElementRegistry, EFFECTOR_TOKEN, RepositoryEffector, UIStateEffector, ReadonlyEffector, DependencyEffector, RelativeEffector, ValidateEffector, RequiredEffector, VisibleEffector, ListenerRegistry, Listeners, EffectorRegistry, EffectorFactory, ExpressionRegistry, ExpressionEventEmitter, ExpressionManager, ExpressionResultFactory, EVENT_HANDLER_TOKEN, RepositoryAddEntityEventHandler, RepositoryRemoveEntityEventHandler, EntityValueChangedEventHandler, StateValueChangedEventHandler, RepositoryLoadEventHandler, EntityUpdateEventHandler, BindingDataAppendObjectEventHandler, BindingDataValueChangeEventHandler, BindingDataRemoveObjectEventHandler, BindingDataLoadEventHandler, BindingDataSelectionChangedEventHandler, EventHandlerRegistry, ExpressionEngineImpl, EventsEmitter, BindingPathParser, FORM_ELEMENT_FILTERS_TOKEN, BindingDataEventFormElementFilter, StateChangeEventFormElementFilter, StateMachineChangeFormElementFilter, ExpressionResultChangeEventFormElementFilter, FormElementFilterRegistry, FormElementFilterService, ViewTracker, VIEW_RULE_EFFECTOR_TOKEN, ReadonlyViewRuleEffector, RequiredViewRuleEffector, VisibleViewRuleEffector, ViewRuleEffectorRegistry, ViewRuleEngine, FrameEventBus, EventBus, Subscription, RestfulService, VARIABLE_PARSERS, FrameIdVariableParser, ɵa$5, EventParamVariableParser, DataVariableParser, UIStateVariableParser, StateMachineVariableParser, CommandVariableParser, ChangeItemService, ListDataService, FilterService, DataGridService, NavigationMiddlewareService, NavigationService, DataCheckService, DialogService, CommandService, BeActionService, FormMessageService, CardDataService, StateMachineService, ValidationService, EndEditService, PaginationService, AttachmentService, FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, BackEndMessageHandler, KeybindingService, LocalizationService, ApplicationParamService, ComponentManagerService, ExceptionHandler, FARRIS_FORM_COMPONENTS, FocusInvalidService, CommandServicesModule, FormLoadingService, FormNotifyService, FormErrorService, LanguageService, FilterConditionService, FarrisFormService, AttachmentDataService, UIStateService, BindingDataService, EntityTraversingService, EntityManipulationService, EntityAggregationService, EntityListService, EntityService, TreeDataService, SubTreeDataService, RuntimeFrameworkService, SubListDataService, RemoveDataService, SaveDataService, EditDataService, FilterConditionDataService, RemoteSummaryService, ApproveService, PrintService, FileService, NavigationEventService, MenuStateService, QuerystringService, GridMiddlewareService, SidebarService, RouterService, AuthorityService, ɵb, ɵc, BatchEditService, DiscussionGroupService, FormAttentionService, FeatureDataService, FeatureRepository, FeatureEditService, ExpressionService, PopUpService, DirtyCheckingService, FormService, ViewModelService, FormManifestService, FormExpressionManifestService, WorkFlowMessageHandler, WorkFlowMessageService, WorkFlowMessage, FormElementManifestService, ElementManifestService, RuntimeFrameworkContextService, ɵa, BindingPathService, FormControlService, FrameContextService, HideEventService, FormWizardService, CheckService, EventService, ParamService, UserSettingsService, VerifyDetailService, VerifyDetailModule, FrmCommonModule, SessionService, HttpService, LanguageService$1, CacheStorageAbstract, CacheMemoryStorage, CacheService, WindowVariableService, TabEntityService, FrmI18nSettingService, FrameworkService, FrameworkVariableService, AppService, FrmEventBus, FuncsService, LoadingService$1, CommonSharedModule, FarrisTooltipModule, AttentionService, FInputTipsDirective, GridModule, GridComponent, BrowserSupportService, SelectionService, GroupInfoService, GroupsService, ChangeNotificationService, DetailsService, EditService$1, FilterService$1, PDFService, ResponsiveService, ExcelService, ScrollSyncService, DomEventsService, ColumnResizingService, ColumnReorderService, ColumnInfoService, NavigationService$1, SortService, SharedModule, DragAndDropModule, GroupModule, BodyModule, SharedFilterModule, RowFilterModule, FilterMenuModule, ColumnMenuModule, HeaderModule, FooterModule, PagerModule, DateInputsModule, DOMService, CenturyViewService, DecadeViewService, MonthViewService, YearViewService, WeekNamesService, NavigationService$2, BusViewService, DOMService$1, HoursService, MinutesService, SecondsService, DayPeriodService, EventsModule$1, DateInputModule, CalendarCommonModule, TemplatesModule, VirtualizationModule, CalendarModule$1, DatePickerModule, MultiViewCalendarModule, CalendarsModule, TimePickerModule$1, DateRangeModule, TOUCH_ENABLED, touchEnabled, WEBAPI_PREFIX_TOKEN, CommonUtils, FarrisCommonModule, RuntimeStateService, IdService, OverLayHiddenService, DateHelperModule, DateTimeHelperService, DropDownsModule, SharedDirectivesModule, SharedModule$1, DropDownListModule, AutoCompleteModule, ComboBoxModule, MultiSelectModule$1, TOUCH_ENABLED$1, touchEnabled$1, ButtonsModule, ButtonModule, ButtonGroupModule, ListModule, SplitButtonModule, DropDownButtonModule, InputsModule, TextAreaDirective, EventsModule, NumericTextBoxModule, TextBoxModule, DraggableModule, SliderModule, SwitchModule$1, MaskedTextBoxModule, IntlModule, IntlService, CldrIntlService, ServerSideToken, LookupGridComponent, LookupModule, LookupUtils, TreeTableModule, TreetableService, TTHotkeys, FieldGroupModule, ɵa$3, FarrisTabsModule, NgbDropdownConfig, NgbTooltipConfig, TabService, TabConfig, NgbDropdownModule, NgbTooltipModule, FarrisTagModule, FarrisSidebarModule, FarrisSidebarService, UploadDialogMoudle, UploadDialogService, DownloadService, UploadService, UploadModule, FarrisSectionModule, FarrisSectionComponent, FarrisDatePickerModule, FarrisTimeSpinnerModule, DatagridComponent, GRID_SETTINGS_HTTP, DatagridModule, DatagridSmartFilterService, DatagridFacadeService, DatagridService, ɵt, ValidatorMessagerService, GRID_SETTINGS_SERVICE, NgxPaginationModule, ScrollbarModule, DatagridSmartFilterModule, SCROLLBAR_CONFIG, GRID_EDITORS, GRID_FILTER_ROW, WizardService, WizardModule, QuerySolutionModule, QUERYSOLUTION_HANDLER_TOKEN, ɵa$2, ɵb$2, QuerySolutionComponent, FarrisButtonModule, ListViewModule, TimePickerModule, AngularDraggableModule, SplitterModule, ListNavModule, TextModule, TextComponent, WFSubmiteService, WFRuntimeModule, I18nService$1, TaskService$1, UserService, MultiSelectModule, InputGroupModule, ComboServerSideToken, ComboListModule, ComboService, ComboLocaleService, FarrisHtmlEditorModule, ɵb$4, defaultModules, CloudprintService, CloudPrintModule, ɵa$1, ɵb$1, ɵc$1, ɵl, CloudPrintAttachmentService, ɵe, DatagridEditorsModule, EditorProviders, DatagridTextareaComponent, DatagridTextboxComponent, ɵa$6, ɵb$3, ɵc$2, ɵd$1, ɵe$1, ɵf$1, ɵg$1, ɵh$1, ɵi, ɵj$1, ɵk, DatagridEnumEditorComponent, DatagridFilterEditorComponent, DatagridSortEditorComponent, ViewChangeModule, ViewChangeService, ViewChangeManageService, SwitchModule, SWITCH_OPTIONS, ListFilterModule, LISTFILTER_HANDLER_TOKEN, ConvertorService$2, SolutionService$2, QuerySolutionService$1, SimpleFilterModule, FilterService$2, ConvertorService$1, SolutionService$1, AvatarModule, CalendarModule, WFFlowchartService, UiFlowchartModule, UiFlowchartService, NumberSpinnerModule, NumberSpinnerComponent, ComboLookupModule, ComboLookupComponent, ScrollspyModule, FarrisScrollSpyService, FileListModule, FileViewerService, ɵj, ɵs, ɵn, ɵu, ɵv, ɵo, ɵz, ɵd, ɵa$4, ɵy, ɵf, ɵh, ɵbe, ɵg, ɵt$1, ɵbg, ɵbh, LanguageTextboxModule, DynamicControlGroupModule, BatchEditDialogModule, BatchEditDialogService, DatagridFilterRowModule, FilterRowComponent, DatagridSettingsModule, DatagridSettingsService, FarrisFooterModule, DiscussionGroupModule, DiscussionListService, NavModule, TagsModule, EditorModule, EditorService, TINYMCE_SCRIPT_SRC, FfileuploadAdaptUnifileModule, FFileUploadAdaptUnifileConfigService, FFileUploadAdaptUnifileConfigToken, FfileuploadAdaptUnifileService, FfilepreviewAdaptUnifileService, FEHeaderFooterModule, FEPageModalModule, FEPageModalService, FeatureEditorModule, FeatureEditorService, I18nService, FEScrollCollapsibleAreaModule, FEScrollCollapsibleAreaService, ActivatedRoute, Router, RouterModule, ɵangular_packages_router_router_a, ɵEmptyOutletComponent, RouterOutlet, ChildrenOutletContexts, ROUTES, LoadingComponentNgFactory, TooltipComponentNgFactory, ModalBackdropComponentNgFactory, ModalContainerComponentNgFactory, MessagerComponentNgFactory, NotifyContainerComponentNgFactory, PopoverContainerComponentNgFactory, SingleListComponentNgFactory, PopupComponentNgFactory, ɵbNgFactory, ɵiNgFactory, ɵwNgFactory, ɵbfNgFactory, ɵcNgFactory, ɵeNgFactory, ɵbbNgFactory, ɵbcNgFactory, FileListComponentNgFactory, WfApprovalLogsComponentNgFactory, TimePickerPanelComponentNgFactory, CalendarComponentNgFactory, FarrisContextMenuComponentNgFactory, SearchPanelComponentNgFactory, SearchFieldPanelComponentNgFactory, DataTableComponentNgFactory, TreeTableComponentNgFactory, LookupLeftComponentNgFactory, LookupTabsComponentNgFactory, LookupQuickSelectPanelComponentNgFactory, LookupAdvancedLayoutComponentNgFactory, LookupFilterBarComponentNgFactory, FilterPanelComponentNgFactory, NgbTooltipWindowNgFactory, ɵaNgFactory, UIFlowchartComponentNgFactory, LanguageTextPanelComponentNgFactory, EnumEditorComponentNgFactory, FilterEditorComponentNgFactory, SortEditorComponentNgFactory, ɵlNgFactory, DatagridTextboxComponentNgFactory, DatagridTextareaComponentNgFactory, ɵaNgFactory$1, ɵbNgFactory$1, ɵcNgFactory$1, ɵdNgFactory, ɵeNgFactory$1, ɵfNgFactory, ɵgNgFactory, ɵhNgFactory, ɵiNgFactory$1, ɵjNgFactory, ɵkNgFactory, DatagridEnumEditorComponentNgFactory, DatagridSortEditorComponentNgFactory, DatagridFilterEditorComponentNgFactory, TaskExecuteComponentNgFactory, TaskAssigninfoComponentNgFactory, ProcessSelectorComponentNgFactory, AssigneeInfoComponentNgFactory, TaskCommentComponentNgFactory, CommentManageComponentNgFactory, VerifyDetailComponentNgFactory, StringFilterCellComponentNgFactory, NumericFilterCellComponentNgFactory, BooleanFilterCellComponentNgFactory, DateFilterCellComponentNgFactory, StringFilterMenuComponentNgFactory, NumericFilterMenuComponentNgFactory, DateFilterMenuComponentNgFactory, BooleanFilterMenuComponentNgFactory, FileUploadComponentNgFactory, UploadDialogComponentNgFactory, ɵbNgFactory$2, QueryConditionComponentNgFactory, OrganizationSelectorComponentNgFactory, GridOrganizationSelectorComponentNgFactory, View_QuerySolutionComponent_0, RenderType_QuerySolutionComponent, ɵcNgFactory$2, ɵeNgFactory$2, ProcessSelectorComponentNgFactory$1, WfWorkitemHandleComponentNgFactory, UserHelperComponentNgFactory, TaskAssignComponentNgFactory, TaskSignaddComponentNgFactory, TaskTransferComponentNgFactory, ɵaNgFactory$2, FilterRowComponentNgFactory, FilterTextboxComponentNgFactory, FilterCheckboxComponentNgFactory, ConditionEditorComponentNgFactory, FilterDatalistComponentNgFactory, FilterRowPanelComponentNgFactory, FilterRowEditorComponentNgFactory, FilterSelectComponentNgFactory, ɵdNgFactory$1, ɵfNgFactory$1, ɵgNgFactory$1, ɵhNgFactory$1, ɵiNgFactory$2, ɵbNgFactory$3, ɵcNgFactory$3, ɵdNgFactory$2, ɵeNgFactory$3, ɵfNgFactory$2, ɵgNgFactory$2, ɵhNgFactory$2, BatchEditDialogComponentNgFactory, ResultConfirmComponentNgFactory, DiscussionPersonnelComponentNgFactory, MultiDownloadInfoComponentNgFactory, PreviewTextboxComponentNgFactory, PreviewComboListComponentNgFactory, DatagridSettingsComponentNgFactory, SimpleColumnsComponentNgFactory, NewSchemeComponentNgFactory, SchemeListComponentNgFactory, NewHeaderFormComponentNgFactory, SetColumnsComponentNgFactory, PreviewMultiHeadersComponentNgFactory, FEPageModalComponentNgFactory, FEModalBackdropComponentNgFactory, ɵaNgFactory$3, FeatureEditorComponentNgFactory, ConvertorService, SolutionService, StateService, QueryConditionModule, BsModalService, ModalModule, LocaleService, FARRIS_LOCAL_CUSTOM_DATA, LocaleModule, View_FarrisSectionComponent_0, RenderType_FarrisSectionComponent, View_ResponseToolbarComponent_0, RenderType_ResponseToolbarComponent, View_DatagridComponent_0, RenderType_DatagridComponent, DialogService$1, FarrisDialogModule, WfTaskHandlerService, TaskService, I18nService$2, WfTaskHandlerModule, View_TextComponent_0, RenderType_TextComponent, NumberHelperService, NumberHelperModule, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent, View_NumberSpinnerComponent_0, RenderType_NumberSpinnerComponent, View_ComboLookupComponent_0, RenderType_ComboLookupComponent, RTL, LocalizationService$1, PositioningService, ComponentLoaderFactory, PaginationService$1, PaginationModule, PopoverConfig, PopoverModule, ColumnFormatService, DataColumnModule, PopupService, POPUP_CONTAINER, PopupModule, WindowContainerService, WindowService, WfApprovalLogsService, WfApprovalLogsModule, FarrisContextMenuService, FarrisContextMenuModule, ResizeService, QuerySolutionService, FilterConditionModule, ResizeBatchService, ResizeSensorModule, TaskCommentService, TaskCommentUIState, TaskCommentViewModel, I18nService$3, TaskCommentRepository, WFCommentModule, UploadServerService, FFileUploaderService, FFileUploadModule, FFileUploadAPIServiceToken, PerfectScrollbarModule, FAreaResponseModule, DataTableModule, DatalistModule, LayoutModule$1, FDropdownDirectiveTypeModule, SearchBoxModule, FilterPanelModule, TaskImplApiModule, WfSignModule, EnumEditorModule, FilterModule, SorterModule, ProgressModule, ProgressStepModule, OrganizationSelectorModule, FarrisPanelModule, TreeModule;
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
            TemplateRef = module.TemplateRef;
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
            ɵted = module.ɵted;
            NgZone = module.NgZone;
            Renderer2 = module.Renderer2;
            ɵpad = module.ɵpad;
            ɵpid = module.ɵpid;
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
            ToolbarUsabilityPipe = module.ToolbarUsabilityPipe;
            ToolbarVisibilityPipe = module.ToolbarVisibilityPipe;
            FarrisQuerySolutionEventBindDirective = module.FarrisQuerySolutionEventBindDirective;
            ElementVisibilityPipe = module.ElementVisibilityPipe;
            ElementRequiredPipe = module.ElementRequiredPipe;
            ElementReadonlyPipe = module.ElementReadonlyPipe;
            InputEndEditDirective = module.InputEndEditDirective;
            NumberSpinnerComponentRefDirective = module.NumberSpinnerComponentRefDirective;
            ComboLookupComponentRefDirective = module.ComboLookupComponentRefDirective;
            ComboLookupDataMappingDirective = module.ComboLookupDataMappingDirective;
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
            NgRepository = module.NgRepository;
            NgValidateForm = module.NgValidateForm;
            Form = module.Form;
            NgState = module.NgState;
            State = module.State;
            NgRenderState = module.NgRenderState;
            StateMachine = module.StateMachine;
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
            DialogService = module.DialogService;
            CommandService = module.CommandService;
            BeActionService = module.BeActionService;
            FormMessageService = module.FormMessageService;
            CardDataService = module.CardDataService;
            StateMachineService = module.StateMachineService;
            ValidationService = module.ValidationService;
            EndEditService = module.EndEditService;
            PaginationService = module.PaginationService;
            AttachmentService = module.AttachmentService;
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
            FormLoadingService = module.FormLoadingService;
            FormNotifyService = module.FormNotifyService;
            FormErrorService = module.FormErrorService;
            LanguageService = module.LanguageService;
            FilterConditionService = module.FilterConditionService;
            FarrisFormService = module.FarrisFormService;
            AttachmentDataService = module.AttachmentDataService;
            UIStateService = module.UIStateService;
            BindingDataService = module.BindingDataService;
            EntityTraversingService = module.EntityTraversingService;
            EntityManipulationService = module.EntityManipulationService;
            EntityAggregationService = module.EntityAggregationService;
            EntityListService = module.EntityListService;
            EntityService = module.EntityService;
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
            FileService = module.FileService;
            NavigationEventService = module.NavigationEventService;
            MenuStateService = module.MenuStateService;
            QuerystringService = module.QuerystringService;
            GridMiddlewareService = module.GridMiddlewareService;
            SidebarService = module.SidebarService;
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
            View_NumberSpinnerComponent_0 = module.View_NumberSpinnerComponent_0;
            RenderType_NumberSpinnerComponent = module.RenderType_NumberSpinnerComponent;
        }, function (module) {
            View_ComboLookupComponent_0 = module.View_ComboLookupComponent_0;
            RenderType_ComboLookupComponent = module.RenderType_ComboLookupComponent;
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
                return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheattreatmentzfrom/i18n/'), '.json' + versionSuffix);
            }
            var lang = { "zh-CHS": { "button-view": "查看", "modalcontainer_9456": "", "root-component": "", "root-layout": "", "query-scheme-section": "", "Section/query-scheme-section/mainTitle": "主标题", "Section/query-scheme-section/subTitle": "", "query-scheme-1": "默认筛选方案", "QueryScheme/query-scheme-1/filterText": "筛选", "QueryScheme/query-scheme-1/a2567ca0-c831-4bae-a5f0-fff68df7b1d7": "主键", "QueryScheme/query-scheme-1/a2567ca0-c831-4bae-a5f0-fff68df7b1d7/placeHolder": "", "QueryScheme/query-scheme-1/aeb8d2ba-8a94-4bf1-9aea-2d2c9b2cb726": "版本", "QueryScheme/query-scheme-1/aeb8d2ba-8a94-4bf1-9aea-2d2c9b2cb726/placeHolder": "", "QueryScheme/query-scheme-1/10e3eb94-db78-4aed-8d2d-2c7cfc995b57": "热处理典卡号", "QueryScheme/query-scheme-1/10e3eb94-db78-4aed-8d2d-2c7cfc995b57/placeHolder": "", "QueryScheme/query-scheme-1/30f6236c-eedf-4684-afa5-2e0b36ae5872": "页数", "QueryScheme/query-scheme-1/30f6236c-eedf-4684-afa5-2e0b36ae5872/placeHolder": "", "QueryScheme/query-scheme-1/d04b14ec-17d5-4661-9005-6da2fd30fea2": "材质", "QueryScheme/query-scheme-1/d04b14ec-17d5-4661-9005-6da2fd30fea2/placeHolder": "", "QueryScheme/query-scheme-1/e1e18960-37e1-4e1a-9548-63092873002b": "保温温度", "QueryScheme/query-scheme-1/e1e18960-37e1-4e1a-9548-63092873002b/placeHolder": "", "QueryScheme/query-scheme-1/3d0bbc27-f733-459b-bd36-c7de68a9ab15": "上限温度", "QueryScheme/query-scheme-1/3d0bbc27-f733-459b-bd36-c7de68a9ab15/placeHolder": "", "QueryScheme/query-scheme-1/4d41dbb3-6dfe-48d9-843f-1dcf9da9162d": "下限温度", "QueryScheme/query-scheme-1/4d41dbb3-6dfe-48d9-843f-1dcf9da9162d/placeHolder": "", "QueryScheme/query-scheme-1/8f066ec1-b02e-4336-83c1-c161112a23b4": "允许增加时间", "QueryScheme/query-scheme-1/8f066ec1-b02e-4336-83c1-c161112a23b4/placeHolder": "", "QueryScheme/query-scheme-1/d2838fb7-5905-4db2-ab05-5e0065eaa552": "备用字段1", "QueryScheme/query-scheme-1/d2838fb7-5905-4db2-ab05-5e0065eaa552/placeHolder": "", "QueryScheme/query-scheme-1/0faf9783-04fd-4c6b-bf79-58b4b9526185": "备用字段2", "QueryScheme/query-scheme-1/0faf9783-04fd-4c6b-bf79-58b4b9526185/placeHolder": "", "QueryScheme/query-scheme-1/842e17c0-badb-4bd9-b7d1-c3664a152e9e": "备用字段3", "QueryScheme/query-scheme-1/842e17c0-badb-4bd9-b7d1-c3664a152e9e/placeHolder": "", "QueryScheme/query-scheme-1/c6ab09a9-68b6-4d54-9f27-35567e917edf": "备用字段4", "QueryScheme/query-scheme-1/c6ab09a9-68b6-4d54-9f27-35567e917edf/placeHolder": "", "QueryScheme/query-scheme-1/8adbb3b2-c8da-4319-933c-10d353bb8493": "备用字段5", "QueryScheme/query-scheme-1/8adbb3b2-c8da-4319-933c-10d353bb8493/placeHolder": "", "QueryScheme/query-scheme-1/6b4a97fd-da30-496a-a955-4a31ae865960": "备用字段6", "QueryScheme/query-scheme-1/6b4a97fd-da30-496a-a955-4a31ae865960/placeHolder": "", "QueryScheme/query-scheme-1/e6eac122-e16b-490b-9e08-14f04cb9cc01": "备用字段7", "QueryScheme/query-scheme-1/e6eac122-e16b-490b-9e08-14f04cb9cc01/placeHolder": "", "QueryScheme/query-scheme-1/83c31f02-3287-4842-b236-de869ef80681": "备用字段8", "QueryScheme/query-scheme-1/83c31f02-3287-4842-b236-de869ef80681/placeHolder": "", "QueryScheme/query-scheme-1/d776b1d0-5d6d-436d-ac92-43edef4d9a26": "备用字段9", "QueryScheme/query-scheme-1/d776b1d0-5d6d-436d-ac92-43edef4d9a26/placeHolder": "", "QueryScheme/query-scheme-1/06f4559e-b421-45c9-9631-5a2eeb77f3ab": "备用字段10", "QueryScheme/query-scheme-1/06f4559e-b421-45c9-9631-5a2eeb77f3ab/placeHolder": "", "QueryScheme/query-scheme-1/24bbcdb8-cbd0-415b-b9b5-2dd85c02e3d8": "创建人", "QueryScheme/query-scheme-1/24bbcdb8-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder": "", "QueryScheme/query-scheme-1/24bbcdb8-1961-459e-8e08-c613ea144d1c": "创建时间", "QueryScheme/query-scheme-1/24bbcdb8-1961-459e-8e08-c613ea144d1c/placeHolder": "", "QueryScheme/query-scheme-1/24bbcdb8-db7d-4441-a911-2d11ca7e8a44": "最后修改人", "QueryScheme/query-scheme-1/24bbcdb8-db7d-4441-a911-2d11ca7e8a44/placeHolder": "", "QueryScheme/query-scheme-1/24bbcdb8-495b-4f29-a8fa-30644dd72fe6": "最后修改时间", "QueryScheme/query-scheme-1/24bbcdb8-495b-4f29-a8fa-30644dd72fe6/placeHolder": "", "QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7": "数据状态(0:有效，1:无效)", "QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7/placeHolder": "", "QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7/control/enumValues/true": "true", "QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7/control/enumValues/false": "false", "QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4": "状态", "QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/placeHolder": "", "QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/control/enumValues/true": "停用", "QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/control/enumValues/false": "启用", "QueryScheme/query-scheme-1/28bc5c73-5ae7-4b8b-9078-6727bd2db7b3": "所属工厂", "QueryScheme/query-scheme-1/28bc5c73-5ae7-4b8b-9078-6727bd2db7b3/placeHolder": "", "QueryScheme/query-scheme-1/c2abfc0a-34ab-4ff2-a835-4452730fba82": "冷却方式", "QueryScheme/query-scheme-1/c2abfc0a-34ab-4ff2-a835-4452730fba82/placeHolder": "", "page-header": "", "header-nav": "", "header-title-container": "", "page-header-title": "", "title": "热处理典卡表单", "page-header-toolbar": "", "button-add": "新增", "button-edit": "编辑", "button-delete": "删除", "page-main": "", "data-grid-component-ref": "", "modalcontainer_0549": "", "data-grid-component": "", "data-grid-section": "", "Section/data-grid-section/mainTitle": "", "Section/data-grid-section/subTitle": "", "dataGrid": "", "DataGrid/dataGrid/lineNumberTitle": "", "DataGrid/dataGrid/OperateEditButton": "编辑", "DataGrid/dataGrid/OperateDeleteButton": "删除", "DataGrid/dataGrid/OperateColumn": "操作", "momHeatNumber_10e3eb94_jh20": "热处理典卡号", "momWorkshop_MomWorkshop_MomFactoryName_722b7c94_px8j": "工厂名称", "momPage_30f6236c_xya7": "页数", "momMaterial_d04b14ec_9dqh": "材质", "momInStoveTemp_53f9997a_gjhn": "入炉温度", "momInterrogSpeed_04b76c59_8h77": "升温速度", "momHeatPreservation_e1e18960_oecc": "保温温度", "momHoldingTime_5e3202f1_wj4b": "保温时间", "momCoolingRate_6f579b70_6zrt": "降温速度", "momCoolingType_c2abfc0a_jd9e": "冷却方式", "momOutStoveTemp_d60ee12d_kv03": "出炉温度", "momUpperLimit_3d0bbc27_8njn": "上限温度", "momLowerLimit_4d41dbb3_vfoz": "下限温度", "momAddTime_8f066ec1_hwj8": "允许增加时间", "momState_68098d8f_ij7w": "状态", "GridField/momState_68098d8f_ij7w/formatter/trueText": "停用", "GridField/momState_68098d8f_ij7w/formatter/falseText": "启用", "momNotes_b6b04d67_rzxw": "备注", "momCreateEdit_LastChangedBy_24bbcdb8_5jf1": "最后修改人", "momCreateEdit_LastChangedOn_24bbcdb8_ea53": "最后修改时间", "mompdfFile_FileName_78ef666a_uas0": "附件名称", "modalcontainer_0549_dgyjyheattreatmenttfrom_button-add": "新增", "modalcontainer_0549_dgyjyheattreatmenttfrom_button-edit": "编辑", "modalcontainer_0549_dgyjyheattreatmenttfrom_momNumberPage_97dc32bb_c7dt": "典卡号和页数", "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momNumberPage_97dc32bb_c7dt/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momHeatPreservation_0797d3ec_y2dg/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momLowerLimit_c2298afb_ie24/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momUpperLimit_85003dff_5w40/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_momNotes_1a936b51_c6p9": "备注", "modalcontainer_0549_dgyjyheattreatmenttfrom_MultiTextBox/momNotes_1a936b51_c6p9/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_toolBarItem-yy3b": "预览2", "modalcontainer_0549_dgyjyheattreatmenttfrom_root-component": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_root-layout": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_page-header": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_header-nav": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_header-title-container": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_page-header-title": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_title": "热处理典卡维护", "modalcontainer_0549_dgyjyheattreatmenttfrom_page-header-toolbar": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_toolBarItem-e8nf": "文件上传", "modalcontainer_0549_dgyjyheattreatmenttfrom_toolBarItem-tipm": "文件预览", "modalcontainer_0549_dgyjyheattreatmenttfrom_button-save": "保存", "modalcontainer_0549_dgyjyheattreatmenttfrom_button-cancel": "取消", "modalcontainer_0549_dgyjyheattreatmenttfrom_main-container": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_like-card-container": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_basic-form-component-ref": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_basic-form-component": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_basic-form-section": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_Section/basic-form-section/mainTitle": "基本信息", "modalcontainer_0549_dgyjyheattreatmenttfrom_Section/basic-form-section/subTitle": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_basic-form-layout": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_momHeatNumber_0ce9dbb5_sy0i": "热处理典卡号", "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momHeatNumber_0ce9dbb5_sy0i/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_momPage_11be0055_7p0u": "页数", "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momPage_11be0055_7p0u/placeHolder": "XXX/XXX", "modalcontainer_0549_dgyjyheattreatmenttfrom_momMaterial_b1fe3831_n4yj": "材质", "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momMaterial_b1fe3831_n4yj/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_momHeatPreservation_0797d3ec_y2dg": "保温温度", "modalcontainer_0549_dgyjyheattreatmenttfrom_NumberSpinner/momHeatPreservation_0797d3ec_y2dg/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_momLowerLimit_c2298afb_ie24": "下限温度", "modalcontainer_0549_dgyjyheattreatmenttfrom_NumberSpinner/momLowerLimit_c2298afb_ie24/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_momUpperLimit_85003dff_5w40": "上限温度", "modalcontainer_0549_dgyjyheattreatmenttfrom_NumberSpinner/momUpperLimit_85003dff_5w40/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_momAddTime_e9216e7c_2szl": "允许增加时间", "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momAddTime_e9216e7c_2szl/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn": "工厂名称", "modalcontainer_0549_dgyjyheattreatmenttfrom_LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn/dialogTitle": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_momInStoveTemp_38e2c512_p5j3": "入炉温度", "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momInStoveTemp_38e2c512_p5j3/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_momInterrogSpeed_9cd741b8_g85v": "升温速度", "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momInterrogSpeed_9cd741b8_g85v/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_momHoldingTime_22c11620_9ztb": "保温时间", "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momHoldingTime_22c11620_9ztb/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_momCoolingRate_e99389d8_afja": "降温速度", "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momCoolingRate_e99389d8_afja/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_momCoolingType_6ccbad9a_22sk": "冷却方式", "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momCoolingType_6ccbad9a_22sk/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_momOutStoveTemp_4bf3905f_76in": "出炉温度", "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momOutStoveTemp_4bf3905f_76in/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_momNotes_1a936b51_379v": "备注", "modalcontainer_0549_dgyjyheattreatmenttfrom_MultiTextBox/momNotes_1a936b51_379v/placeHolder": "", "modalcontainer_0549_dgyjyheattreatmenttfrom_mompdfFile_FileName_9ea9650f_3qrl": "附件名称", "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/mompdfFile_FileName_9ea9650f_3qrl/placeHolder": "" } };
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
                                var versionKey_1 = "dgyjyheattreatmentzfrom/" + langCode + ".json";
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
                RootViewmodel.prototype.rootviewmodelopenDialog1 = function (commandParam) { return; };
                RootViewmodel.prototype.rootviewmodelopenDialog2 = function (commandParam) { return; };
                RootViewmodel.prototype.rootviewmodelRemoveRows1 = function (commandParam) { return; };
                RootViewmodel.prototype.rootviewmodelselectOpenTk1 = function (commandParam) { return; };
                RootViewmodel.prototype.rootviewmodelstopdata1 = function (commandParam) { return; };
                RootViewmodel.prototype.rootviewmodelopendata1 = function (commandParam) { return; };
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
                        name: 'rootviewmodelopenDialog1',
                        params: {
                            config: '{"title":"新增热处理典卡","cancelChanges":true,"height":"800","width":"1200"}',
                            modalId: 'modalcontainer_0549',
                            params: '{"action":"LoadAndAdd1"}'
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
                            config: '{"title":"修改典卡号","cancelChanges":true,"height":"800","width":"1200"}',
                            modalId: 'modalcontainer_0549',
                            params: '{"action":"LoadAndEdit1","id":"{UISTATE~/data-grid-component/ids}"}'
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
                        name: 'rootviewmodelstopdata1',
                        params: {}
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "rootviewmodelstopdata1", null);
                __decorate([
                    NgCommand({
                        name: 'rootviewmodelopendata1',
                        params: {}
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], RootViewmodel.prototype, "rootviewmodelopendata1", null);
                RootViewmodel = __decorate([
                    Injectable()
                ], RootViewmodel);
                return RootViewmodel;
            }(ViewModel));

            var AdministrativeInfo24bbEntity = /** @class */ (function (_super) {
                __extends(AdministrativeInfo24bbEntity, _super);
                function AdministrativeInfo24bbEntity() {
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
                ], AdministrativeInfo24bbEntity.prototype, "createdBy", void 0);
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
                ], AdministrativeInfo24bbEntity.prototype, "createdOn", void 0);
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
                ], AdministrativeInfo24bbEntity.prototype, "lastChangedBy", void 0);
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
                ], AdministrativeInfo24bbEntity.prototype, "lastChangedOn", void 0);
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
                ], AdministrativeInfo24bbEntity.prototype, "createdById", void 0);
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
                ], AdministrativeInfo24bbEntity.prototype, "lastChangedById", void 0);
                AdministrativeInfo24bbEntity = __decorate([
                    NgEntity({
                        originalCode: "MomCreateEdit",
                        nodeCode: "momCreateEdit"
                    })
                ], AdministrativeInfo24bbEntity);
                return AdministrativeInfo24bbEntity;
            }(Entity));

            var GCJMSYMGCGL28bcEntity = /** @class */ (function (_super) {
                __extends(GCJMSYMGCGL28bcEntity, _super);
                function GCJMSYMGCGL28bcEntity() {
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
                ], GCJMSYMGCGL28bcEntity.prototype, "momWorkshop", void 0);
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
                ], GCJMSYMGCGL28bcEntity.prototype, "momWorkshop_ID", void 0);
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
                ], GCJMSYMGCGL28bcEntity.prototype, "momWorkshop_MomFactoryName", void 0);
                GCJMSYMGCGL28bcEntity = __decorate([
                    NgEntity({
                        originalCode: "MomWorkshop",
                        nodeCode: "momWorkshop"
                    })
                ], GCJMSYMGCGL28bcEntity);
                return GCJMSYMGCGL28bcEntity;
            }(Entity));

            var AttachmentInfo78efEntity = /** @class */ (function (_super) {
                __extends(AttachmentInfo78efEntity, _super);
                function AttachmentInfo78efEntity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'AttachmentId',
                        dataField: 'attachmentId',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MompdfFile.AttachmentId',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], AttachmentInfo78efEntity.prototype, "attachmentId", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'FileName',
                        dataField: 'fileName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MompdfFile.FileName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [512],
                                message: '最大长度为512',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], AttachmentInfo78efEntity.prototype, "fileName", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'FileSize',
                        dataField: 'fileSize',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MompdfFile.FileSize',
                    }),
                    __metadata("design:type", Object)
                ], AttachmentInfo78efEntity.prototype, "fileSize", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'FileCreateTime',
                        dataField: 'fileCreateTime',
                        originalDataFieldType: 'DateTime',
                        initValue: '0001-01-01T00:00:00',
                        path: 'MompdfFile.FileCreateTime',
                        enableTimeZone: true,
                    }),
                    __metadata("design:type", String)
                ], AttachmentInfo78efEntity.prototype, "fileCreateTime", void 0);
                AttachmentInfo78efEntity = __decorate([
                    NgEntity({
                        originalCode: "MompdfFile",
                        nodeCode: "mompdfFile"
                    })
                ], AttachmentInfo78efEntity);
                return AttachmentInfo78efEntity;
            }(Entity));

            var DgYjyheatTreatmentEntity = /** @class */ (function (_super) {
                __extends(DgYjyheatTreatmentEntity, _super);
                function DgYjyheatTreatmentEntity() {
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
                ], DgYjyheatTreatmentEntity.prototype, "id", void 0);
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
                ], DgYjyheatTreatmentEntity.prototype, "version", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomHeatNumber',
                        dataField: 'momHeatNumber',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomHeatNumber',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjyheatTreatmentEntity.prototype, "momHeatNumber", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomPage',
                        dataField: 'momPage',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomPage',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjyheatTreatmentEntity.prototype, "momPage", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomMaterial',
                        dataField: 'momMaterial',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomMaterial',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjyheatTreatmentEntity.prototype, "momMaterial", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomHeatPreservation',
                        dataField: 'momHeatPreservation',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomHeatPreservation',
                    }),
                    __metadata("design:type", Object)
                ], DgYjyheatTreatmentEntity.prototype, "momHeatPreservation", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomUpperLimit',
                        dataField: 'momUpperLimit',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomUpperLimit',
                    }),
                    __metadata("design:type", Object)
                ], DgYjyheatTreatmentEntity.prototype, "momUpperLimit", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomLowerLimit',
                        dataField: 'momLowerLimit',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomLowerLimit',
                    }),
                    __metadata("design:type", Object)
                ], DgYjyheatTreatmentEntity.prototype, "momLowerLimit", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomNotes',
                        dataField: 'momNotes',
                        originalDataFieldType: 'Text',
                        initValue: '',
                        path: 'MomNotes',
                    }),
                    __metadata("design:type", Object)
                ], DgYjyheatTreatmentEntity.prototype, "momNotes", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomAddTime',
                        dataField: 'momAddTime',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomAddTime',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjyheatTreatmentEntity.prototype, "momAddTime", void 0);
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
                ], DgYjyheatTreatmentEntity.prototype, "momBy1", void 0);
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
                ], DgYjyheatTreatmentEntity.prototype, "momBy2", void 0);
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
                ], DgYjyheatTreatmentEntity.prototype, "momBy3", void 0);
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
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjyheatTreatmentEntity.prototype, "momBy4", void 0);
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
                ], DgYjyheatTreatmentEntity.prototype, "momBy5", void 0);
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
                ], DgYjyheatTreatmentEntity.prototype, "momBy6", void 0);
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
                ], DgYjyheatTreatmentEntity.prototype, "momBy7", void 0);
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
                ], DgYjyheatTreatmentEntity.prototype, "momBy8", void 0);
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
                ], DgYjyheatTreatmentEntity.prototype, "momBy9", void 0);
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
                ], DgYjyheatTreatmentEntity.prototype, "momBy10", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDataState',
                        dataField: 'momDataState',
                        originalDataFieldType: 'Boolean',
                        initValue: false,
                        path: 'MomDataState',
                    }),
                    __metadata("design:type", Object)
                ], DgYjyheatTreatmentEntity.prototype, "momDataState", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomState',
                        dataField: 'momState',
                        originalDataFieldType: 'Boolean',
                        initValue: false,
                        path: 'MomState',
                    }),
                    __metadata("design:type", Object)
                ], DgYjyheatTreatmentEntity.prototype, "momState", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomNumberPage',
                        dataField: 'momNumberPage',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomNumberPage',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjyheatTreatmentEntity.prototype, "momNumberPage", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomInStoveTemp',
                        dataField: 'momInStoveTemp',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInStoveTemp',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [360],
                                message: '最大长度为360',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjyheatTreatmentEntity.prototype, "momInStoveTemp", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomInterrogSpeed',
                        dataField: 'momInterrogSpeed',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInterrogSpeed',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [360],
                                message: '最大长度为360',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjyheatTreatmentEntity.prototype, "momInterrogSpeed", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomHoldingTime',
                        dataField: 'momHoldingTime',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomHoldingTime',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [360],
                                message: '最大长度为360',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjyheatTreatmentEntity.prototype, "momHoldingTime", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomCoolingRate',
                        dataField: 'momCoolingRate',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomCoolingRate',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [360],
                                message: '最大长度为360',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjyheatTreatmentEntity.prototype, "momCoolingRate", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomCoolingType',
                        dataField: 'momCoolingType',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomCoolingType',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [360],
                                message: '最大长度为360',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjyheatTreatmentEntity.prototype, "momCoolingType", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomOutStoveTemp',
                        dataField: 'momOutStoveTemp',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomOutStoveTemp',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [360],
                                message: '最大长度为360',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], DgYjyheatTreatmentEntity.prototype, "momOutStoveTemp", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momCreateEdit',
                        originalDataField: 'MomCreateEdit',
                        type: AdministrativeInfo24bbEntity
                    }),
                    __metadata("design:type", AdministrativeInfo24bbEntity)
                ], DgYjyheatTreatmentEntity.prototype, "momCreateEdit", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momWorkshop',
                        originalDataField: 'MomWorkshop',
                        type: GCJMSYMGCGL28bcEntity
                    }),
                    __metadata("design:type", GCJMSYMGCGL28bcEntity)
                ], DgYjyheatTreatmentEntity.prototype, "momWorkshop", void 0);
                __decorate([
                    NgObject({
                        dataField: 'mompdfFile',
                        originalDataField: 'MompdfFile',
                        type: AttachmentInfo78efEntity
                    }),
                    __metadata("design:type", AttachmentInfo78efEntity)
                ], DgYjyheatTreatmentEntity.prototype, "mompdfFile", void 0);
                DgYjyheatTreatmentEntity = __decorate([
                    NgEntity({
                        originalCode: "DgYjyheatTreatment",
                        nodeCode: "dgYjyheatTreatments",
                        allowEmpty: true
                    })
                ], DgYjyheatTreatmentEntity);
                return DgYjyheatTreatmentEntity;
            }(Entity));

            var DgYjyheatTreatmentProxy = /** @class */ (function (_super) {
                __extends(DgYjyheatTreatmentProxy, _super);
                function DgYjyheatTreatmentProxy(httpClient, uriService) {
                    var _this = _super.call(this, httpClient, uriService) || this;
                    _this.apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgyjyheattreatmentzfrom_frm';
                    _this.baseUri = uriService.extendUri(_this.apiUrl);
                    return _this;
                }
                DgYjyheatTreatmentProxy.prototype.EnableAndStop = function (id, datastate) {
                    var uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/enableandstop', {});
                    var url = uri.toString();
                    var method = 'PUT';
                    var options = {
                        params: {},
                        headers: {},
                        body: {
                            requestInfo: null,
                            id: id,
                            datastate: datastate,
                        }
                    };
                    return this.invoke(url, method, options);
                };
                DgYjyheatTreatmentProxy.prototype.BatchUploadAttachment = function (batchUploadInfo) {
                    var uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/batchuploadattachment', {});
                    var url = uri.toString();
                    var method = 'PUT';
                    var options = {
                        params: {},
                        headers: {},
                        body: {
                            requestInfo: null,
                            batchUploadInfo: batchUploadInfo,
                        }
                    };
                    return this.invoke(url, method, options);
                };
                DgYjyheatTreatmentProxy.prototype.UpdateAttachment = function (updateAttachInfo) {
                    var uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/updateattachment', {});
                    var url = uri.toString();
                    var method = 'PUT';
                    var options = {
                        params: {},
                        headers: {},
                        body: {
                            requestInfo: null,
                            updateAttachInfo: updateAttachInfo,
                        }
                    };
                    return this.invoke(url, method, options);
                };
                DgYjyheatTreatmentProxy = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [HttpClient,
                        UriService])
                ], DgYjyheatTreatmentProxy);
                return DgYjyheatTreatmentProxy;
            }(BefProxy));

            var DgYjyheatTreatmentRepository = /** @class */ (function (_super) {
                __extends(DgYjyheatTreatmentRepository, _super);
                function DgYjyheatTreatmentRepository(injector) {
                    var _this = _super.call(this, injector) || this;
                    _this.name = 'DgYjyheatTreatmentRepository';
                    _this.paginationInfo = {
                        DgYjyheatTreatmentEntity: {
                            pageSize: 20,
                        }
                    };
                    _this.proxy = injector.get(DgYjyheatTreatmentProxy, null);
                    return _this;
                }
                DgYjyheatTreatmentRepository = __decorate([
                    Injectable(),
                    NgRepository({
                        apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgyjyheattreatmentzfrom_frm',
                        entityType: DgYjyheatTreatmentEntity
                    }),
                    __metadata("design:paramtypes", [Injector])
                ], DgYjyheatTreatmentRepository);
                return DgYjyheatTreatmentRepository;
            }(BefRepository));

            var RootViewmodelForm = /** @class */ (function (_super) {
                __extends(RootViewmodelForm, _super);
                function RootViewmodelForm() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                RootViewmodelForm = __decorate([
                    Injectable(),
                    NgValidateForm({
                        formGroupName: '热处理典卡维护',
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
                    return _super !== null && _super.apply(this, arguments) || this;
                }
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

            var DgYjyheatTreatmentZFromFrmControllerService = /** @class */ (function () {
                function DgYjyheatTreatmentZFromFrmControllerService(commandService, frameContext, beActionService, messageService) {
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
                DgYjyheatTreatmentZFromFrmControllerService.prototype.selectOpenTk = function (id, method) {
                    if (id.length !== 1) {
                        return this.messageService.info("请选择一条数据!");
                    }
                    else {
                        this.commandService.execute(method);
                    }
                };
                /**
                 * 停用 *
                 * @remarks
                 * @returns
                 */
                DgYjyheatTreatmentZFromFrmControllerService.prototype.stopdata = function () {
                    var _this = this;
                    var rowData = this['context'].eventParam.rowData; //获取整行数据
                    console.log('停用', rowData);
                    var repository = this.frameContext.repository;
                    var requestInfo = repository.restService.buildRequestInfo();
                    var actionUri = 'enableandstop';
                    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
                    var body = {
                        id: rowData.id,
                        datastate: '1',
                        requestInfo: requestInfo
                    };
                    var action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
                    return action$.pipe(tap(function (responseInfo) {
                        _this.commandService.execute("datagridcomponentviewmodelLoad1");
                    }));
                };
                /**
                 * 启用
                 * @remarks
                 * @returns
                 */
                DgYjyheatTreatmentZFromFrmControllerService.prototype.opendata = function () {
                    var _this = this;
                    var rowData = this['context'].eventParam.rowData; //获取整行数据
                    console.log('启用', rowData);
                    var repository = this.frameContext.repository;
                    var requestInfo = repository.restService.buildRequestInfo();
                    var actionUri = 'enableandstop';
                    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
                    var body = {
                        id: rowData.id,
                        datastate: '0',
                        requestInfo: requestInfo
                    };
                    var action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
                    return action$.pipe(tap(function (responseInfo) {
                        _this.commandService.execute("datagridcomponentviewmodelLoad1");
                    }));
                };
                DgYjyheatTreatmentZFromFrmControllerService = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [CommandService,
                        FrameContext,
                        BeActionService,
                        FormMessageService])
                ], DgYjyheatTreatmentZFromFrmControllerService);
                return DgYjyheatTreatmentZFromFrmControllerService;
            }());

            var rootviewmodelselectOpenTk1Handler = /** @class */ (function (_super) {
                __extends(rootviewmodelselectOpenTk1Handler, _super);
                function rootviewmodelselectOpenTk1Handler(_DgYjyheatTreatmentZFromFrmControllerService1) {
                    var _this = _super.call(this) || this;
                    _this._DgYjyheatTreatmentZFromFrmControllerService1 = _DgYjyheatTreatmentZFromFrmControllerService1;
                    return _this;
                }
                rootviewmodelselectOpenTk1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('selectOpenTk', function (context) {
                        var args = [
                            '{COMMAND~/params/id}',
                            '{COMMAND~/params/method}'
                        ];
                        return _this.invoke(_this._DgYjyheatTreatmentZFromFrmControllerService1, 'selectOpenTk', args, context);
                    });
                };
                rootviewmodelselectOpenTk1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelselectOpenTk1'
                    }),
                    __metadata("design:paramtypes", [DgYjyheatTreatmentZFromFrmControllerService])
                ], rootviewmodelselectOpenTk1Handler);
                return rootviewmodelselectOpenTk1Handler;
            }(CommandHandler));

            var rootviewmodelstopdata1Handler = /** @class */ (function (_super) {
                __extends(rootviewmodelstopdata1Handler, _super);
                function rootviewmodelstopdata1Handler(_DgYjyheatTreatmentZFromFrmControllerService1) {
                    var _this = _super.call(this) || this;
                    _this._DgYjyheatTreatmentZFromFrmControllerService1 = _DgYjyheatTreatmentZFromFrmControllerService1;
                    return _this;
                }
                rootviewmodelstopdata1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('stopdata', function (context) {
                        var args = [];
                        return _this.invoke(_this._DgYjyheatTreatmentZFromFrmControllerService1, 'stopdata', args, context);
                    });
                };
                rootviewmodelstopdata1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelstopdata1'
                    }),
                    __metadata("design:paramtypes", [DgYjyheatTreatmentZFromFrmControllerService])
                ], rootviewmodelstopdata1Handler);
                return rootviewmodelstopdata1Handler;
            }(CommandHandler));

            var rootviewmodelopendata1Handler = /** @class */ (function (_super) {
                __extends(rootviewmodelopendata1Handler, _super);
                function rootviewmodelopendata1Handler(_DgYjyheatTreatmentZFromFrmControllerService1) {
                    var _this = _super.call(this) || this;
                    _this._DgYjyheatTreatmentZFromFrmControllerService1 = _DgYjyheatTreatmentZFromFrmControllerService1;
                    return _this;
                }
                rootviewmodelopendata1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('opendata', function (context) {
                        var args = [];
                        return _this.invoke(_this._DgYjyheatTreatmentZFromFrmControllerService1, 'opendata', args, context);
                    });
                };
                rootviewmodelopendata1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelopendata1'
                    }),
                    __metadata("design:paramtypes", [DgYjyheatTreatmentZFromFrmControllerService])
                ], rootviewmodelopendata1Handler);
                return rootviewmodelopendata1Handler;
            }(CommandHandler));

            var Modalcontainer0549dgyjyheattreatmenttfromEventDeclaration = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromEventDeclaration, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromEventDeclaration() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                /* 保存 */
                Modalcontainer0549dgyjyheattreatmenttfromEventDeclaration.prototype.save = function () { };
                __decorate([
                    NgDeclaration({
                        name: 'save',
                        token: 'DgYjyheatTreatmentZFrom-DgYjyheatTreatmentTFrom-456442945',
                        params: {}
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", []),
                    __metadata("design:returntype", void 0)
                ], Modalcontainer0549dgyjyheattreatmenttfromEventDeclaration.prototype, "save", null);
                Modalcontainer0549dgyjyheattreatmenttfromEventDeclaration = __decorate([
                    Injectable()
                ], Modalcontainer0549dgyjyheattreatmenttfromEventDeclaration);
                return Modalcontainer0549dgyjyheattreatmenttfromEventDeclaration;
            }(Declaration));

            var ɵ0$2 = { type: 'string' }, ɵ1$2 = { type: 'string' }, ɵ2$1 = { type: 'string' }, ɵ3$1 = { type: 'string' }, ɵ4 = { type: 'string' };
            var Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel() {
                    var _this = _super !== null && _super.apply(this, arguments) || this;
                    _this.bindingPath = '/';
                    _this.dom = {};
                    _this.childViewModels = {
                        'Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodel': 'basicFormViewmodel'
                    };
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.Load1 = function (commandParam) { return; };
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.LoadAndAdd1 = function (commandParam) { return; };
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.LoadAndView1 = function (commandParam) { return; };
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.LoadAndEdit1 = function (commandParam) { return; };
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.Add1 = function (commandParam) { return; };
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.Edit1 = function (commandParam) { return; };
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.Save1 = function (commandParam) { return; };
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.Cancel1 = function (commandParam) { return; };
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.ChangeItem1 = function (commandParam) { return; };
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.ChangeItem2 = function (commandParam) { return; };
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.rootviewmodelSaveAndClose1 = function (commandParam) { return; };
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.rootviewmodelSaveAndClose2 = function (commandParam) { return; };
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.toolBarItemClick = function (commandParam) { return; };
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.rootviewmodelClose2 = function (commandParam) { return; };
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.rootUploadAndUpdateRow1 = function (commandParam) { return; };
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype.rootPreviewByAttachmentInfoFieldPath1 = function (commandParam) { return; };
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
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "Load1", null);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "LoadAndAdd1", null);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "LoadAndView1", null);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "LoadAndEdit1", null);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "Add1", null);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "Edit1", null);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "Save1", null);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "Cancel1", null);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "ChangeItem1", null);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "ChangeItem2", null);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "rootviewmodelSaveAndClose1", null);
                __decorate([
                    NgCommand({
                        name: 'rootviewmodelSaveAndClose2',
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
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "rootviewmodelSaveAndClose2", null);
                __decorate([
                    NgCommand({
                        name: 'toolBarItemClick',
                        params: {}
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "toolBarItemClick", null);
                __decorate([
                    NgCommand({
                        name: 'rootviewmodelClose2',
                        params: {}
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "rootviewmodelClose2", null);
                __decorate([
                    NgCommand({
                        name: 'rootUploadAndUpdateRow1',
                        params: {
                            attachmentInfoFieldPath: '{DATA~/#{root-component}/mompdfFile}',
                            rootDirId: 'default-root',
                            subDirName: '',
                            fileType: '',
                            id: '{DATA~/#{root-component}/id}'
                        },
                        paramDescriptions: {
                            attachmentInfoFieldPath: { type: 'string' },
                            rootDirId: { type: 'string' },
                            subDirName: { type: 'string' },
                            fileType: { type: 'string' },
                            id: ɵ4
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "rootUploadAndUpdateRow1", null);
                __decorate([
                    NgCommand({
                        name: 'rootPreviewByAttachmentInfoFieldPath1',
                        params: {
                            attachmentInfoFieldPath: '/mompdfFile',
                            rootDirId: 'default-root',
                            ids: '{DATA~/#{root-component}/id}'
                        },
                        paramDescriptions: {
                            attachmentInfoFieldPath: { type: 'string' },
                            rootDirId: { type: 'string' },
                            ids: { type: '' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel.prototype, "rootPreviewByAttachmentInfoFieldPath1", null);
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel = __decorate([
                    Injectable()
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel);
                return Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel;
            }(ViewModel));

            var Modalcontainer0549dgyjyheattreatmenttfromAdministrativeInfoD138Entity = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromAdministrativeInfoD138Entity, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromAdministrativeInfoD138Entity() {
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
                ], Modalcontainer0549dgyjyheattreatmenttfromAdministrativeInfoD138Entity.prototype, "createdBy", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromAdministrativeInfoD138Entity.prototype, "createdOn", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromAdministrativeInfoD138Entity.prototype, "lastChangedBy", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromAdministrativeInfoD138Entity.prototype, "lastChangedOn", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromAdministrativeInfoD138Entity.prototype, "createdById", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromAdministrativeInfoD138Entity.prototype, "lastChangedById", void 0);
                Modalcontainer0549dgyjyheattreatmenttfromAdministrativeInfoD138Entity = __decorate([
                    NgEntity({
                        originalCode: "MomCreateEdit",
                        nodeCode: "momCreateEdit"
                    })
                ], Modalcontainer0549dgyjyheattreatmenttfromAdministrativeInfoD138Entity);
                return Modalcontainer0549dgyjyheattreatmenttfromAdministrativeInfoD138Entity;
            }(Entity));

            var Modalcontainer0549dgyjyheattreatmenttfromGCJMSYMGCGL28bcEntity = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromGCJMSYMGCGL28bcEntity, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromGCJMSYMGCGL28bcEntity() {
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
                ], Modalcontainer0549dgyjyheattreatmenttfromGCJMSYMGCGL28bcEntity.prototype, "momWorkshop", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromGCJMSYMGCGL28bcEntity.prototype, "momWorkshop_ID", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromGCJMSYMGCGL28bcEntity.prototype, "momWorkshop_MomFactoryName", void 0);
                Modalcontainer0549dgyjyheattreatmenttfromGCJMSYMGCGL28bcEntity = __decorate([
                    NgEntity({
                        originalCode: "MomWorkshop",
                        nodeCode: "momWorkshop"
                    })
                ], Modalcontainer0549dgyjyheattreatmenttfromGCJMSYMGCGL28bcEntity);
                return Modalcontainer0549dgyjyheattreatmenttfromGCJMSYMGCGL28bcEntity;
            }(Entity));

            var Modalcontainer0549dgyjyheattreatmenttfromAttachmentInfo9ea9Entity = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromAttachmentInfo9ea9Entity, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromAttachmentInfo9ea9Entity() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgField({
                        originalDataField: 'AttachmentId',
                        dataField: 'attachmentId',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MompdfFile.AttachmentId',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer0549dgyjyheattreatmenttfromAttachmentInfo9ea9Entity.prototype, "attachmentId", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'FileName',
                        dataField: 'fileName',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MompdfFile.FileName',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [512],
                                message: '最大长度为512',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer0549dgyjyheattreatmenttfromAttachmentInfo9ea9Entity.prototype, "fileName", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'FileSize',
                        dataField: 'fileSize',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MompdfFile.FileSize',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer0549dgyjyheattreatmenttfromAttachmentInfo9ea9Entity.prototype, "fileSize", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'FileCreateTime',
                        dataField: 'fileCreateTime',
                        originalDataFieldType: 'DateTime',
                        initValue: '0001-01-01T00:00:00',
                        path: 'MompdfFile.FileCreateTime',
                        enableTimeZone: true,
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer0549dgyjyheattreatmenttfromAttachmentInfo9ea9Entity.prototype, "fileCreateTime", void 0);
                Modalcontainer0549dgyjyheattreatmenttfromAttachmentInfo9ea9Entity = __decorate([
                    NgEntity({
                        originalCode: "MompdfFile",
                        nodeCode: "mompdfFile"
                    })
                ], Modalcontainer0549dgyjyheattreatmenttfromAttachmentInfo9ea9Entity);
                return Modalcontainer0549dgyjyheattreatmenttfromAttachmentInfo9ea9Entity;
            }(Entity));

            var Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity() {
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
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "id", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "version", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomHeatNumber',
                        dataField: 'momHeatNumber',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomHeatNumber',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momHeatNumber", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomPage',
                        dataField: 'momPage',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomPage',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momPage", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomMaterial',
                        dataField: 'momMaterial',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomMaterial',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momMaterial", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomHeatPreservation',
                        dataField: 'momHeatPreservation',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomHeatPreservation',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momHeatPreservation", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomUpperLimit',
                        dataField: 'momUpperLimit',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomUpperLimit',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momUpperLimit", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomLowerLimit',
                        dataField: 'momLowerLimit',
                        originalDataFieldType: 'Number',
                        initValue: 0,
                        path: 'MomLowerLimit',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momLowerLimit", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomNotes',
                        dataField: 'momNotes',
                        originalDataFieldType: 'Text',
                        initValue: '',
                        path: 'MomNotes',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momNotes", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomAddTime',
                        dataField: 'momAddTime',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomAddTime',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momAddTime", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momBy1", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momBy2", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momBy3", void 0);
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
                                constraints: [36],
                                message: '最大长度为36',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momBy4", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momBy5", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momBy6", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momBy7", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momBy8", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momBy9", void 0);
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
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momBy10", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomDataState',
                        dataField: 'momDataState',
                        originalDataFieldType: 'Boolean',
                        initValue: false,
                        path: 'MomDataState',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momDataState", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomState',
                        dataField: 'momState',
                        originalDataFieldType: 'Boolean',
                        initValue: false,
                        path: 'MomState',
                    }),
                    __metadata("design:type", Object)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momState", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomNumberPage',
                        dataField: 'momNumberPage',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomNumberPage',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [255],
                                message: '最大长度为255',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momNumberPage", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomInStoveTemp',
                        dataField: 'momInStoveTemp',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInStoveTemp',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [360],
                                message: '最大长度为360',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momInStoveTemp", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomInterrogSpeed',
                        dataField: 'momInterrogSpeed',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomInterrogSpeed',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [360],
                                message: '最大长度为360',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momInterrogSpeed", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomHoldingTime',
                        dataField: 'momHoldingTime',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomHoldingTime',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [360],
                                message: '最大长度为360',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momHoldingTime", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomCoolingRate',
                        dataField: 'momCoolingRate',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomCoolingRate',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [360],
                                message: '最大长度为360',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momCoolingRate", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomCoolingType',
                        dataField: 'momCoolingType',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomCoolingType',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [360],
                                message: '最大长度为360',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momCoolingType", void 0);
                __decorate([
                    NgField({
                        originalDataField: 'MomOutStoveTemp',
                        dataField: 'momOutStoveTemp',
                        originalDataFieldType: 'String',
                        initValue: '',
                        path: 'MomOutStoveTemp',
                        validRules: [
                            {
                                type: 'maxLength',
                                constraints: [360],
                                message: '最大长度为360',
                            }
                        ]
                    }),
                    __metadata("design:type", String)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momOutStoveTemp", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momCreateEdit',
                        originalDataField: 'MomCreateEdit',
                        type: Modalcontainer0549dgyjyheattreatmenttfromAdministrativeInfoD138Entity
                    }),
                    __metadata("design:type", Modalcontainer0549dgyjyheattreatmenttfromAdministrativeInfoD138Entity)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momCreateEdit", void 0);
                __decorate([
                    NgObject({
                        dataField: 'momWorkshop',
                        originalDataField: 'MomWorkshop',
                        type: Modalcontainer0549dgyjyheattreatmenttfromGCJMSYMGCGL28bcEntity
                    }),
                    __metadata("design:type", Modalcontainer0549dgyjyheattreatmenttfromGCJMSYMGCGL28bcEntity)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "momWorkshop", void 0);
                __decorate([
                    NgObject({
                        dataField: 'mompdfFile',
                        originalDataField: 'MompdfFile',
                        type: Modalcontainer0549dgyjyheattreatmenttfromAttachmentInfo9ea9Entity
                    }),
                    __metadata("design:type", Modalcontainer0549dgyjyheattreatmenttfromAttachmentInfo9ea9Entity)
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity.prototype, "mompdfFile", void 0);
                Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity = __decorate([
                    NgEntity({
                        originalCode: "DgYjyheatTreatment",
                        nodeCode: "dgYjyheatTreatments"
                    })
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity);
                return Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity;
            }(Entity));

            var Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentProxy = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentProxy, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentProxy(httpClient, uriService) {
                    var _this = _super.call(this, httpClient, uriService) || this;
                    _this.apiUrl = 'api/dgmompt/dgmomgl/v1.0/dgyjyheattreatmenttfrom_frm';
                    _this.baseUri = uriService.extendUri(_this.apiUrl);
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentProxy.prototype.EnableAndStop = function (id, datastate) {
                    var uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/enableandstop', {});
                    var url = uri.toString();
                    var method = 'PUT';
                    var options = {
                        params: {},
                        headers: {},
                        body: {
                            requestInfo: null,
                            id: id,
                            datastate: datastate,
                        }
                    };
                    return this.invoke(url, method, options);
                };
                Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentProxy.prototype.BatchUploadAttachment = function (batchUploadInfo) {
                    var uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/batchuploadattachment', {});
                    var url = uri.toString();
                    var method = 'PUT';
                    var options = {
                        params: {},
                        headers: {},
                        body: {
                            requestInfo: null,
                            batchUploadInfo: batchUploadInfo,
                        }
                    };
                    return this.invoke(url, method, options);
                };
                Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentProxy.prototype.UpdateAttachment = function (updateAttachInfo) {
                    var uri = new Uri(this.uriService.extendUri(this.apiUrl) + '/service/updateattachment', {});
                    var url = uri.toString();
                    var method = 'PUT';
                    var options = {
                        params: {},
                        headers: {},
                        body: {
                            requestInfo: null,
                            updateAttachInfo: updateAttachInfo,
                        }
                    };
                    return this.invoke(url, method, options);
                };
                Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentProxy = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [HttpClient,
                        UriService])
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentProxy);
                return Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentProxy;
            }(BefProxy));

            var Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentRepository = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentRepository, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentRepository(injector) {
                    var _this = _super.call(this, injector) || this;
                    _this.name = 'Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentRepository';
                    _this.paginationInfo = {};
                    _this.proxy = injector.get(Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentProxy, null);
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentRepository = __decorate([
                    Injectable(),
                    NgRepository({
                        apiUrl: 'api/dgmompt/dgmomgl/v1.0/dgyjyheattreatmenttfrom_frm',
                        entityType: Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentEntity
                    }),
                    __metadata("design:paramtypes", [Injector])
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentRepository);
                return Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentRepository;
            }(BefRepository));

            var lang$1 = { "zh-CHS": { "button-add": "新增", "button-edit": "编辑", "momNumberPage_97dc32bb_c7dt": "典卡号和页数", "TextBox/momNumberPage_97dc32bb_c7dt/placeHolder": "", "TextBox/momHeatPreservation_0797d3ec_y2dg/placeHolder": "", "TextBox/momLowerLimit_c2298afb_ie24/placeHolder": "", "TextBox/momUpperLimit_85003dff_5w40/placeHolder": "", "momNotes_1a936b51_c6p9": "备注", "MultiTextBox/momNotes_1a936b51_c6p9/placeHolder": "", "toolBarItem-yy3b": "预览2", "root-component": "", "root-layout": "", "page-header": "", "header-nav": "", "header-title-container": "", "page-header-title": "", "title": "热处理典卡维护", "page-header-toolbar": "", "toolBarItem-e8nf": "文件上传", "toolBarItem-tipm": "文件预览", "button-save": "保存", "button-cancel": "取消", "main-container": "", "like-card-container": "", "basic-form-component-ref": "", "basic-form-component": "", "basic-form-section": "", "Section/basic-form-section/mainTitle": "基本信息", "Section/basic-form-section/subTitle": "", "basic-form-layout": "", "momHeatNumber_0ce9dbb5_sy0i": "热处理典卡号", "TextBox/momHeatNumber_0ce9dbb5_sy0i/placeHolder": "", "momPage_11be0055_7p0u": "页数", "TextBox/momPage_11be0055_7p0u/placeHolder": "XXX/XXX", "momMaterial_b1fe3831_n4yj": "材质", "TextBox/momMaterial_b1fe3831_n4yj/placeHolder": "", "momHeatPreservation_0797d3ec_y2dg": "保温温度", "NumberSpinner/momHeatPreservation_0797d3ec_y2dg/placeHolder": "", "momLowerLimit_c2298afb_ie24": "下限温度", "NumberSpinner/momLowerLimit_c2298afb_ie24/placeHolder": "", "momUpperLimit_85003dff_5w40": "上限温度", "NumberSpinner/momUpperLimit_85003dff_5w40/placeHolder": "", "momAddTime_e9216e7c_2szl": "允许增加时间", "TextBox/momAddTime_e9216e7c_2szl/placeHolder": "", "momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn": "工厂名称", "LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn/placeHolder": "", "LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn/dialogTitle": "", "momInStoveTemp_38e2c512_p5j3": "入炉温度", "TextBox/momInStoveTemp_38e2c512_p5j3/placeHolder": "", "momInterrogSpeed_9cd741b8_g85v": "升温速度", "TextBox/momInterrogSpeed_9cd741b8_g85v/placeHolder": "", "momHoldingTime_22c11620_9ztb": "保温时间", "TextBox/momHoldingTime_22c11620_9ztb/placeHolder": "", "momCoolingRate_e99389d8_afja": "降温速度", "TextBox/momCoolingRate_e99389d8_afja/placeHolder": "", "momCoolingType_6ccbad9a_22sk": "冷却方式", "TextBox/momCoolingType_6ccbad9a_22sk/placeHolder": "", "momOutStoveTemp_4bf3905f_76in": "出炉温度", "TextBox/momOutStoveTemp_4bf3905f_76in/placeHolder": "", "momNotes_1a936b51_379v": "备注", "MultiTextBox/momNotes_1a936b51_379v/placeHolder": "", "mompdfFile_FileName_9ea9650f_3qrl": "附件名称", "TextBox/mompdfFile_FileName_9ea9650f_3qrl/placeHolder": "" } };
            var scope$1 = "modalcontainer_0549_dgyjyheattreatmenttfrom";
            var Modalcontainer0549dgyjyheattreatmenttfromLangPipe = /** @class */ (function () {
                function Modalcontainer0549dgyjyheattreatmenttfromLangPipe(translate, http) {
                    this.translate = translate;
                    this.http = http;
                }
                Modalcontainer0549dgyjyheattreatmenttfromLangPipe.prototype.transform = function (key, langCode, defaultValue, useScope) {
                    if (useScope === true && scope$1) {
                        key = scope$1 + "_" + key;
                    }
                    var translateValue = this.translate.instant(key);
                    if (translateValue == "JitI18nDefaultValue") {
                        return defaultValue ? defaultValue : "";
                    }
                    return translateValue;
                };
                Modalcontainer0549dgyjyheattreatmenttfromLangPipe = __decorate([
                    Pipe({ name: 'lang' }),
                    __metadata("design:paramtypes", [TranslateService, HttpClient])
                ], Modalcontainer0549dgyjyheattreatmenttfromLangPipe);
                return Modalcontainer0549dgyjyheattreatmenttfromLangPipe;
            }());
            var Modalcontainer0549dgyjyheattreatmenttfromSafeHtmlPipe = /** @class */ (function () {
                function Modalcontainer0549dgyjyheattreatmenttfromSafeHtmlPipe(sanitizer) {
                    this.sanitizer = sanitizer;
                }
                Modalcontainer0549dgyjyheattreatmenttfromSafeHtmlPipe.prototype.transform = function (url) {
                    if (!url) {
                        url = "";
                    }
                    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
                };
                Modalcontainer0549dgyjyheattreatmenttfromSafeHtmlPipe = __decorate([
                    Pipe({ name: 'safeHtml' }),
                    __metadata("design:paramtypes", [DomSanitizer])
                ], Modalcontainer0549dgyjyheattreatmenttfromSafeHtmlPipe);
                return Modalcontainer0549dgyjyheattreatmenttfromSafeHtmlPipe;
            }());
            var Modalcontainer0549dgyjyheattreatmenttfromLangService = /** @class */ (function () {
                function Modalcontainer0549dgyjyheattreatmenttfromLangService(translate) {
                    this.translate = translate;
                }
                Modalcontainer0549dgyjyheattreatmenttfromLangService.prototype.transform = function (key, langCode, defaultValue, useScope) {
                    if (useScope === true && scope$1) {
                        key = scope$1 + "_" + key;
                    }
                    var translateValue = this.translate.instant(key);
                    if (translateValue == "JitI18nDefaultValue") {
                        return defaultValue ? defaultValue : "";
                    }
                    return translateValue;
                };
                Modalcontainer0549dgyjyheattreatmenttfromLangService.prototype.getCurrentLanguage = function () {
                    return this.translate.currentLang;
                };
                Modalcontainer0549dgyjyheattreatmenttfromLangService = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [TranslateService])
                ], Modalcontainer0549dgyjyheattreatmenttfromLangService);
                return Modalcontainer0549dgyjyheattreatmenttfromLangService;
            }());
            var Modalcontainer0549dgyjyheattreatmenttfromTranslateResolveService = /** @class */ (function () {
                function Modalcontainer0549dgyjyheattreatmenttfromTranslateResolveService(translate, http) {
                    this.translate = translate;
                    this.http = http;
                    translate.defaultLang = 'zh-CHS';
                    translate.setTranslation('zh-CHS', lang$1['zh-CHS']);
                }
                Modalcontainer0549dgyjyheattreatmenttfromTranslateResolveService.prototype.resolve = function (route, state) {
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
                                var versionKey_1 = "dgyjyheattreatmenttfrom/" + langCode + ".json";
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
                Modalcontainer0549dgyjyheattreatmenttfromTranslateResolveService = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [TranslateService, HttpClient])
                ], Modalcontainer0549dgyjyheattreatmenttfromTranslateResolveService);
                return Modalcontainer0549dgyjyheattreatmenttfromTranslateResolveService;
            }());

            var Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelForm = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelForm, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelForm() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelForm = __decorate([
                    Injectable(),
                    NgValidateForm({
                        formGroupName: '热处理典卡维护',
                        enableValidate: false
                    }),
                    Injectable()
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelForm);
                return Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelForm;
            }(Form));

            var ɵ0$3 = function (context) { return context.state === 'init'; }, ɵ1$3 = function (context) { return context.state === 'add' || context.state === 'edit'; }, ɵ2$2 = function (context) { return context.state === 'init'; }, ɵ3$2 = function (context) { return context.state === 'add' || context.state === 'edit'; }, ɵ4$1 = function (context) { return context.state === 'init'; }, ɵ5 = function (context) { return context.state === 'add' || context.state === 'edit'; }, ɵ6 = function (context) { return context.state === 'add' || context.state === 'edit'; }, ɵ7 = function (context) { return context.state === 'add' || context.state === 'edit'; };
            var Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgState({ name: "新增" }),
                    __metadata("design:type", State)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine.prototype, "add", void 0);
                __decorate([
                    NgState({
                        initialState: true,
                        name: "初始"
                    }),
                    __metadata("design:type", State)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine.prototype, "init", void 0);
                __decorate([
                    NgState({ name: "编辑" }),
                    __metadata("design:type", State)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine.prototype, "edit", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ0$3
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine.prototype, "canRemove", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ1$3
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine.prototype, "editable", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ2$2
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine.prototype, "canEdit", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ3$2
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine.prototype, "canRemoveDetail", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ4$1
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine.prototype, "canAdd", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ5
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine.prototype, "canSave", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ6
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine.prototype, "canCancel", void 0);
                __decorate([
                    NgRenderState({
                        render: ɵ7
                    }),
                    __metadata("design:type", Boolean)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine.prototype, "canAddDetail", void 0);
                __decorate([
                    NgAction({
                        transitTo: 'init'
                    }),
                    __metadata("design:type", Function)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine.prototype, "Cancel", void 0);
                __decorate([
                    NgAction({
                        transitTo: 'add'
                    }),
                    __metadata("design:type", Function)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine.prototype, "Create", void 0);
                __decorate([
                    NgAction({
                        transitTo: 'edit'
                    }),
                    __metadata("design:type", Function)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine.prototype, "Edit", void 0);
                __decorate([
                    NgAction({
                        transitTo: 'init'
                    }),
                    __metadata("design:type", Function)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine.prototype, "Save", void 0);
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine = __decorate([
                    Injectable()
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine);
                return Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine;
            }(StateMachine));

            var Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelUIState = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelUIState, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelUIState() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelUIState = __decorate([
                    Injectable()
                ], Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelUIState);
                return Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelUIState;
            }(UIState));

            var Modalcontainer0549dgyjyheattreatmenttfromLoad1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromLoad1Handler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromLoad1Handler(_NavigationMiddlewareService1, _CommandService1) {
                    var _this = _super.call(this) || this;
                    _this._NavigationMiddlewareService1 = _NavigationMiddlewareService1;
                    _this._CommandService1 = _CommandService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromLoad1Handler.prototype.schedule = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromLoad1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Load1'
                    }),
                    __metadata("design:paramtypes", [NavigationMiddlewareService,
                        CommandService])
                ], Modalcontainer0549dgyjyheattreatmenttfromLoad1Handler);
                return Modalcontainer0549dgyjyheattreatmenttfromLoad1Handler;
            }(CommandHandler));

            var Modalcontainer0549dgyjyheattreatmenttfromLoadAndAdd1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromLoadAndAdd1Handler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromLoadAndAdd1Handler(_CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromLoadAndAdd1Handler.prototype.schedule = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromLoadAndAdd1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'LoadAndAdd1'
                    }),
                    __metadata("design:paramtypes", [CardDataService,
                        StateMachineService])
                ], Modalcontainer0549dgyjyheattreatmenttfromLoadAndAdd1Handler);
                return Modalcontainer0549dgyjyheattreatmenttfromLoadAndAdd1Handler;
            }(CommandHandler));

            var Modalcontainer0549dgyjyheattreatmenttfromLoadAndView1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromLoadAndView1Handler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromLoadAndView1Handler(_CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromLoadAndView1Handler.prototype.schedule = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromLoadAndView1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'LoadAndView1'
                    }),
                    __metadata("design:paramtypes", [CardDataService,
                        StateMachineService])
                ], Modalcontainer0549dgyjyheattreatmenttfromLoadAndView1Handler);
                return Modalcontainer0549dgyjyheattreatmenttfromLoadAndView1Handler;
            }(CommandHandler));

            var Modalcontainer0549dgyjyheattreatmenttfromLoadAndEdit1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromLoadAndEdit1Handler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromLoadAndEdit1Handler(_CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromLoadAndEdit1Handler.prototype.schedule = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromLoadAndEdit1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'LoadAndEdit1'
                    }),
                    __metadata("design:paramtypes", [CardDataService,
                        StateMachineService])
                ], Modalcontainer0549dgyjyheattreatmenttfromLoadAndEdit1Handler);
                return Modalcontainer0549dgyjyheattreatmenttfromLoadAndEdit1Handler;
            }(CommandHandler));

            var Modalcontainer0549dgyjyheattreatmenttfromAdd1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromAdd1Handler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromAdd1Handler(_CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromAdd1Handler.prototype.schedule = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromAdd1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Add1'
                    }),
                    __metadata("design:paramtypes", [CardDataService,
                        StateMachineService])
                ], Modalcontainer0549dgyjyheattreatmenttfromAdd1Handler);
                return Modalcontainer0549dgyjyheattreatmenttfromAdd1Handler;
            }(CommandHandler));

            var Modalcontainer0549dgyjyheattreatmenttfromEdit1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromEdit1Handler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromEdit1Handler(_CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromEdit1Handler.prototype.schedule = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromEdit1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Edit1'
                    }),
                    __metadata("design:paramtypes", [CardDataService,
                        StateMachineService])
                ], Modalcontainer0549dgyjyheattreatmenttfromEdit1Handler);
                return Modalcontainer0549dgyjyheattreatmenttfromEdit1Handler;
            }(CommandHandler));

            var Modalcontainer0549dgyjyheattreatmenttfromSave1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromSave1Handler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromSave1Handler(_ValidationService1, _EndEditService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ValidationService1 = _ValidationService1;
                    _this._EndEditService1 = _EndEditService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromSave1Handler.prototype.schedule = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromSave1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Save1'
                    }),
                    __metadata("design:paramtypes", [ValidationService,
                        EndEditService,
                        CardDataService,
                        StateMachineService])
                ], Modalcontainer0549dgyjyheattreatmenttfromSave1Handler);
                return Modalcontainer0549dgyjyheattreatmenttfromSave1Handler;
            }(CommandHandler));

            var Modalcontainer0549dgyjyheattreatmenttfromCancel1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromCancel1Handler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromCancel1Handler(_ValidationService1, _EndEditService1, _PaginationService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ValidationService1 = _ValidationService1;
                    _this._EndEditService1 = _EndEditService1;
                    _this._PaginationService1 = _PaginationService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromCancel1Handler.prototype.schedule = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromCancel1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'Cancel1'
                    }),
                    __metadata("design:paramtypes", [ValidationService,
                        EndEditService,
                        PaginationService,
                        CardDataService,
                        StateMachineService])
                ], Modalcontainer0549dgyjyheattreatmenttfromCancel1Handler);
                return Modalcontainer0549dgyjyheattreatmenttfromCancel1Handler;
            }(CommandHandler));

            var Modalcontainer0549dgyjyheattreatmenttfromChangeItem1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromChangeItem1Handler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromChangeItem1Handler(_ChangeItemService1, _PaginationService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ChangeItemService1 = _ChangeItemService1;
                    _this._PaginationService1 = _PaginationService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromChangeItem1Handler.prototype.schedule = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromChangeItem1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'ChangeItem1'
                    }),
                    __metadata("design:paramtypes", [ChangeItemService,
                        PaginationService,
                        CardDataService,
                        StateMachineService])
                ], Modalcontainer0549dgyjyheattreatmenttfromChangeItem1Handler);
                return Modalcontainer0549dgyjyheattreatmenttfromChangeItem1Handler;
            }(CommandHandler));

            var Modalcontainer0549dgyjyheattreatmenttfromChangeItem2Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromChangeItem2Handler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromChangeItem2Handler(_ChangeItemService1, _PaginationService1, _CardDataService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ChangeItemService1 = _ChangeItemService1;
                    _this._PaginationService1 = _PaginationService1;
                    _this._CardDataService1 = _CardDataService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromChangeItem2Handler.prototype.schedule = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromChangeItem2Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'ChangeItem2'
                    }),
                    __metadata("design:paramtypes", [ChangeItemService,
                        PaginationService,
                        CardDataService,
                        StateMachineService])
                ], Modalcontainer0549dgyjyheattreatmenttfromChangeItem2Handler);
                return Modalcontainer0549dgyjyheattreatmenttfromChangeItem2Handler;
            }(CommandHandler));

            var Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose1Handler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose1Handler(_ValidationService1, _ListDataService1, _EndEditService1, _NavigationService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ValidationService1 = _ValidationService1;
                    _this._ListDataService1 = _ListDataService1;
                    _this._EndEditService1 = _EndEditService1;
                    _this._NavigationService1 = _NavigationService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose1Handler.prototype.schedule = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelSaveAndClose1'
                    }),
                    __metadata("design:paramtypes", [ValidationService,
                        ListDataService,
                        EndEditService,
                        NavigationService,
                        StateMachineService])
                ], Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose1Handler);
                return Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose1Handler;
            }(CommandHandler));

            var Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose2Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose2Handler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose2Handler(_ValidationService1, _ListDataService1, _EndEditService1, _NavigationService1, _StateMachineService1) {
                    var _this = _super.call(this) || this;
                    _this._ValidationService1 = _ValidationService1;
                    _this._ListDataService1 = _ListDataService1;
                    _this._EndEditService1 = _EndEditService1;
                    _this._NavigationService1 = _NavigationService1;
                    _this._StateMachineService1 = _StateMachineService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose2Handler.prototype.schedule = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose2Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelSaveAndClose2'
                    }),
                    __metadata("design:paramtypes", [ValidationService,
                        ListDataService,
                        EndEditService,
                        NavigationService,
                        StateMachineService])
                ], Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose2Handler);
                return Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose2Handler;
            }(CommandHandler));

            var DgYjyheatTreatmentTFromFrmControllerService = /** @class */ (function () {
                function DgYjyheatTreatmentTFromFrmControllerService(frameContext, commandService) {
                    this.frameContext = frameContext;
                    this.commandService = commandService;
                }
                /**
                 * 保存点击事件
                 * @remarks
                 * @returns
                 */
                DgYjyheatTreatmentTFromFrmControllerService.prototype.toolBarItemClick = function () {
                    //保存前赋值然后保存
                    var bindingData = this.frameContext.bindingData;
                    var a = this.frameContext.bindingData['momHeatNumber'] + this.frameContext.bindingData['momPage'];
                    bindingData.setValue(['momNumberPage'], a, true, true);
                    this.commandService.execute('rootviewmodelSaveAndClose1');
                };
                DgYjyheatTreatmentTFromFrmControllerService = __decorate([
                    Injectable(),
                    __metadata("design:paramtypes", [FrameContext,
                        CommandService])
                ], DgYjyheatTreatmentTFromFrmControllerService);
                return DgYjyheatTreatmentTFromFrmControllerService;
            }());

            var Modalcontainer0549dgyjyheattreatmenttfromtoolBarItemClickHandler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromtoolBarItemClickHandler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromtoolBarItemClickHandler(_DgYjyheatTreatmentTFromFrmControllerService1) {
                    var _this = _super.call(this) || this;
                    _this._DgYjyheatTreatmentTFromFrmControllerService1 = _DgYjyheatTreatmentTFromFrmControllerService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromtoolBarItemClickHandler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('toolBarItemClick', function (context) {
                        var args = [];
                        return _this.invoke(_this._DgYjyheatTreatmentTFromFrmControllerService1, 'toolBarItemClick', args, context);
                    });
                };
                Modalcontainer0549dgyjyheattreatmenttfromtoolBarItemClickHandler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'toolBarItemClick'
                    }),
                    __metadata("design:paramtypes", [DgYjyheatTreatmentTFromFrmControllerService])
                ], Modalcontainer0549dgyjyheattreatmenttfromtoolBarItemClickHandler);
                return Modalcontainer0549dgyjyheattreatmenttfromtoolBarItemClickHandler;
            }(CommandHandler));

            var Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelClose2Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelClose2Handler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelClose2Handler(_EndEditService1, _NavigationService1) {
                    var _this = _super.call(this) || this;
                    _this._EndEditService1 = _EndEditService1;
                    _this._NavigationService1 = _NavigationService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelClose2Handler.prototype.schedule = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelClose2Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootviewmodelClose2'
                    }),
                    __metadata("design:paramtypes", [EndEditService,
                        NavigationService])
                ], Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelClose2Handler);
                return Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelClose2Handler;
            }(CommandHandler));

            var Modalcontainer0549dgyjyheattreatmenttfromrootUploadAndUpdateRow1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromrootUploadAndUpdateRow1Handler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromrootUploadAndUpdateRow1Handler(_AttachmentService1) {
                    var _this = _super.call(this) || this;
                    _this._AttachmentService1 = _AttachmentService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromrootUploadAndUpdateRow1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('uploadAndUpdateRow', function (context) {
                        var args = [
                            '{COMMAND~/params/attachmentInfoFieldPath}',
                            '{COMMAND~/params/rootDirId}',
                            '{COMMAND~/params/subDirName}',
                            '{COMMAND~/params/fileType}',
                            '{COMMAND~/params/id}'
                        ];
                        return _this.invoke(_this._AttachmentService1, 'uploadAndUpdateRow', args, context);
                    });
                };
                Modalcontainer0549dgyjyheattreatmenttfromrootUploadAndUpdateRow1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootUploadAndUpdateRow1'
                    }),
                    __metadata("design:paramtypes", [AttachmentService])
                ], Modalcontainer0549dgyjyheattreatmenttfromrootUploadAndUpdateRow1Handler);
                return Modalcontainer0549dgyjyheattreatmenttfromrootUploadAndUpdateRow1Handler;
            }(CommandHandler));

            var Modalcontainer0549dgyjyheattreatmenttfromrootPreviewByAttachmentInfoFieldPath1Handler = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromrootPreviewByAttachmentInfoFieldPath1Handler, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromrootPreviewByAttachmentInfoFieldPath1Handler(_AttachmentService1) {
                    var _this = _super.call(this) || this;
                    _this._AttachmentService1 = _AttachmentService1;
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromrootPreviewByAttachmentInfoFieldPath1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('previewByAttachmentInfoFieldPath', function (context) {
                        var args = [
                            '{COMMAND~/params/attachmentInfoFieldPath}',
                            '{COMMAND~/params/rootDirId}',
                            '{COMMAND~/params/ids}'
                        ];
                        return _this.invoke(_this._AttachmentService1, 'previewByAttachmentInfoFieldPath', args, context);
                    });
                };
                Modalcontainer0549dgyjyheattreatmenttfromrootPreviewByAttachmentInfoFieldPath1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'rootPreviewByAttachmentInfoFieldPath1'
                    }),
                    __metadata("design:paramtypes", [AttachmentService])
                ], Modalcontainer0549dgyjyheattreatmenttfromrootPreviewByAttachmentInfoFieldPath1Handler);
                return Modalcontainer0549dgyjyheattreatmenttfromrootPreviewByAttachmentInfoFieldPath1Handler;
            }(CommandHandler));

            var ɵ0$4 = resolveBasePath;
            var Modalcontainer0549dgyjyheattreatmenttfromRootComponent = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromRootComponent, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromRootComponent(wizardSer, keybindingService, langService, route, router, rootElement, localizationService, frmI18nSettingService, frameworkService, applicationParamsService, verifyService, stateMachine, sanitizer, injector) {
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
                            "id": "toolBarItem-e8nf",
                            "text": _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_toolBarItem-e8nf", _this.lang, "文件上传"),
                            "resourceId": "modalcontainer_0549_dgyjyheattreatmenttfrom_toolBarItem-e8nf",
                            "isDP": false,
                            "tipsEnable": false,
                            "icon": "",
                            "children": []
                        }, {
                            "id": "toolBarItem-tipm",
                            "text": _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_toolBarItem-tipm", _this.lang, "文件预览"),
                            "resourceId": "modalcontainer_0549_dgyjyheattreatmenttfrom_toolBarItem-tipm",
                            "isDP": false,
                            "tipsEnable": false,
                            "icon": "",
                            "children": []
                        }, {
                            "id": "button-save",
                            "text": _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_button-save", _this.lang, "保存"),
                            "resourceId": "modalcontainer_0549_dgyjyheattreatmenttfrom_button-save",
                            "isDP": false,
                            "class": "btn-primary",
                            "tipsEnable": false,
                            "icon": "",
                            "children": []
                        }, {
                            "id": "button-cancel",
                            "text": _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_button-cancel", _this.lang, "取消"),
                            "resourceId": "modalcontainer_0549_dgyjyheattreatmenttfrom_button-cancel",
                            "isDP": false,
                            "tipsEnable": false,
                            "icon": "",
                            "children": []
                        }
                    ];
                    _this.pageHeaderToolbarToolbarItemsStates = {
                        'toolBarItem-e8nf': false,
                        'toolBarItem-tipm': false,
                        'button-save': !_this.viewModel.stateMachine['canSave'],
                        'button-cancel': !_this.viewModel.stateMachine['canCancel'],
                    };
                    _this.pageHeaderToolbarToolbarItemsVisibleStates = {
                        'toolBarItem-e8nf': true,
                        'toolBarItem-tipm': true,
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
                Modalcontainer0549dgyjyheattreatmenttfromRootComponent.prototype.ngOnInit = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromRootComponent.prototype.ngAfterViewInit = function () {
                    _super.prototype.ngAfterViewInit.call(this);
                };
                Modalcontainer0549dgyjyheattreatmenttfromRootComponent.prototype.ngOnDestroy = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromRootComponent.prototype.handleSizeChange = function (size) {
                    this.size = size;
                };
                Modalcontainer0549dgyjyheattreatmenttfromRootComponent.prototype.onFormLoad = function () {
                    this.viewModel.Load1();
                };
                Modalcontainer0549dgyjyheattreatmenttfromRootComponent.prototype.pageHeaderToolbarClickHandler = function (args) {
                    switch (args.id) {
                        case 'toolBarItem-e8nf':
                            this.viewModel.rootUploadAndUpdateRow1(args);
                            break;
                        case 'toolBarItem-tipm':
                            this.viewModel.rootPreviewByAttachmentInfoFieldPath1(args);
                            break;
                        case 'button-save':
                            this.viewModel.toolBarItemClick(args);
                            this.trigger('save');
                            break;
                        case 'button-cancel':
                            this.viewModel.rootviewmodelClose2(args);
                            break;
                    }
                };
                __decorate([
                    HostBinding('class'),
                    __metadata("design:type", Object)
                ], Modalcontainer0549dgyjyheattreatmenttfromRootComponent.prototype, "cls", void 0);
                Modalcontainer0549dgyjyheattreatmenttfromRootComponent = __decorate([
                    Component({
                        selector: 'app-dgyjyheattreatmenttfrom605tcomponentdgyjyheattreatmenttfromrootcomponent',
                        templateUrl: './rootcomponent.html',
                        styleUrls: ['./rootcomponent.scss'],
                        providers: [
                            FARRIS_DEVKIT_FRAME_PROVIDERS,
                            FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
                            { provide: FRAME_ID, useValue: 'DgYjyheatTreatmentTFrom-605t-component_dgyjyheattreatmenttfrom_root-component' },
                            { provide: BindingData, useClass: BindingData },
                            { provide: Repository, useExisting: Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentRepository },
                            Modalcontainer0549dgyjyheattreatmenttfromLangService,
                            { provide: NAMESPACE, useValue: 'DgYjyheatTreatmentTFrom-605t-component_dgyjyheattreatmenttfrom' },
                            { provide: ServerSideToken, useClass: BefLookupRestService },
                            { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
                            { provide: Form, useClass: Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelForm },
                            { provide: StateMachine, useClass: Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine },
                            { provide: UIState, useClass: Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelUIState },
                            DgYjyheatTreatmentTFromFrmControllerService,
                            FrameworkSessionService,
                            UriService,
                            { provide: FORM_METADATA_ID_TOKEN, useValue: 'addaf473-49ba-4e11-8db8-e702928d5e0f' },
                            Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentProxy,
                            Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentRepository,
                            { provide: ViewModel, useClass: Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel },
                            { provide: Declaration, useClass: Modalcontainer0549dgyjyheattreatmenttfromEventDeclaration },
                            { provide: TranslateToken, useExisting: Modalcontainer0549dgyjyheattreatmenttfromLangService },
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
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromLoad1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromLoadAndAdd1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromLoadAndView1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromLoadAndEdit1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromAdd1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromEdit1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromSave1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromCancel1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromChangeItem1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromChangeItem2Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose2Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromtoolBarItemClickHandler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelClose2Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromrootUploadAndUpdateRow1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0549dgyjyheattreatmenttfromrootPreviewByAttachmentInfoFieldPath1Handler, multi: true },
                        ]
                    }),
                    __metadata("design:paramtypes", [WizardService,
                        KeybindingService,
                        Modalcontainer0549dgyjyheattreatmenttfromLangService,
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
                ], Modalcontainer0549dgyjyheattreatmenttfromRootComponent);
                return Modalcontainer0549dgyjyheattreatmenttfromRootComponent;
            }(FrameComponent));

            var FORM_CONTROLS = {
                'modalcontainer_0549': Modalcontainer0549dgyjyheattreatmenttfromRootComponent
            };
            var ɵ0$5 = resolveBasePath, ɵ1$4 = FORM_CONTROLS;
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
                            "text": _this.langService.transform("button-delete", _this.lang, "删除"),
                            "resourceId": "button-delete",
                            "isDP": false,
                            "tipsEnable": false,
                            "icon": "",
                            "children": []
                        }
                    ];
                    _this.pageHeaderToolbarToolbarItemsStates = {
                        'button-add': !_this.viewModel.stateMachine['canAdd'],
                        'button-edit': !_this.viewModel.stateMachine['canEdit'],
                        'button-delete': !_this.viewModel.stateMachine['canRemove'],
                    };
                    _this.pageHeaderToolbarToolbarItemsVisibleStates = {
                        'button-add': true,
                        'button-edit': true,
                        'button-delete': true,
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
                            "id": "a2567ca0-c831-4bae-a5f0-fff68df7b1d7",
                            "labelCode": "ID",
                            "code": "ID",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/a2567ca0-c831-4bae-a5f0-fff68df7b1d7", _this.lang, "主键"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/a2567ca0-c831-4bae-a5f0-fff68df7b1d7/placeHolder", _this.lang, ""),
                            "control": { "id": "a2567ca0-c831-4bae-a5f0-fff68df7b1d7", "controltype": "text", "require": false, "className": "", "modalConfig": { "modalCmp": null, "mapFields": null, "showHeader": true, "title": "", "showCloseButton": true, "showMaxButton": true, "width": 800, "height": 600, "showFooterButtons": true, "footerButtons": [] } }
                        },
                        {
                            "id": "aeb8d2ba-8a94-4bf1-9aea-2d2c9b2cb726",
                            "labelCode": "Version",
                            "code": "Version",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/aeb8d2ba-8a94-4bf1-9aea-2d2c9b2cb726", _this.lang, "版本"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/aeb8d2ba-8a94-4bf1-9aea-2d2c9b2cb726/placeHolder", _this.lang, ""),
                            "control": { "id": "aeb8d2ba-8a94-4bf1-9aea-2d2c9b2cb726", "controltype": "date", "require": false, "format": "yyyy-MM-dd", "weekSelect": false, "startFieldCode": "Version", "endFieldCode": "Version" }
                        },
                        {
                            "id": "10e3eb94-db78-4aed-8d2d-2c7cfc995b57",
                            "labelCode": "MomHeatNumber",
                            "code": "MomHeatNumber",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/10e3eb94-db78-4aed-8d2d-2c7cfc995b57", _this.lang, "热处理典卡号"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/10e3eb94-db78-4aed-8d2d-2c7cfc995b57/placeHolder", _this.lang, ""),
                            "control": { "id": "10e3eb94-db78-4aed-8d2d-2c7cfc995b57", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "30f6236c-eedf-4684-afa5-2e0b36ae5872",
                            "labelCode": "MomPage",
                            "code": "MomPage",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/30f6236c-eedf-4684-afa5-2e0b36ae5872", _this.lang, "页数"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/30f6236c-eedf-4684-afa5-2e0b36ae5872/placeHolder", _this.lang, ""),
                            "control": { "id": "30f6236c-eedf-4684-afa5-2e0b36ae5872", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "d04b14ec-17d5-4661-9005-6da2fd30fea2",
                            "labelCode": "MomMaterial",
                            "code": "MomMaterial",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/d04b14ec-17d5-4661-9005-6da2fd30fea2", _this.lang, "材质"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/d04b14ec-17d5-4661-9005-6da2fd30fea2/placeHolder", _this.lang, ""),
                            "control": { "id": "d04b14ec-17d5-4661-9005-6da2fd30fea2", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "e1e18960-37e1-4e1a-9548-63092873002b",
                            "labelCode": "MomHeatPreservation",
                            "code": "MomHeatPreservation",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/e1e18960-37e1-4e1a-9548-63092873002b", _this.lang, "保温温度"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/e1e18960-37e1-4e1a-9548-63092873002b/placeHolder", _this.lang, ""),
                            "control": { "id": "e1e18960-37e1-4e1a-9548-63092873002b", "controltype": "number", "require": false, "className": "", "textAlign": "left", "precision": 0, "isBigNumber": false }
                        },
                        {
                            "id": "3d0bbc27-f733-459b-bd36-c7de68a9ab15",
                            "labelCode": "MomUpperLimit",
                            "code": "MomUpperLimit",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/3d0bbc27-f733-459b-bd36-c7de68a9ab15", _this.lang, "上限温度"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/3d0bbc27-f733-459b-bd36-c7de68a9ab15/placeHolder", _this.lang, ""),
                            "control": { "id": "3d0bbc27-f733-459b-bd36-c7de68a9ab15", "controltype": "number", "require": false, "className": "", "textAlign": "left", "precision": 0, "isBigNumber": false }
                        },
                        {
                            "id": "4d41dbb3-6dfe-48d9-843f-1dcf9da9162d",
                            "labelCode": "MomLowerLimit",
                            "code": "MomLowerLimit",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/4d41dbb3-6dfe-48d9-843f-1dcf9da9162d", _this.lang, "下限温度"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/4d41dbb3-6dfe-48d9-843f-1dcf9da9162d/placeHolder", _this.lang, ""),
                            "control": { "id": "4d41dbb3-6dfe-48d9-843f-1dcf9da9162d", "controltype": "number", "require": false, "className": "", "textAlign": "left", "precision": 0, "isBigNumber": false }
                        },
                        {
                            "id": "8f066ec1-b02e-4336-83c1-c161112a23b4",
                            "labelCode": "MomAddTime",
                            "code": "MomAddTime",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/8f066ec1-b02e-4336-83c1-c161112a23b4", _this.lang, "允许增加时间"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/8f066ec1-b02e-4336-83c1-c161112a23b4/placeHolder", _this.lang, ""),
                            "control": { "id": "8f066ec1-b02e-4336-83c1-c161112a23b4", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "d2838fb7-5905-4db2-ab05-5e0065eaa552",
                            "labelCode": "MomBy1",
                            "code": "MomBy1",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/d2838fb7-5905-4db2-ab05-5e0065eaa552", _this.lang, "备用字段1"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/d2838fb7-5905-4db2-ab05-5e0065eaa552/placeHolder", _this.lang, ""),
                            "control": { "id": "d2838fb7-5905-4db2-ab05-5e0065eaa552", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "0faf9783-04fd-4c6b-bf79-58b4b9526185",
                            "labelCode": "MomBy2",
                            "code": "MomBy2",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/0faf9783-04fd-4c6b-bf79-58b4b9526185", _this.lang, "备用字段2"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/0faf9783-04fd-4c6b-bf79-58b4b9526185/placeHolder", _this.lang, ""),
                            "control": { "id": "0faf9783-04fd-4c6b-bf79-58b4b9526185", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "842e17c0-badb-4bd9-b7d1-c3664a152e9e",
                            "labelCode": "MomBy3",
                            "code": "MomBy3",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/842e17c0-badb-4bd9-b7d1-c3664a152e9e", _this.lang, "备用字段3"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/842e17c0-badb-4bd9-b7d1-c3664a152e9e/placeHolder", _this.lang, ""),
                            "control": { "id": "842e17c0-badb-4bd9-b7d1-c3664a152e9e", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "c6ab09a9-68b6-4d54-9f27-35567e917edf",
                            "labelCode": "MomBy4",
                            "code": "MomBy4",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/c6ab09a9-68b6-4d54-9f27-35567e917edf", _this.lang, "备用字段4"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/c6ab09a9-68b6-4d54-9f27-35567e917edf/placeHolder", _this.lang, ""),
                            "control": { "id": "c6ab09a9-68b6-4d54-9f27-35567e917edf", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "8adbb3b2-c8da-4319-933c-10d353bb8493",
                            "labelCode": "MomBy5",
                            "code": "MomBy5",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/8adbb3b2-c8da-4319-933c-10d353bb8493", _this.lang, "备用字段5"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/8adbb3b2-c8da-4319-933c-10d353bb8493/placeHolder", _this.lang, ""),
                            "control": { "id": "8adbb3b2-c8da-4319-933c-10d353bb8493", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "6b4a97fd-da30-496a-a955-4a31ae865960",
                            "labelCode": "MomBy6",
                            "code": "MomBy6",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/6b4a97fd-da30-496a-a955-4a31ae865960", _this.lang, "备用字段6"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/6b4a97fd-da30-496a-a955-4a31ae865960/placeHolder", _this.lang, ""),
                            "control": { "id": "6b4a97fd-da30-496a-a955-4a31ae865960", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "e6eac122-e16b-490b-9e08-14f04cb9cc01",
                            "labelCode": "MomBy7",
                            "code": "MomBy7",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/e6eac122-e16b-490b-9e08-14f04cb9cc01", _this.lang, "备用字段7"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/e6eac122-e16b-490b-9e08-14f04cb9cc01/placeHolder", _this.lang, ""),
                            "control": { "id": "e6eac122-e16b-490b-9e08-14f04cb9cc01", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "83c31f02-3287-4842-b236-de869ef80681",
                            "labelCode": "MomBy8",
                            "code": "MomBy8",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/83c31f02-3287-4842-b236-de869ef80681", _this.lang, "备用字段8"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/83c31f02-3287-4842-b236-de869ef80681/placeHolder", _this.lang, ""),
                            "control": { "id": "83c31f02-3287-4842-b236-de869ef80681", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "d776b1d0-5d6d-436d-ac92-43edef4d9a26",
                            "labelCode": "MomBy9",
                            "code": "MomBy9",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/d776b1d0-5d6d-436d-ac92-43edef4d9a26", _this.lang, "备用字段9"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/d776b1d0-5d6d-436d-ac92-43edef4d9a26/placeHolder", _this.lang, ""),
                            "control": { "id": "d776b1d0-5d6d-436d-ac92-43edef4d9a26", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "06f4559e-b421-45c9-9631-5a2eeb77f3ab",
                            "labelCode": "MomBy10",
                            "code": "MomBy10",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/06f4559e-b421-45c9-9631-5a2eeb77f3ab", _this.lang, "备用字段10"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/06f4559e-b421-45c9-9631-5a2eeb77f3ab/placeHolder", _this.lang, ""),
                            "control": { "id": "06f4559e-b421-45c9-9631-5a2eeb77f3ab", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "24bbcdb8-cbd0-415b-b9b5-2dd85c02e3d8",
                            "labelCode": "MomCreateEdit.CreatedBy",
                            "code": "CreatedBy",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-cbd0-415b-b9b5-2dd85c02e3d8", _this.lang, "创建人"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", _this.lang, ""),
                            "control": { "id": "24bbcdb8-cbd0-415b-b9b5-2dd85c02e3d8", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "24bbcdb8-1961-459e-8e08-c613ea144d1c",
                            "labelCode": "MomCreateEdit.CreatedOn",
                            "code": "CreatedOn",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-1961-459e-8e08-c613ea144d1c", _this.lang, "创建时间"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-1961-459e-8e08-c613ea144d1c/placeHolder", _this.lang, ""),
                            "control": { "id": "24bbcdb8-1961-459e-8e08-c613ea144d1c", "controltype": "date", "require": false, "format": "yyyy-MM-dd", "weekSelect": false, "startFieldCode": "CreatedOn", "endFieldCode": "CreatedOn" }
                        },
                        {
                            "id": "24bbcdb8-db7d-4441-a911-2d11ca7e8a44",
                            "labelCode": "MomCreateEdit.LastChangedBy",
                            "code": "LastChangedBy",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-db7d-4441-a911-2d11ca7e8a44", _this.lang, "最后修改人"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-db7d-4441-a911-2d11ca7e8a44/placeHolder", _this.lang, ""),
                            "control": { "id": "24bbcdb8-db7d-4441-a911-2d11ca7e8a44", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "24bbcdb8-495b-4f29-a8fa-30644dd72fe6",
                            "labelCode": "MomCreateEdit.LastChangedOn",
                            "code": "LastChangedOn",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-495b-4f29-a8fa-30644dd72fe6", _this.lang, "最后修改时间"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-495b-4f29-a8fa-30644dd72fe6/placeHolder", _this.lang, ""),
                            "control": { "id": "24bbcdb8-495b-4f29-a8fa-30644dd72fe6", "controltype": "date", "require": false, "format": "yyyy-MM-dd", "weekSelect": false, "startFieldCode": "LastChangedOn", "endFieldCode": "LastChangedOn" }
                        },
                        {
                            "id": "f203ece6-f12c-4383-82ad-97ca458418b7",
                            "labelCode": "MomDataState",
                            "code": "MomDataState",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7", _this.lang, "数据状态(0:有效，1:无效)"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7/placeHolder", _this.lang, ""),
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
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7/control/enumValues/true", _this.lang, "true")
                                    },
                                    {
                                        "value": "false",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7/control/enumValues/false", _this.lang, "false")
                                    }
                                ]
                            }
                        },
                        {
                            "id": "68098d8f-b69e-456b-b560-46bdb5a89de4",
                            "labelCode": "MomState",
                            "code": "MomState",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4", _this.lang, "状态"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/placeHolder", _this.lang, ""),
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
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/control/enumValues/true", _this.lang, "停用")
                                    },
                                    {
                                        "value": "false",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/control/enumValues/false", _this.lang, "启用")
                                    }
                                ]
                            }
                        },
                        {
                            "id": "28bc5c73-5ae7-4b8b-9078-6727bd2db7b3",
                            "labelCode": "MomWorkshop.MomWorkshop",
                            "code": "MomWorkshop",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/28bc5c73-5ae7-4b8b-9078-6727bd2db7b3", _this.lang, "所属工厂"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/28bc5c73-5ae7-4b8b-9078-6727bd2db7b3/placeHolder", _this.lang, ""),
                            "control": {
                                "controltype": "combolist-help",
                                "require": false,
                                "uri": "DgYjyheatTreatment.momWorkshop",
                                "textField": "momFactoryName",
                                "valueField": "id",
                                "idField": "id",
                                "helpId": "c7ab86fb-5953-4c35-8784-81648d7ed9a9",
                                "displayType": "List",
                                "loadTreeDataType": 'default',
                                "enableFullTree": false,
                                "editable": false,
                                "singleSelect": true,
                                "pageSize": 20,
                                "pageList": "10,20,30,50",
                                "expandLevel": -1,
                                "context": {
                                    "enableExtendLoadMethod": true
                                }
                            }
                        },
                        {
                            "id": "c2abfc0a-34ab-4ff2-a835-4452730fba82",
                            "labelCode": "MomCoolingType",
                            "code": "MomCoolingType",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/c2abfc0a-34ab-4ff2-a835-4452730fba82", _this.lang, "冷却方式"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/c2abfc0a-34ab-4ff2-a835-4452730fba82/placeHolder", _this.lang, ""),
                            "control": { "id": "c2abfc0a-34ab-4ff2-a835-4452730fba82", "controltype": "text", "require": false, "modalConfig": { "modalCmp": null, "mapFields": null, "showHeader": true, "title": "", "showCloseButton": true, "showMaxButton": true, "width": 800, "height": 600, "showFooterButtons": true, "footerButtons": [] } }
                        }
                    ];
                    _this.presetFieldConfigsqueryscheme1 = [
                        {
                            "id": "10e3eb94-db78-4aed-8d2d-2c7cfc995b57",
                            "labelCode": "MomHeatNumber",
                            "code": "MomHeatNumber",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/10e3eb94-db78-4aed-8d2d-2c7cfc995b57", _this.lang, "热处理典卡号"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/10e3eb94-db78-4aed-8d2d-2c7cfc995b57/placeHolder", _this.lang, ""),
                            "control": { "id": "10e3eb94-db78-4aed-8d2d-2c7cfc995b57", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "d04b14ec-17d5-4661-9005-6da2fd30fea2",
                            "labelCode": "MomMaterial",
                            "code": "MomMaterial",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/d04b14ec-17d5-4661-9005-6da2fd30fea2", _this.lang, "材质"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/d04b14ec-17d5-4661-9005-6da2fd30fea2/placeHolder", _this.lang, ""),
                            "control": { "id": "d04b14ec-17d5-4661-9005-6da2fd30fea2", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "68098d8f-b69e-456b-b560-46bdb5a89de4",
                            "labelCode": "MomState",
                            "code": "MomState",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4", _this.lang, "状态"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/placeHolder", _this.lang, ""),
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
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/control/enumValues/true", _this.lang, "停用")
                                    },
                                    {
                                        "value": "false",
                                        "name": _this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/control/enumValues/false", _this.lang, "启用")
                                    }
                                ]
                            }
                        },
                        {
                            "id": "24bbcdb8-db7d-4441-a911-2d11ca7e8a44",
                            "labelCode": "MomCreateEdit.LastChangedBy",
                            "code": "LastChangedBy",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-db7d-4441-a911-2d11ca7e8a44", _this.lang, "最后修改人"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-db7d-4441-a911-2d11ca7e8a44/placeHolder", _this.lang, ""),
                            "control": { "id": "24bbcdb8-db7d-4441-a911-2d11ca7e8a44", "controltype": "text", "require": false, "className": "" }
                        },
                        {
                            "id": "28bc5c73-5ae7-4b8b-9078-6727bd2db7b3",
                            "labelCode": "MomWorkshop.MomWorkshop",
                            "code": "MomWorkshop",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/28bc5c73-5ae7-4b8b-9078-6727bd2db7b3", _this.lang, "所属工厂"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/28bc5c73-5ae7-4b8b-9078-6727bd2db7b3/placeHolder", _this.lang, ""),
                            "control": {
                                "controltype": "combolist-help",
                                "require": false,
                                "uri": "DgYjyheatTreatment.momWorkshop",
                                "textField": "momFactoryName",
                                "valueField": "id",
                                "idField": "id",
                                "helpId": "c7ab86fb-5953-4c35-8784-81648d7ed9a9",
                                "displayType": "List",
                                "loadTreeDataType": 'default',
                                "enableFullTree": false,
                                "editable": false,
                                "singleSelect": true,
                                "pageSize": 20,
                                "pageList": "10,20,30,50",
                                "expandLevel": -1,
                                "context": {
                                    "enableExtendLoadMethod": true
                                }
                            }
                        },
                        {
                            "id": "c2abfc0a-34ab-4ff2-a835-4452730fba82",
                            "labelCode": "MomCoolingType",
                            "code": "MomCoolingType",
                            "name": _this.langService.transform("QueryScheme/query-scheme-1/c2abfc0a-34ab-4ff2-a835-4452730fba82", _this.lang, "冷却方式"),
                            "placeHolder": _this.langService.transform("QueryScheme/query-scheme-1/c2abfc0a-34ab-4ff2-a835-4452730fba82/placeHolder", _this.lang, ""),
                            "control": { "id": "c2abfc0a-34ab-4ff2-a835-4452730fba82", "controltype": "text", "require": false, "modalConfig": { "modalCmp": null, "mapFields": null, "showHeader": true, "title": "", "showCloseButton": true, "showMaxButton": true, "width": 800, "height": 600, "showFooterButtons": true, "footerButtons": [] } }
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
                        token: 'DgYjyheatTreatmentZFrom-DgYjyheatTreatmentTFrom-456442945',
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
                            { provide: Repository, useExisting: DgYjyheatTreatmentRepository },
                            LangService,
                            { provide: NAMESPACE, useValue: '' },
                            { provide: ServerSideToken, useClass: BefLookupRestService },
                            { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
                            { provide: Form, useClass: RootViewmodelForm },
                            { provide: StateMachine, useClass: RootViewmodelStateMachine },
                            { provide: UIState, useClass: RootViewmodelUIState },
                            DgYjyheatTreatmentZFromFrmControllerService,
                            FrameworkSessionService,
                            UriService,
                            { provide: FORM_METADATA_ID_TOKEN, useValue: '489d19bc-50b1-4ddd-aafc-ac9e616419ac' },
                            DgYjyheatTreatmentProxy,
                            DgYjyheatTreatmentRepository,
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
                            { provide: FORM_ID, useValue: "b851985c-87f1-4b35-a666-137b30d1e844" },
                            { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
                            { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
                            { provide: FARRIS_FORM_COMPONENTS, useValue: ɵ1$4 },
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
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelselectOpenTk1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelstopdata1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopendata1Handler, multi: true },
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
            var DgYjyheatTreatmentZFromRoutingModule = /** @class */ (function () {
                function DgYjyheatTreatmentZFromRoutingModule() {
                }
                DgYjyheatTreatmentZFromRoutingModule = __decorate([
                    NgModule({
                        imports: [
                            RouterModule.forChild(routes)
                        ],
                        exports: [
                            RouterModule
                        ]
                    })
                ], DgYjyheatTreatmentZFromRoutingModule);
                return DgYjyheatTreatmentZFromRoutingModule;
            }());

            var ɵ0$6 = { type: 'string' };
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
                                    "resourceId": "momHeatNumber_10e3eb94_jh20",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momHeatNumber_10e3eb94_jh20",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momHeatNumber",
                                        "fullPath": "MomHeatNumber",
                                        "isExpression": false,
                                        "value": "momHeatNumber"
                                    },
                                    "dataField": "momHeatNumber",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "热处理典卡号",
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
                                    "resourceId": "momWorkshop_MomWorkshop_MomFactoryName_722b7c94_px8j",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momWorkshop_MomWorkshop_MomFactoryName_722b7c94_px8j",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momWorkshop_MomWorkshop_MomFactoryName",
                                        "fullPath": "MomWorkshop.MomWorkshop_MomFactoryName",
                                        "isExpression": false,
                                        "value": "momWorkshop_MomWorkshop_MomFactoryName"
                                    },
                                    "dataField": "momWorkshop.momWorkshop_MomFactoryName",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "工厂名称",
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
                                    "resourceId": "momPage_30f6236c_xya7",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momPage_30f6236c_xya7",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momPage",
                                        "fullPath": "MomPage",
                                        "isExpression": false,
                                        "value": "momPage"
                                    },
                                    "dataField": "momPage",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "页数",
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
                                    "resourceId": "momMaterial_d04b14ec_9dqh",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momMaterial_d04b14ec_9dqh",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momMaterial",
                                        "fullPath": "MomMaterial",
                                        "isExpression": false,
                                        "value": "momMaterial"
                                    },
                                    "dataField": "momMaterial",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "材质",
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
                                    "resourceId": "momInStoveTemp_53f9997a_gjhn",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momInStoveTemp_53f9997a_gjhn",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momInStoveTemp",
                                        "fullPath": "MomInStoveTemp",
                                        "isExpression": false,
                                        "value": "momInStoveTemp"
                                    },
                                    "dataField": "momInStoveTemp",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "入炉温度",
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
                                    "resourceId": "momInterrogSpeed_04b76c59_8h77",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momInterrogSpeed_04b76c59_8h77",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momInterrogSpeed",
                                        "fullPath": "MomInterrogSpeed",
                                        "isExpression": false,
                                        "value": "momInterrogSpeed"
                                    },
                                    "dataField": "momInterrogSpeed",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "升温速度",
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
                                    "resourceId": "momHeatPreservation_e1e18960_oecc",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momHeatPreservation_e1e18960_oecc",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momHeatPreservation",
                                        "fullPath": "MomHeatPreservation",
                                        "isExpression": false,
                                        "value": "momHeatPreservation"
                                    },
                                    "dataField": "momHeatPreservation",
                                    "dataType": "number",
                                    "multiLanguage": false,
                                    "caption": "保温温度",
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
                                        "type": "number",
                                        "precision": 0,
                                        "thousand": ",",
                                        "decimal": "."
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momHoldingTime_5e3202f1_wj4b",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momHoldingTime_5e3202f1_wj4b",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momHoldingTime",
                                        "fullPath": "MomHoldingTime",
                                        "isExpression": false,
                                        "value": "momHoldingTime"
                                    },
                                    "dataField": "momHoldingTime",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "保温时间",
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
                                    "resourceId": "momCoolingRate_6f579b70_6zrt",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momCoolingRate_6f579b70_6zrt",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momCoolingRate",
                                        "fullPath": "MomCoolingRate",
                                        "isExpression": false,
                                        "value": "momCoolingRate"
                                    },
                                    "dataField": "momCoolingRate",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "降温速度",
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
                                    "resourceId": "momCoolingType_c2abfc0a_jd9e",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momCoolingType_c2abfc0a_jd9e",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momCoolingType",
                                        "fullPath": "MomCoolingType",
                                        "isExpression": false,
                                        "value": "momCoolingType"
                                    },
                                    "dataField": "momCoolingType",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "冷却方式",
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
                                    "resourceId": "momOutStoveTemp_d60ee12d_kv03",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momOutStoveTemp_d60ee12d_kv03",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momOutStoveTemp",
                                        "fullPath": "MomOutStoveTemp",
                                        "isExpression": false,
                                        "value": "momOutStoveTemp"
                                    },
                                    "dataField": "momOutStoveTemp",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "出炉温度",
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
                                    "resourceId": "momUpperLimit_3d0bbc27_8njn",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momUpperLimit_3d0bbc27_8njn",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momUpperLimit",
                                        "fullPath": "MomUpperLimit",
                                        "isExpression": false,
                                        "value": "momUpperLimit"
                                    },
                                    "dataField": "momUpperLimit",
                                    "dataType": "number",
                                    "multiLanguage": false,
                                    "caption": "上限温度",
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
                                        "type": "number",
                                        "precision": 0,
                                        "thousand": ",",
                                        "decimal": "."
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momLowerLimit_4d41dbb3_vfoz",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momLowerLimit_4d41dbb3_vfoz",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momLowerLimit",
                                        "fullPath": "MomLowerLimit",
                                        "isExpression": false,
                                        "value": "momLowerLimit"
                                    },
                                    "dataField": "momLowerLimit",
                                    "dataType": "number",
                                    "multiLanguage": false,
                                    "caption": "下限温度",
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
                                        "type": "number",
                                        "precision": 0,
                                        "thousand": ",",
                                        "decimal": "."
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momAddTime_8f066ec1_hwj8",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momAddTime_8f066ec1_hwj8",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momAddTime",
                                        "fullPath": "MomAddTime",
                                        "isExpression": false,
                                        "value": "momAddTime"
                                    },
                                    "dataField": "momAddTime",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "允许增加时间",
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
                                    "resourceId": "momState_68098d8f_ij7w",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momState_68098d8f_ij7w",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momState",
                                        "fullPath": "MomState",
                                        "isExpression": false,
                                        "value": "momState"
                                    },
                                    "dataField": "momState",
                                    "dataType": "boolean",
                                    "multiLanguage": false,
                                    "caption": "状态",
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
                                    "updateOn": "change",
                                    "formatter": {
                                        "type": "boolean",
                                        "trueText": "停用",
                                        "falseText": "启用"
                                    }
                                },
                                {
                                    "type": "GridField",
                                    "resourceId": "momNotes_b6b04d67_rzxw",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momNotes_b6b04d67_rzxw",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "momNotes",
                                        "fullPath": "MomNotes",
                                        "isExpression": false,
                                        "value": "momNotes"
                                    },
                                    "dataField": "momNotes",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "备注",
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
                                    "resourceId": "momCreateEdit_LastChangedBy_24bbcdb8_5jf1",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momCreateEdit_LastChangedBy_24bbcdb8_5jf1",
                                    "size": {
                                        "width": 180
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
                                    "resourceId": "momCreateEdit_LastChangedOn_24bbcdb8_ea53",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "momCreateEdit_LastChangedOn_24bbcdb8_ea53",
                                    "size": {
                                        "width": 180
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
                                    "resourceId": "mompdfFile_FileName_78ef666a_uas0",
                                    "visible": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": true
                                    },
                                    "id": "mompdfFile_FileName_78ef666a_uas0",
                                    "size": {
                                        "width": 180
                                    },
                                    "readonly": {
                                        "useQuote": false,
                                        "isExpression": false,
                                        "value": false
                                    },
                                    "binding": {
                                        "type": "Form",
                                        "path": "mompdfFile_FileName",
                                        "fullPath": "MompdfFile.FileName",
                                        "isExpression": false,
                                        "value": "mompdfFile_FileName"
                                    },
                                    "dataField": "mompdfFile.fileName",
                                    "dataType": "string",
                                    "multiLanguage": false,
                                    "caption": "附件名称",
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
                DataGridComponentViewmodel.prototype.datagridcomponentviewmodelstopdata1 = function (commandParam) { return; };
                DataGridComponentViewmodel.prototype.datagridcomponentviewmodelopendata1 = function (commandParam) { return; };
                DataGridComponentViewmodel.prototype.datagridcomponentviewmodelLoad1 = function (commandParam) { return; };
                DataGridComponentViewmodel.prototype.datagridOpenDialog1 = function (commandParam) { return; };
                DataGridComponentViewmodel.prototype.datagridUploadAndUpdateRow1 = function (commandParam) { return; };
                DataGridComponentViewmodel.prototype.datagridPreviewByAttachmentInfoFieldPath1 = function (commandParam) { return; };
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
                __decorate([
                    NgCommand({
                        name: 'datagridcomponentviewmodelstopdata1',
                        params: {}
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], DataGridComponentViewmodel.prototype, "datagridcomponentviewmodelstopdata1", null);
                __decorate([
                    NgCommand({
                        name: 'datagridcomponentviewmodelopendata1',
                        params: {}
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], DataGridComponentViewmodel.prototype, "datagridcomponentviewmodelopendata1", null);
                __decorate([
                    NgCommand({
                        name: 'datagridcomponentviewmodelLoad1',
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
                ], DataGridComponentViewmodel.prototype, "datagridcomponentviewmodelLoad1", null);
                __decorate([
                    NgCommand({
                        name: 'datagridOpenDialog1',
                        params: {
                            config: '{"width":"1200","height":"800","title":"","cancelChanges":true}',
                            modalId: 'modalcontainer_9456',
                            params: '{"action":"LoadAndView1"}'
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
                ], DataGridComponentViewmodel.prototype, "datagridOpenDialog1", null);
                __decorate([
                    NgCommand({
                        name: 'datagridUploadAndUpdateRow1',
                        params: {
                            attachmentInfoFieldPath: '{DATA~/#{data-grid-component}/mompdfFile}',
                            rootDirId: 'default-root',
                            subDirName: '',
                            fileType: '',
                            id: '{DATA~/#{data-grid-component}/id}'
                        },
                        paramDescriptions: {
                            attachmentInfoFieldPath: { type: 'string' },
                            rootDirId: { type: 'string' },
                            subDirName: { type: 'string' },
                            fileType: { type: 'string' },
                            id: ɵ0$6
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], DataGridComponentViewmodel.prototype, "datagridUploadAndUpdateRow1", null);
                __decorate([
                    NgCommand({
                        name: 'datagridPreviewByAttachmentInfoFieldPath1',
                        params: {
                            attachmentInfoFieldPath: '/mompdfFile',
                            rootDirId: 'default-root',
                            ids: '{DATA~/#{data-grid-component}/id}'
                        },
                        paramDescriptions: {
                            attachmentInfoFieldPath: { type: 'string' },
                            rootDirId: { type: 'string' },
                            ids: { type: '' }
                        }
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [Object]),
                    __metadata("design:returntype", Observable)
                ], DataGridComponentViewmodel.prototype, "datagridPreviewByAttachmentInfoFieldPath1", null);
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
                        id: 'momHeatNumber',
                        name: "{{momHeatNumber_10e3eb94_jh20}}",
                        binding: 'momHeatNumber',
                        updateOn: 'blur',
                        defaultI18nValue: '热处理典卡号',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momHeatNumber", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momPage',
                        name: "{{momPage_30f6236c_xya7}}",
                        binding: 'momPage',
                        updateOn: 'blur',
                        defaultI18nValue: '页数',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momPage", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momMaterial',
                        name: "{{momMaterial_d04b14ec_9dqh}}",
                        binding: 'momMaterial',
                        updateOn: 'blur',
                        defaultI18nValue: '材质',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momMaterial", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momHeatPreservation',
                        name: "{{momHeatPreservation_e1e18960_oecc}}",
                        binding: 'momHeatPreservation',
                        updateOn: 'blur',
                        defaultI18nValue: '保温温度',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momHeatPreservation", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momUpperLimit',
                        name: "{{momUpperLimit_3d0bbc27_8njn}}",
                        binding: 'momUpperLimit',
                        updateOn: 'blur',
                        defaultI18nValue: '上限温度',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momUpperLimit", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momLowerLimit',
                        name: "{{momLowerLimit_4d41dbb3_vfoz}}",
                        binding: 'momLowerLimit',
                        updateOn: 'blur',
                        defaultI18nValue: '下限温度',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momLowerLimit", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momNotes',
                        name: "{{momNotes_b6b04d67_rzxw}}",
                        binding: 'momNotes',
                        updateOn: 'blur',
                        defaultI18nValue: '备注',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momNotes", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momAddTime',
                        name: "{{momAddTime_8f066ec1_hwj8}}",
                        binding: 'momAddTime',
                        updateOn: 'blur',
                        defaultI18nValue: '允许增加时间',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momAddTime", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momState',
                        name: "{{momState_68098d8f_ij7w}}",
                        binding: 'momState',
                        updateOn: 'change',
                        defaultI18nValue: '状态',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momState", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momCreateEdit.lastChangedBy',
                        name: "{{momCreateEdit_LastChangedBy_24bbcdb8_5jf1}}",
                        binding: 'momCreateEdit.lastChangedBy',
                        updateOn: 'blur',
                        defaultI18nValue: '最后修改人',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momCreateEdit_LastChangedBy", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momCreateEdit.lastChangedOn',
                        name: "{{momCreateEdit_LastChangedOn_24bbcdb8_ea53}}",
                        binding: 'momCreateEdit.lastChangedOn',
                        updateOn: 'blur',
                        valueConverter: new DateConverter('yyyy-MM-dd'),
                        defaultI18nValue: '最后修改时间',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momCreateEdit_LastChangedOn", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momWorkshop.momWorkshop_MomFactoryName',
                        name: "{{momWorkshop_MomWorkshop_MomFactoryName_722b7c94_px8j}}",
                        binding: 'momWorkshop.momWorkshop_MomFactoryName',
                        updateOn: 'blur',
                        defaultI18nValue: '工厂名称',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momWorkshop_MomWorkshop_MomFactoryName", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momInStoveTemp',
                        name: "{{momInStoveTemp_53f9997a_gjhn}}",
                        binding: 'momInStoveTemp',
                        updateOn: 'blur',
                        defaultI18nValue: '入炉温度',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momInStoveTemp", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momInterrogSpeed',
                        name: "{{momInterrogSpeed_04b76c59_8h77}}",
                        binding: 'momInterrogSpeed',
                        updateOn: 'blur',
                        defaultI18nValue: '升温速度',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momInterrogSpeed", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momHoldingTime',
                        name: "{{momHoldingTime_5e3202f1_wj4b}}",
                        binding: 'momHoldingTime',
                        updateOn: 'blur',
                        defaultI18nValue: '保温时间',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momHoldingTime", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momCoolingRate',
                        name: "{{momCoolingRate_6f579b70_6zrt}}",
                        binding: 'momCoolingRate',
                        updateOn: 'blur',
                        defaultI18nValue: '降温速度',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momCoolingRate", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momCoolingType',
                        name: "{{momCoolingType_c2abfc0a_jd9e}}",
                        binding: 'momCoolingType',
                        updateOn: 'blur',
                        defaultI18nValue: '冷却方式',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momCoolingType", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momOutStoveTemp',
                        name: "{{momOutStoveTemp_d60ee12d_kv03}}",
                        binding: 'momOutStoveTemp',
                        updateOn: 'blur',
                        defaultI18nValue: '出炉温度',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "momOutStoveTemp", void 0);
                __decorate([
                    NgFormControl({
                        id: 'mompdfFile.fileName',
                        name: "{{mompdfFile_FileName_78ef666a_uas0}}",
                        binding: 'mompdfFile.fileName',
                        updateOn: 'blur',
                        defaultI18nValue: '附件名称',
                    }),
                    __metadata("design:type", FormControl)
                ], DataGridComponentViewmodelForm.prototype, "mompdfFile_FileName", void 0);
                DataGridComponentViewmodelForm = __decorate([
                    Injectable(),
                    NgValidateForm({
                        formGroupName: '热处理典卡维护',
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

            var datagridcomponentviewmodelstopdata1Handler = /** @class */ (function (_super) {
                __extends(datagridcomponentviewmodelstopdata1Handler, _super);
                function datagridcomponentviewmodelstopdata1Handler(_DgYjyheatTreatmentZFromFrmControllerService1) {
                    var _this = _super.call(this) || this;
                    _this._DgYjyheatTreatmentZFromFrmControllerService1 = _DgYjyheatTreatmentZFromFrmControllerService1;
                    return _this;
                }
                datagridcomponentviewmodelstopdata1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('stopdata', function (context) {
                        var args = [];
                        return _this.invoke(_this._DgYjyheatTreatmentZFromFrmControllerService1, 'stopdata', args, context);
                    });
                };
                datagridcomponentviewmodelstopdata1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'datagridcomponentviewmodelstopdata1'
                    }),
                    __metadata("design:paramtypes", [DgYjyheatTreatmentZFromFrmControllerService])
                ], datagridcomponentviewmodelstopdata1Handler);
                return datagridcomponentviewmodelstopdata1Handler;
            }(CommandHandler));

            var datagridcomponentviewmodelopendata1Handler = /** @class */ (function (_super) {
                __extends(datagridcomponentviewmodelopendata1Handler, _super);
                function datagridcomponentviewmodelopendata1Handler(_DgYjyheatTreatmentZFromFrmControllerService1) {
                    var _this = _super.call(this) || this;
                    _this._DgYjyheatTreatmentZFromFrmControllerService1 = _DgYjyheatTreatmentZFromFrmControllerService1;
                    return _this;
                }
                datagridcomponentviewmodelopendata1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('opendata', function (context) {
                        var args = [];
                        return _this.invoke(_this._DgYjyheatTreatmentZFromFrmControllerService1, 'opendata', args, context);
                    });
                };
                datagridcomponentviewmodelopendata1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'datagridcomponentviewmodelopendata1'
                    }),
                    __metadata("design:paramtypes", [DgYjyheatTreatmentZFromFrmControllerService])
                ], datagridcomponentviewmodelopendata1Handler);
                return datagridcomponentviewmodelopendata1Handler;
            }(CommandHandler));

            var datagridcomponentviewmodelLoad1Handler = /** @class */ (function (_super) {
                __extends(datagridcomponentviewmodelLoad1Handler, _super);
                function datagridcomponentviewmodelLoad1Handler(_ChangeItemService1, _ListDataService1) {
                    var _this = _super.call(this) || this;
                    _this._ChangeItemService1 = _ChangeItemService1;
                    _this._ListDataService1 = _ListDataService1;
                    return _this;
                }
                datagridcomponentviewmodelLoad1Handler.prototype.schedule = function () {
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
                datagridcomponentviewmodelLoad1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'datagridcomponentviewmodelLoad1'
                    }),
                    __metadata("design:paramtypes", [ChangeItemService,
                        ListDataService])
                ], datagridcomponentviewmodelLoad1Handler);
                return datagridcomponentviewmodelLoad1Handler;
            }(CommandHandler));

            var datagridOpenDialog1Handler = /** @class */ (function (_super) {
                __extends(datagridOpenDialog1Handler, _super);
                function datagridOpenDialog1Handler(_DialogService1) {
                    var _this = _super.call(this) || this;
                    _this._DialogService1 = _DialogService1;
                    return _this;
                }
                datagridOpenDialog1Handler.prototype.schedule = function () {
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
                datagridOpenDialog1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'datagridOpenDialog1'
                    }),
                    __metadata("design:paramtypes", [DialogService])
                ], datagridOpenDialog1Handler);
                return datagridOpenDialog1Handler;
            }(CommandHandler));

            var datagridUploadAndUpdateRow1Handler = /** @class */ (function (_super) {
                __extends(datagridUploadAndUpdateRow1Handler, _super);
                function datagridUploadAndUpdateRow1Handler(_AttachmentService1) {
                    var _this = _super.call(this) || this;
                    _this._AttachmentService1 = _AttachmentService1;
                    return _this;
                }
                datagridUploadAndUpdateRow1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('uploadAndUpdateRow', function (context) {
                        var args = [
                            '{COMMAND~/params/attachmentInfoFieldPath}',
                            '{COMMAND~/params/rootDirId}',
                            '{COMMAND~/params/subDirName}',
                            '{COMMAND~/params/fileType}',
                            '{COMMAND~/params/id}'
                        ];
                        return _this.invoke(_this._AttachmentService1, 'uploadAndUpdateRow', args, context);
                    });
                };
                datagridUploadAndUpdateRow1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'datagridUploadAndUpdateRow1'
                    }),
                    __metadata("design:paramtypes", [AttachmentService])
                ], datagridUploadAndUpdateRow1Handler);
                return datagridUploadAndUpdateRow1Handler;
            }(CommandHandler));

            var datagridPreviewByAttachmentInfoFieldPath1Handler = /** @class */ (function (_super) {
                __extends(datagridPreviewByAttachmentInfoFieldPath1Handler, _super);
                function datagridPreviewByAttachmentInfoFieldPath1Handler(_AttachmentService1) {
                    var _this = _super.call(this) || this;
                    _this._AttachmentService1 = _AttachmentService1;
                    return _this;
                }
                datagridPreviewByAttachmentInfoFieldPath1Handler.prototype.schedule = function () {
                    var _this = this;
                    this.addTask('previewByAttachmentInfoFieldPath', function (context) {
                        var args = [
                            '{COMMAND~/params/attachmentInfoFieldPath}',
                            '{COMMAND~/params/rootDirId}',
                            '{COMMAND~/params/ids}'
                        ];
                        return _this.invoke(_this._AttachmentService1, 'previewByAttachmentInfoFieldPath', args, context);
                    });
                };
                datagridPreviewByAttachmentInfoFieldPath1Handler = __decorate([
                    Injectable(),
                    NgCommandHandler({
                        commandName: 'datagridPreviewByAttachmentInfoFieldPath1'
                    }),
                    __metadata("design:paramtypes", [AttachmentService])
                ], datagridPreviewByAttachmentInfoFieldPath1Handler);
                return datagridPreviewByAttachmentInfoFieldPath1Handler;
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
                                id: 'momHeatNumber_10e3eb94_jh20',
                                field: 'momHeatNumber',
                                width: 180,
                                title: this.langService.transform("momHeatNumber_10e3eb94_jh20", this.lang, "热处理典卡号"),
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
                                id: 'momWorkshop_MomWorkshop_MomFactoryName_722b7c94_px8j',
                                field: 'momWorkshop.momWorkshop_MomFactoryName',
                                width: 180,
                                title: this.langService.transform("momWorkshop_MomWorkshop_MomFactoryName_722b7c94_px8j", this.lang, "工厂名称"),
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
                                id: 'momPage_30f6236c_xya7',
                                field: 'momPage',
                                width: 180,
                                title: this.langService.transform("momPage_30f6236c_xya7", this.lang, "页数"),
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
                                id: 'momMaterial_d04b14ec_9dqh',
                                field: 'momMaterial',
                                width: 180,
                                title: this.langService.transform("momMaterial_d04b14ec_9dqh", this.lang, "材质"),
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
                                id: 'momInStoveTemp_53f9997a_gjhn',
                                field: 'momInStoveTemp',
                                width: 180,
                                title: this.langService.transform("momInStoveTemp_53f9997a_gjhn", this.lang, "入炉温度"),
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
                                id: 'momInterrogSpeed_04b76c59_8h77',
                                field: 'momInterrogSpeed',
                                width: 180,
                                title: this.langService.transform("momInterrogSpeed_04b76c59_8h77", this.lang, "升温速度"),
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
                                id: 'momHeatPreservation_e1e18960_oecc',
                                field: 'momHeatPreservation',
                                width: 180,
                                title: this.langService.transform("momHeatPreservation_e1e18960_oecc", this.lang, "保温温度"),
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
                                formatter: { "type": "number", "options": { "precision": 0, "thousand": ",", "decimal": "." } }
                            },
                            {
                                id: 'momHoldingTime_5e3202f1_wj4b',
                                field: 'momHoldingTime',
                                width: 180,
                                title: this.langService.transform("momHoldingTime_5e3202f1_wj4b", this.lang, "保温时间"),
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
                                id: 'momCoolingRate_6f579b70_6zrt',
                                field: 'momCoolingRate',
                                width: 180,
                                title: this.langService.transform("momCoolingRate_6f579b70_6zrt", this.lang, "降温速度"),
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
                                id: 'momCoolingType_c2abfc0a_jd9e',
                                field: 'momCoolingType',
                                width: 180,
                                title: this.langService.transform("momCoolingType_c2abfc0a_jd9e", this.lang, "冷却方式"),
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
                                id: 'momOutStoveTemp_d60ee12d_kv03',
                                field: 'momOutStoveTemp',
                                width: 180,
                                title: this.langService.transform("momOutStoveTemp_d60ee12d_kv03", this.lang, "出炉温度"),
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
                                id: 'momUpperLimit_3d0bbc27_8njn',
                                field: 'momUpperLimit',
                                width: 180,
                                title: this.langService.transform("momUpperLimit_3d0bbc27_8njn", this.lang, "上限温度"),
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
                                formatter: { "type": "number", "options": { "precision": 0, "thousand": ",", "decimal": "." } }
                            },
                            {
                                id: 'momLowerLimit_4d41dbb3_vfoz',
                                field: 'momLowerLimit',
                                width: 180,
                                title: this.langService.transform("momLowerLimit_4d41dbb3_vfoz", this.lang, "下限温度"),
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
                                formatter: { "type": "number", "options": { "precision": 0, "thousand": ",", "decimal": "." } }
                            },
                            {
                                id: 'momAddTime_8f066ec1_hwj8',
                                field: 'momAddTime',
                                width: 180,
                                title: this.langService.transform("momAddTime_8f066ec1_hwj8", this.lang, "允许增加时间"),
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
                                id: 'momState_68098d8f_ij7w',
                                field: 'momState',
                                width: 180,
                                title: this.langService.transform("momState_68098d8f_ij7w", this.lang, "状态"),
                                dataType: 'boolean',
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
                                    "type": "boolean",
                                    "options": {
                                        "trueText": this.langService.transform("GridField/momState_68098d8f_ij7w/formatter/trueText", this.lang, "停用"),
                                        "falseText": this.langService.transform("GridField/momState_68098d8f_ij7w/formatter/falseText", this.lang, "启用"),
                                    }
                                }
                            },
                            {
                                id: 'momNotes_b6b04d67_rzxw',
                                field: 'momNotes',
                                width: 180,
                                title: this.langService.transform("momNotes_b6b04d67_rzxw", this.lang, "备注"),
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
                                id: 'momCreateEdit_LastChangedBy_24bbcdb8_5jf1',
                                field: 'momCreateEdit.lastChangedBy',
                                width: 180,
                                title: this.langService.transform("momCreateEdit_LastChangedBy_24bbcdb8_5jf1", this.lang, "最后修改人"),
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
                                id: 'momCreateEdit_LastChangedOn_24bbcdb8_ea53',
                                field: 'momCreateEdit.lastChangedOn',
                                width: 180,
                                title: this.langService.transform("momCreateEdit_LastChangedOn_24bbcdb8_ea53", this.lang, "最后修改时间"),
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
                                id: 'mompdfFile_FileName_78ef666a_uas0',
                                field: 'mompdfFile.fileName',
                                width: 180,
                                title: this.langService.transform("mompdfFile_FileName_78ef666a_uas0", this.lang, "附件名称"),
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
                                id: 'dataGrid_caozuolie',
                                width: 200,
                                title: this.langService.transform("DataGrid/dataGrid/OperateColumn", this.lang, "操作"),
                                dataType: 'string',
                                template: this.dataGridmanageTemplate,
                                align: 'center',
                                halign: 'center',
                                isMultilingualField: false,
                                fixed: 'right',
                                visible: function () { return true; },
                                filter: false,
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
                    ViewChild('dataGridmanageTemplate'),
                    __metadata("design:type", TemplateRef)
                ], DataGridComponent.prototype, "dataGridmanageTemplate", void 0);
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
                            { provide: Repository, useExisting: DgYjyheatTreatmentRepository },
                            LangService,
                            { provide: NAMESPACE, useValue: '' },
                            { provide: ServerSideToken, useClass: BefLookupRestService },
                            { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
                            { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
                            { provide: Form, useClass: DataGridComponentViewmodelForm },
                            { provide: UIState, useClass: DataGridComponentViewmodelUIState },
                            DgYjyheatTreatmentZFromFrmControllerService,
                            { provide: ViewModel, useClass: DataGridComponentViewmodel },
                            { provide: EXCEPTION_HANDLER, useValue: null },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: ChangePage1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: datagridcomponentviewmodelstopdata1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: datagridcomponentviewmodelopendata1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: datagridcomponentviewmodelLoad1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: datagridOpenDialog1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: datagridUploadAndUpdateRow1Handler, multi: true },
                            { provide: COMMAND_HANDLERS_TOKEN, useClass: datagridPreviewByAttachmentInfoFieldPath1Handler, multi: true },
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
                    component: Modalcontainer0549dgyjyheattreatmenttfromRootComponent,
                    children: [],
                    resolve: {
                        'translate': Modalcontainer0549dgyjyheattreatmenttfromTranslateResolveService
                    }
                }
            ];
            var Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromRoutingModule = /** @class */ (function () {
                function Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromRoutingModule() {
                }
                Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromRoutingModule = __decorate([
                    NgModule({
                        imports: [
                            RouterModule.forChild(routes$1)
                        ],
                        exports: [
                            RouterModule
                        ]
                    })
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromRoutingModule);
                return Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromRoutingModule;
            }());

            var Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodel = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodel, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodel() {
                    var _this = _super !== null && _super.apply(this, arguments) || this;
                    _this.bindingPath = '/';
                    _this.dom = {};
                    return _this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodel = __decorate([
                    Injectable()
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodel);
                return Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodel;
            }(ViewModel));

            var Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                __decorate([
                    NgFormControl({
                        id: 'momHeatNumber_0ce9dbb5_sy0i',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_momHeatNumber_0ce9dbb5_sy0i}}",
                        binding: 'momHeatNumber',
                        updateOn: 'blur',
                        defaultI18nValue: '热处理典卡号',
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
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "momHeatNumber", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momPage_11be0055_7p0u',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_momPage_11be0055_7p0u}}",
                        binding: 'momPage',
                        updateOn: 'blur',
                        defaultI18nValue: '页数',
                        validRules: [
                            {
                                type: 'matches',
                                constraints: [''],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "momPage", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momMaterial_b1fe3831_n4yj',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_momMaterial_b1fe3831_n4yj}}",
                        binding: 'momMaterial',
                        updateOn: 'blur',
                        defaultI18nValue: '材质',
                        validRules: [
                            {
                                type: 'matches',
                                constraints: [''],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "momMaterial", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momHeatPreservation_0797d3ec_y2dg',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_momHeatPreservation_0797d3ec_y2dg}}",
                        binding: 'momHeatPreservation',
                        updateOn: 'blur',
                        defaultI18nValue: '保温温度',
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "momHeatPreservation", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momUpperLimit_85003dff_5w40',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_momUpperLimit_85003dff_5w40}}",
                        binding: 'momUpperLimit',
                        updateOn: 'blur',
                        defaultI18nValue: '上限温度',
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "momUpperLimit", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momLowerLimit_c2298afb_ie24',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_momLowerLimit_c2298afb_ie24}}",
                        binding: 'momLowerLimit',
                        updateOn: 'blur',
                        defaultI18nValue: '下限温度',
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "momLowerLimit", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momAddTime_e9216e7c_2szl',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_momAddTime_e9216e7c_2szl}}",
                        binding: 'momAddTime',
                        updateOn: 'blur',
                        defaultI18nValue: '允许增加时间',
                        validRules: [
                            {
                                type: 'matches',
                                constraints: ['^[1-9]\\d*$'],
                                message: '只能填入正整数',
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "momAddTime", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn}}",
                        binding: 'momWorkshop.momWorkshop_MomFactoryName',
                        updateOn: 'blur',
                        defaultI18nValue: '工厂名称',
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "momWorkshop_MomWorkshop_MomFactoryName", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momInStoveTemp_38e2c512_p5j3',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_momInStoveTemp_38e2c512_p5j3}}",
                        binding: 'momInStoveTemp',
                        updateOn: 'blur',
                        defaultI18nValue: '入炉温度',
                        validRules: [
                            {
                                type: 'matches',
                                constraints: [''],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "momInStoveTemp", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momInterrogSpeed_9cd741b8_g85v',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_momInterrogSpeed_9cd741b8_g85v}}",
                        binding: 'momInterrogSpeed',
                        updateOn: 'blur',
                        defaultI18nValue: '升温速度',
                        validRules: [
                            {
                                type: 'matches',
                                constraints: [''],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "momInterrogSpeed", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momHoldingTime_22c11620_9ztb',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_momHoldingTime_22c11620_9ztb}}",
                        binding: 'momHoldingTime',
                        updateOn: 'blur',
                        defaultI18nValue: '保温时间',
                        validRules: [
                            {
                                type: 'matches',
                                constraints: [''],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "momHoldingTime", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momCoolingRate_e99389d8_afja',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_momCoolingRate_e99389d8_afja}}",
                        binding: 'momCoolingRate',
                        updateOn: 'blur',
                        defaultI18nValue: '降温速度',
                        validRules: [
                            {
                                type: 'matches',
                                constraints: [''],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "momCoolingRate", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momCoolingType_6ccbad9a_22sk',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_momCoolingType_6ccbad9a_22sk}}",
                        binding: 'momCoolingType',
                        updateOn: 'blur',
                        defaultI18nValue: '冷却方式',
                        validRules: [
                            {
                                type: 'matches',
                                constraints: [''],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "momCoolingType", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momOutStoveTemp_4bf3905f_76in',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_momOutStoveTemp_4bf3905f_76in}}",
                        binding: 'momOutStoveTemp',
                        updateOn: 'blur',
                        defaultI18nValue: '出炉温度',
                        validRules: [
                            {
                                type: 'matches',
                                constraints: [''],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "momOutStoveTemp", void 0);
                __decorate([
                    NgFormControl({
                        id: 'momNotes_1a936b51_379v',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_momNotes_1a936b51_379v}}",
                        binding: 'momNotes',
                        updateOn: 'blur',
                        defaultI18nValue: '备注',
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "momNotes", void 0);
                __decorate([
                    NgFormControl({
                        id: 'mompdfFile_FileName_9ea9650f_3qrl',
                        name: "{{modalcontainer_0549_dgyjyheattreatmenttfrom_mompdfFile_FileName_9ea9650f_3qrl}}",
                        binding: 'mompdfFile.fileName',
                        updateOn: 'blur',
                        defaultI18nValue: '附件名称',
                        validRules: [
                            {
                                type: 'matches',
                                constraints: [''],
                            }
                        ]
                    }),
                    __metadata("design:type", FormControl)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm.prototype, "mompdfFile_FileName", void 0);
                Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm = __decorate([
                    Injectable(),
                    NgValidateForm({
                        formGroupName: '热处理典卡维护',
                        enableValidate: true
                    }),
                    Injectable()
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm);
                return Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm;
            }(Form));

            var Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelUIState = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelUIState, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelUIState() {
                    return _super !== null && _super.apply(this, arguments) || this;
                }
                Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelUIState = __decorate([
                    Injectable()
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelUIState);
                return Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelUIState;
            }(UIState));

            var Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent = /** @class */ (function (_super) {
                __extends(Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent, _super);
                function Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent(wizardSer, keybindingService, langService, route, router, rootElement, localizationService, frmI18nSettingService, focusInvalidService, componentManagerService, sanitizer, injector) {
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
                    _this.SectionbasicformsectionMainTitle = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_Section/basic-form-section/mainTitle", _this.lang, "基本信息");
                    _this.SectionbasicformsectionSubTitle = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_Section/basic-form-section/subTitle", _this.lang, "");
                    _this.LookupEditmomWorkshopMomWorkshopMomFactoryNameda8996605wsnDialogTitle = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn/dialogTitle", _this.lang, "");
                    _this.momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn_PlaceHolder = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn/placeHolder", _this.lang, "");
                    _this.momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsnQuickSelect = {
                        "enable": false,
                        "showItemsCount": 10,
                        "showMore": true
                    };
                    _this.momHeatPreservation_0797d3ec_y2dg_PlaceHolder = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_NumericBox/momHeatPreservation_0797d3ec_y2dg/placeHolder", _this.lang, "");
                    _this.momHeatPreservation0797d3ecY2dgTextOptions = {
                        "type": "number",
                        "useThousands": true,
                        "precision": 0,
                    };
                    _this.momLowerLimit_c2298afb_ie24_PlaceHolder = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_NumericBox/momLowerLimit_c2298afb_ie24/placeHolder", _this.lang, "");
                    _this.momLowerLimitC2298afbIe24TextOptions = {
                        "type": "number",
                        "useThousands": true,
                        "precision": 0,
                    };
                    _this.momUpperLimit_85003dff_5w40_PlaceHolder = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_NumericBox/momUpperLimit_85003dff_5w40/placeHolder", _this.lang, "");
                    _this.momUpperLimit85003dff5w40TextOptions = {
                        "type": "number",
                        "useThousands": true,
                        "precision": 0,
                    };
                    _this.momHeatNumber_0ce9dbb5_sy0i_PlaceHolder = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momHeatNumber_0ce9dbb5_sy0i/placeHolder", _this.lang, "");
                    _this.momPage_11be0055_7p0u_PlaceHolder = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momPage_11be0055_7p0u/placeHolder", _this.lang, "XXX/XXX");
                    _this.momMaterial_b1fe3831_n4yj_PlaceHolder = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momMaterial_b1fe3831_n4yj/placeHolder", _this.lang, "");
                    _this.momAddTime_e9216e7c_2szl_PlaceHolder = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momAddTime_e9216e7c_2szl/placeHolder", _this.lang, "");
                    _this.momInStoveTemp_38e2c512_p5j3_PlaceHolder = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momInStoveTemp_38e2c512_p5j3/placeHolder", _this.lang, "");
                    _this.momInterrogSpeed_9cd741b8_g85v_PlaceHolder = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momInterrogSpeed_9cd741b8_g85v/placeHolder", _this.lang, "");
                    _this.momHoldingTime_22c11620_9ztb_PlaceHolder = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momHoldingTime_22c11620_9ztb/placeHolder", _this.lang, "");
                    _this.momCoolingRate_e99389d8_afja_PlaceHolder = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momCoolingRate_e99389d8_afja/placeHolder", _this.lang, "");
                    _this.momCoolingType_6ccbad9a_22sk_PlaceHolder = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momCoolingType_6ccbad9a_22sk/placeHolder", _this.lang, "");
                    _this.momOutStoveTemp_4bf3905f_76in_PlaceHolder = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momOutStoveTemp_4bf3905f_76in/placeHolder", _this.lang, "");
                    _this.mompdfFile_FileName_9ea9650f_3qrl_PlaceHolder = _this.langService.transform("modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/mompdfFile_FileName_9ea9650f_3qrl/placeHolder", _this.lang, "");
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
                Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent.prototype.ngOnInit = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent.prototype.ngAfterViewInit = function () {
                    _super.prototype.ngAfterViewInit.call(this);
                    this.componentManagerService.appendControl('momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn', this.momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn);
                };
                Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent.prototype.ngOnDestroy = function () {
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
                Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent.prototype.handleSizeChange = function (size) {
                    this.size = size;
                };
                Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent.prototype.onFormLoad = function () {
                };
                __decorate([
                    ViewChild('momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn'),
                    __metadata("design:type", LookupGridComponent)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent.prototype, "momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn", void 0);
                __decorate([
                    HostBinding('class'),
                    __metadata("design:type", Object)
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent.prototype, "cls", void 0);
                Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent = __decorate([
                    Component({
                        selector: 'app-basicformcomponent',
                        templateUrl: './basicformcomponent.html',
                        styleUrls: ['./basicformcomponent.scss'],
                        providers: [
                            FARRIS_DEVKIT_FRAME_PROVIDERS,
                            FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
                            { provide: FRAME_ID, useValue: 'DgYjyheatTreatmentTFrom-605t-component_dgyjyheattreatmenttfrom_basic-form-component' },
                            { provide: BindingData, useClass: BindingData },
                            { provide: Repository, useExisting: Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentRepository },
                            Modalcontainer0549dgyjyheattreatmenttfromLangService,
                            { provide: NAMESPACE, useValue: 'DgYjyheatTreatmentTFrom-605t-component_dgyjyheattreatmenttfrom' },
                            { provide: ServerSideToken, useClass: BefLookupRestService },
                            { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
                            { provide: Form, useClass: Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm },
                            { provide: UIState, useClass: Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelUIState },
                            { provide: ViewModel, useClass: Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodel },
                            { provide: EXCEPTION_HANDLER, useValue: null },
                        ]
                    }),
                    __metadata("design:paramtypes", [WizardService,
                        KeybindingService,
                        Modalcontainer0549dgyjyheattreatmenttfromLangService,
                        ActivatedRoute,
                        Router,
                        ElementRef,
                        LocalizationService,
                        FrmI18nSettingService,
                        FocusInvalidService,
                        ComponentManagerService,
                        DomSanitizer,
                        Injector])
                ], Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent);
                return Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent;
            }(FrameComponent));

            var Modalcontainer0549dgyjyheattreatmenttfromJitMissingTranslationHandler = /** @class */ (function () {
                function Modalcontainer0549dgyjyheattreatmenttfromJitMissingTranslationHandler() {
                }
                Modalcontainer0549dgyjyheattreatmenttfromJitMissingTranslationHandler.prototype.handle = function (params) {
                    return "JitI18nDefaultValue";
                };
                return Modalcontainer0549dgyjyheattreatmenttfromJitMissingTranslationHandler;
            }());
            var ɵ0$7 = (createTranslateLoader$1), ɵ1$5 = localStorage.getItem('languageCode') || 'zh-CHS', ɵ2$3 = function () { return window.location.protocol + "//" + window.location.hostname + ":" + window.location.port; };
            var Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromModule = /** @class */ (function () {
                function Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromModule(trans) {
                    this.trans = trans;
                }
                Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromModule = __decorate([
                    NgModule({
                        exports: [
                            Modalcontainer0549dgyjyheattreatmenttfromRootComponent
                        ],
                        bootstrap: [
                            Modalcontainer0549dgyjyheattreatmenttfromRootComponent
                        ],
                        entryComponents: [
                            Modalcontainer0549dgyjyheattreatmenttfromRootComponent
                        ],
                        declarations: [
                            Modalcontainer0549dgyjyheattreatmenttfromLangPipe,
                            Modalcontainer0549dgyjyheattreatmenttfromSafeHtmlPipe,
                            Modalcontainer0549dgyjyheattreatmenttfromRootComponent,
                            Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent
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
                                missingTranslationHandler: { provide: MissingTranslationHandler, useClass: Modalcontainer0549dgyjyheattreatmenttfromJitMissingTranslationHandler }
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
                            Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromRoutingModule,
                        ],
                        providers: [
                            { provide: LOCALE_ID, useValue: ɵ1$5 },
                            Modalcontainer0549dgyjyheattreatmenttfromTranslateResolveService,
                            FARRIS_DEVKIT_APP_PROVIDERS,
                            FrameworkVariableService,
                            FrmI18nSettingService,
                            FileViewerService,
                            { provide: FORM_PATH_TOKEN, useValue: '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheattreatmenttfrom/' },
                            { provide: BE_SERVER_URI_TOKEN, useFactory: ɵ2$3 }
                        ]
                    }),
                    __metadata("design:paramtypes", [Modalcontainer0549dgyjyheattreatmenttfromTranslateResolveService])
                ], Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromModule);
                return Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromModule;
            }());
            function createTranslateLoader$1(http) {
                return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheattreatmenttfrom/i18n/', '.json');
            }

            var JitMissingTranslationHandler = /** @class */ (function () {
                function JitMissingTranslationHandler() {
                }
                JitMissingTranslationHandler.prototype.handle = function (params) {
                    return "JitI18nDefaultValue";
                };
                return JitMissingTranslationHandler;
            }());
            var ɵ0$8 = (createTranslateLoader$2), ɵ1$6 = localStorage.getItem('languageCode') || 'zh-CHS', ɵ2$4 = function () { return window.location.protocol + "//" + window.location.hostname + ":" + window.location.port; };
            var DgYjyheatTreatmentZFromModule = /** @class */ (function () {
                function DgYjyheatTreatmentZFromModule(trans) {
                    this.trans = trans;
                }
                DgYjyheatTreatmentZFromModule = __decorate([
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
                                    useFactory: ɵ0$8,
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
                            DgYjyheatTreatmentZFromRoutingModule,
                            Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromModule,
                        ],
                        providers: [
                            { provide: LOCALE_ID, useValue: ɵ1$6 },
                            TranslateResolveService,
                            FARRIS_DEVKIT_APP_PROVIDERS,
                            FrameworkVariableService,
                            FrmI18nSettingService,
                            FileViewerService,
                            { provide: FORM_PATH_TOKEN, useValue: '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheattreatmentzfrom/' },
                            { provide: BE_SERVER_URI_TOKEN, useFactory: ɵ2$4 }
                        ]
                    }),
                    __metadata("design:paramtypes", [TranslateResolveService])
                ], DgYjyheatTreatmentZFromModule);
                return DgYjyheatTreatmentZFromModule;
            }());
            function createTranslateLoader$2(http) {
                return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheattreatmentzfrom/i18n/', '.json');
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
                } return ad; }, View_DatagridComponent_0, RenderType_DatagridComponent)), ɵprd(4608, null, DatagridSmartFilterService, DatagridSmartFilterService, []), ɵprd(512, null, DatagridFacadeService, DatagridFacadeService, [HttpClient]), ɵprd(512, null, DatagridService, DatagridService, []), ɵdid(4, 6275072, [[1, 4], ["dataGridDataGrid", 4]], 1, DatagridComponent, [ChangeDetectorRef, ElementRef, Injector, NgZone, DatagridFacadeService, DatagridService, ApplicationRef, DomSanitizer, Renderer2], { id: [0, "id"], autoHeight: [1, "autoHeight"], maxHeight: [2, "maxHeight"], showBorder: [3, "showBorder"], striped: [4, "striped"], headerWrap: [5, "headerWrap"], footerHeight: [6, "footerHeight"], footerDataFrom: [7, "footerDataFrom"], footerPosition: [8, "footerPosition"], rowHeight: [9, "rowHeight"], fit: [10, "fit"], fitColumns: [11, "fitColumns"], autoFitColumns: [12, "autoFitColumns"], scrollBarShowMode: [13, "scrollBarShowMode"], showLineNumber: [14, "showLineNumber"], lineNumberTitle: [15, "lineNumberTitle"], lineNumberWidth: [16, "lineNumberWidth"], lockPagination: [17, "lockPagination"], pagination: [18, "pagination"], pageList: [19, "pageList"], pageSize: [20, "pageSize"], showPageList: [21, "showPageList"], showGotoInput: [22, "showGotoInput"], multiSelect: [23, "multiSelect"], showCheckbox: [24, "showCheckbox"], showAllCheckbox: [25, "showAllCheckbox"], checkOnSelect: [26, "checkOnSelect"], selectOnCheck: [27, "selectOnCheck"], selectionMode: [28, "selectionMode"], keepSelect: [29, "keepSelect"], useBlankWhenDataIsEmpty: [30, "useBlankWhenDataIsEmpty"], emptyDataHeight: [31, "emptyDataHeight"], fields: [32, "fields"], nowrap: [33, "nowrap"], virtualized: [34, "virtualized"], virtualizedAsyncLoad: [35, "virtualizedAsyncLoad"], editMode: [36, "editMode"], enableEditCellStyle: [37, "enableEditCellStyle"], selectOnEditing: [38, "selectOnEditing"], enableDragColumn: [39, "enableDragColumn"], expandGroupRows: [40, "expandGroupRows"], groupSummaryPosition: [41, "groupSummaryPosition"], showGroupColumn: [42, "showGroupColumn"], showRowGroupPanel: [43, "showRowGroupPanel"], AutoColumnWidthUseDblclick: [44, "AutoColumnWidthUseDblclick"], mergeCell: [45, "mergeCell"], enableSimpleMode: [46, "enableSimpleMode"], enableScheme: [47, "enableScheme"], enableSetMultiHeaders: [48, "enableSetMultiHeaders"], showConfirmWhenSchemeChanged: [49, "showConfirmWhenSchemeChanged"], clearSelectionsWhenDataIsEmpty: [50, "clearSelectionsWhenDataIsEmpty"], enableContextMenu: [51, "enableContextMenu"], enableHighlightCell: [52, "enableHighlightCell"] }, { pageSizeChanged: "pageSizeChanged", pageChanged: "pageChanged", filterChanged: "filterChanged", selectChanged: "selectChanged", unSelect: "unSelect", scrollYLoad: "scrollYLoad", checkedChange: "checkedChange" }), ɵqud(603979776, 10, { dgColumns: 1 }), ɵpad(6, 5), ɵdid(7, 737280, null, 0, FarrisDatagridUseBindingDataDirective, [BindingData, ViewModel, DatagridComponent], null, null), ɵdid(8, 737280, null, 0, EditableDirective, [BindingData, ViewModel, DatagridComponent, DateTimeHelperService, Injector, RuntimeStateService, DialogService$1, NgZone], { gridEditable: [0, "gridEditable"], disableGroupOnEditing: [1, "disableGroupOnEditing"] }, null), ɵdid(9, 147456, null, 0, FarrisDataGridEndEditDirective, [AppContext, DatagridComponent], null, null), ɵdid(10, 16384, null, 0, FarrisDataGridRemoteSummaryDirective, [ViewModel, DatagridComponent], { remoteSummaryCommand: [0, "remoteSummaryCommand"] }, null), ɵdid(11, 4407296, null, 0, DatagridComponentRefDirective, [Injector, DatagridComponent, ElementRef, FrameContext], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_3 = "dataGrid"; var currVal_4 = false; var currVal_5 = 300; var currVal_6 = false; var currVal_7 = true; var currVal_8 = false; var currVal_9 = 29; var currVal_10 = "client"; var currVal_11 = "bottom"; var currVal_12 = 30; var currVal_13 = true; var currVal_14 = false; var currVal_15 = false; var currVal_16 = "auto"; var currVal_17 = false; var currVal_18 = _co.dataGridlineNumberTitle; var currVal_19 = 36; var currVal_20 = (_co.viewModel.stateMachine && _co.viewModel.stateMachine["editable"]); var currVal_21 = true; var currVal_22 = _ck(_v, 6, 0, 10, 20, 30, 50, 100); var currVal_23 = 20; var currVal_24 = false; var currVal_25 = false; var currVal_26 = true; var currVal_27 = true; var currVal_28 = true; var currVal_29 = false; var currVal_30 = false; var currVal_31 = "default"; var currVal_32 = true; var currVal_33 = false; var currVal_34 = 36; var currVal_35 = _co.viewModel.dataGridColumns; var currVal_36 = true; var currVal_37 = false; var currVal_38 = false; var currVal_39 = "cell"; var currVal_40 = false; var currVal_41 = false; var currVal_42 = false; var currVal_43 = true; var currVal_44 = "groupFooterRow"; var currVal_45 = true; var currVal_46 = false; var currVal_47 = true; var currVal_48 = false; var currVal_49 = false; var currVal_50 = false; var currVal_51 = false; var currVal_52 = false; var currVal_53 = true; var currVal_54 = false; var currVal_55 = false; _ck(_v, 4, 1, [currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21, currVal_22, currVal_23, currVal_24, currVal_25, currVal_26, currVal_27, currVal_28, currVal_29, currVal_30, currVal_31, currVal_32, currVal_33, currVal_34, currVal_35, currVal_36, currVal_37, currVal_38, currVal_39, currVal_40, currVal_41, currVal_42, currVal_43, currVal_44, currVal_45, currVal_46, currVal_47, currVal_48, currVal_49, currVal_50, currVal_51, currVal_52, currVal_53, currVal_54, currVal_55]); _ck(_v, 7, 0); var currVal_56 = (_co.viewModel.stateMachine && _co.viewModel.stateMachine["editable"]); var currVal_57 = true; _ck(_v, 8, 0, currVal_56, currVal_57); var currVal_58 = ""; _ck(_v, 10, 0, currVal_58); _ck(_v, 11, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 4).pos; var currVal_1 = ɵnov(_v, 4).hostCls; var currVal_2 = ɵnov(_v, 4).autoHeightCls; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2); }); }
            function View_DataGridComponent_1(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 12, "farris-section", [["class", "f-section-grid f-section-in-managelist"], ["id", "data-grid-section"], ["sectionRef", ""]], [[2, "f-section", null], [2, "f-section-maximize", null], [2, "f-section-fill", null], [2, "f-section-accordion", null], [2, "f-state-collapse", null], [2, "f-section-custom-accordion", null]], null, null, View_FarrisSectionComponent_0, RenderType_FarrisSectionComponent)), ɵdid(1, 245760, null, 7, FarrisSectionComponent, [[2, Injector]], { mainTitle: [0, "mainTitle"], subTitle: [1, "subTitle"], showHeader: [2, "showHeader"], enableMaximize: [3, "enableMaximize"], enableAccordion: [4, "enableAccordion"], fill: [5, "fill"], expandStatus: [6, "expandStatus"], index: [7, "index"] }, null), ɵqud(335544320, 3, { headerDirective: 0 }), ɵqud(335544320, 4, { headerTitleDirective: 0 }), ɵqud(335544320, 5, { headerContentDirective: 0 }), ɵqud(335544320, 6, { headerToolbarDirective: 0 }), ɵqud(335544320, 7, { extendDirective: 0 }), ɵqud(335544320, 8, { contentDirective: 0 }), ɵqud(335544320, 9, { viewChangeDirective: 0 }), ɵdid(9, 4407296, null, 0, SectionComponentRefDirective, [Injector, FarrisSectionComponent, ElementRef, FrameContext], null, null), (_l()(), ɵeld(10, 0, null, 0, 2, "div", [["class", "f-utils-fill"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_DataGridComponent_2)), ɵdid(12, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_6 = _co.SectiondatagridsectionMainTitle; var currVal_7 = _co.SectiondatagridsectionSubTitle; var currVal_8 = false; var currVal_9 = true; var currVal_10 = "default"; var currVal_11 = true; var currVal_12 = true; var currVal_13 = _co.index; _ck(_v, 1, 0, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13); _ck(_v, 9, 0); var currVal_14 = true; _ck(_v, 12, 0, currVal_14); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).baseCls; var currVal_1 = ɵnov(_v, 1).maxStatusCls; var currVal_2 = ɵnov(_v, 1).fillCls; var currVal_3 = ɵnov(_v, 1).enableAccordionCls; var currVal_4 = ɵnov(_v, 1).enableCollapseCls; var currVal_5 = ɵnov(_v, 1).enableCustomAccordionCls; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5); }); }
            function View_DataGridComponent_4(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "button", [["class", "btn-link btn ng-star-inserted"]], null, [[null, "click"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("click" === en)) {
                    var pd_0 = (_co.viewModel.datagridcomponentviewmodelstopdata1(_v.parent.context.$implicit) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, null, null)), (_l()(), ɵted(-1, null, ["\u505C\u7528"]))], null, null); }
            function View_DataGridComponent_5(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "button", [["class", "btn-link btn ng-star-inserted"]], null, [[null, "click"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("click" === en)) {
                    var pd_0 = (_co.viewModel.datagridcomponentviewmodelopendata1(_v.parent.context.$implicit) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, null, null)), (_l()(), ɵted(-1, null, ["\u542F\u7528"]))], null, null); }
            function View_DataGridComponent_3(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 8, "div", [["class", "f-btn-group "]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["\n\u00A0\u00A0\u00A0\u00A0"])), (_l()(), ɵeld(2, 0, null, null, 6, "div", [["class", "btn-group-sm btn-group f-btn-group-links"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_DataGridComponent_4)), ɵdid(4, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_DataGridComponent_5)), ɵdid(6, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(7, 0, null, null, 1, "button", [["class", "btn-link btn ng-star-inserted"]], null, [[null, "click"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("click" === en)) {
                    var pd_0 = (_co.viewModel.datagridPreviewByAttachmentInfoFieldPath1() !== false);
                    ad = (pd_0 && ad);
                } return ad; }, null, null)), (_l()(), ɵted(-1, null, ["\u6587\u4EF6\u9884\u89C8"]))], function (_ck, _v) { var currVal_0 = (_v.context.$implicit.rowData["momState"] == 0); _ck(_v, 4, 0, currVal_0); var currVal_1 = (_v.context.$implicit.rowData["momState"] == 1); _ck(_v, 6, 0, currVal_1); }, null); }
            function View_DataGridComponent_0(_l) { return ɵvid(0, [ɵqud(671088640, 1, { dataGridDataGrid: 0 }), ɵqud(402653184, 2, { dataGridmanageTemplate: 0 }), (_l()(), ɵand(16777216, null, null, 1, null, View_DataGridComponent_1)), ɵdid(3, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(0, [[2, 2], ["dataGridmanageTemplate", 2]], null, 0, null, View_DataGridComponent_3))], function (_ck, _v) { var currVal_0 = true; _ck(_v, 3, 0, currVal_0); }, null); }
            function View_DataGridComponent_Host_0(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 87, "app-datagridcomponent", [], [[8, "className", 0]], null, null, View_DataGridComponent_0, RenderType_DataGridComponent)), ɵprd(4608, null, ViewModel, DataGridComponentViewmodel, []), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, DgYjyheatTreatmentZFromFrmControllerService, DgYjyheatTreatmentZFromFrmControllerService, [CommandService, FrameContext, BeActionService, FormMessageService]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(5120, null, COMMAND_HANDLERS_TOKEN, function (p0_0, p1_0, p2_0, p3_0, p3_1, p4_0, p5_0, p6_0) { return [new ChangePage1Handler(p0_0), new datagridcomponentviewmodelstopdata1Handler(p1_0), new datagridcomponentviewmodelopendata1Handler(p2_0), new datagridcomponentviewmodelLoad1Handler(p3_0, p3_1), new datagridOpenDialog1Handler(p4_0), new datagridUploadAndUpdateRow1Handler(p5_0), new datagridPreviewByAttachmentInfoFieldPath1Handler(p6_0)]; }, [CommandService, DgYjyheatTreatmentZFromFrmControllerService, DgYjyheatTreatmentZFromFrmControllerService, ChangeItemService, ListDataService, DialogService, AttachmentService, AttachmentService]), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, GRID_SETTINGS_HTTP, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, Form, DataGridComponentViewmodelForm, []), ɵprd(4608, null, UIState, DataGridComponentViewmodelUIState, []), ɵprd(512, null, LangService, LangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(2048, null, Repository, null, [DgYjyheatTreatmentRepository]), ɵprd(131584, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(512, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(512, null, FormControlService, FormControlService, []), ɵprd(512, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(512, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵdid(84, 4440064, null, 0, DataGridComponent, [WizardService, KeybindingService, LangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FocusInvalidService, CommonUtils, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "data-grid-component", []), ɵprd(256, null, NAMESPACE, "", []), ɵprd(256, null, EXCEPTION_HANDLER, null, [])], function (_ck, _v) { _ck(_v, 84, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 84).cls; _ck(_v, 0, 0, currVal_0); }); }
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
                } return ad; }, View_QuerySolutionComponent_0, RenderType_QuerySolutionComponent)), ɵprd(512, null, ConvertorService, ConvertorService, []), ɵprd(512, null, ɵa$2, ɵa$2, [HttpClient]), ɵprd(512, null, ɵb$2, ɵb$2, []), ɵdid(4, 770048, null, 0, QuerySolutionComponent, [NotifyService, ComponentFactoryResolver, Injector, BsModalService, ConvertorService, SolutionService, ɵa$2, ɵb$2, LocaleService], { fieldConfigs: [0, "fieldConfigs"], presetQuerySolutionName: [1, "presetQuerySolutionName"], presetFieldConfigs: [2, "presetFieldConfigs"], isDisabled: [3, "isDisabled"], formId: [4, "formId"], isFold: [5, "isFold"], isControlInline: [6, "isControlInline"], showCompleteLabel: [7, "showCompleteLabel"], enableInitQuery: [8, "enableInitQuery"], enableHistory: [9, "enableHistory"], filterText: [10, "filterText"] }, { queryEmitter: "queryEmitter" }), ɵdid(5, 16384, null, 0, FarrisQuerySolutionEventBindDirective, [Injector, QuerySolutionComponent, FrameContext], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_1 = _co.fieldConfigsqueryscheme1; var currVal_2 = _co.QuerySolutionqueryscheme1; var currVal_3 = _co.presetFieldConfigsqueryscheme1; var currVal_4 = false; var currVal_5 = "DgYjyheatTreatmentZFrom"; var currVal_6 = !true; var currVal_7 = true; var currVal_8 = false; var currVal_9 = false; var currVal_10 = false; var currVal_11 = _co.filterTextqueryscheme1; _ck(_v, 4, 1, [currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10, currVal_11]); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 4).cls; _ck(_v, 0, 0, currVal_0); }); }
            function View_RootComponent_2(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "farris-section", [["class", "f-section-scheme f-section-in-managelist"], ["id", "query-scheme-section"], ["sectionRef", ""]], [[2, "f-section", null], [2, "f-section-maximize", null], [2, "f-section-fill", null], [2, "f-section-accordion", null], [2, "f-state-collapse", null], [2, "f-section-custom-accordion", null]], null, null, View_FarrisSectionComponent_0, RenderType_FarrisSectionComponent)), ɵdid(1, 245760, null, 7, FarrisSectionComponent, [[2, Injector]], { mainTitle: [0, "mainTitle"], subTitle: [1, "subTitle"], showHeader: [2, "showHeader"], enableMaximize: [3, "enableMaximize"], enableAccordion: [4, "enableAccordion"], fill: [5, "fill"], expandStatus: [6, "expandStatus"], index: [7, "index"] }, null), ɵqud(335544320, 1, { headerDirective: 0 }), ɵqud(335544320, 2, { headerTitleDirective: 0 }), ɵqud(335544320, 3, { headerContentDirective: 0 }), ɵqud(335544320, 4, { headerToolbarDirective: 0 }), ɵqud(335544320, 5, { extendDirective: 0 }), ɵqud(335544320, 6, { contentDirective: 0 }), ɵqud(335544320, 7, { viewChangeDirective: 0 }), ɵdid(9, 4407296, null, 0, SectionComponentRefDirective, [Injector, FarrisSectionComponent, ElementRef, FrameContext], null, null), (_l()(), ɵand(16777216, null, 0, 1, null, View_RootComponent_3)), ɵdid(11, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_6 = _co.SectionqueryschemesectionMainTitle; var currVal_7 = _co.SectionqueryschemesectionSubTitle; var currVal_8 = false; var currVal_9 = false; var currVal_10 = "default"; var currVal_11 = false; var currVal_12 = true; var currVal_13 = _co.index; _ck(_v, 1, 0, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13); _ck(_v, 9, 0); var currVal_14 = true; _ck(_v, 11, 0, currVal_14); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).baseCls; var currVal_1 = ɵnov(_v, 1).maxStatusCls; var currVal_2 = ɵnov(_v, 1).fillCls; var currVal_3 = ɵnov(_v, 1).enableAccordionCls; var currVal_4 = ɵnov(_v, 1).enableCollapseCls; var currVal_5 = ɵnov(_v, 1).enableCustomAccordionCls; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5); }); }
            function View_RootComponent_6(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "div", [["class", "f-title"], ["id", "header-title-container"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 1, "span", [["class", "f-title-icon f-text-orna-manage"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 0, "i", [["class", "f-icon f-icon-page-title-administer"]], null, null, null, null, null)), (_l()(), ɵeld(3, 0, null, null, 2, "h4", [["class", "f-title-text"]], null, null, null, null, null)), (_l()(), ɵted(4, null, ["", ""])), ɵppd(5, 3)], null, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 4, 0, _ck(_v, 5, 0, ɵnov(_v.parent.parent.parent.parent, 0), "title", _co.lang, "\u70ED\u5904\u7406\u5178\u5361\u8868\u5355")); _ck(_v, 4, 0, currVal_0); }); }
            function View_RootComponent_7(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 3, "f-response-toolbar", [["class", "col-7 f-toolbar"], ["id", "page-header-toolbar"]], [[2, "f-response-toolbar", null], [2, "position-relative", null]], [[null, "rtClickEvent"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("rtClickEvent" === en)) {
                    var pd_0 = (_co.pageHeaderToolbarClickHandler($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_ResponseToolbarComponent_0, RenderType_ResponseToolbarComponent)), ɵdid(1, 13090816, [["responsebar", 4]], 0, ResponseToolbarComponent, [ElementRef, Renderer2, ChangeDetectorRef, LocaleService], { datas: [0, "datas"], btnState: [1, "btnState"], btnVisible: [2, "btnVisible"], buttonSize: [3, "buttonSize"], popDirection: [4, "popDirection"] }, { rtClickEvent: "rtClickEvent" }), ɵppd(2, 3), ɵppd(3, 3)], function (_ck, _v) { var _co = _v.component; var currVal_2 = _co.pageHeaderToolbarToolbarItems; var currVal_3 = ɵunv(_v, 1, 1, _ck(_v, 2, 0, ɵnov(_v.parent.parent.parent.parent, 1), _co.pageHeaderToolbarToolbarItemsStates, "page-header-toolbar", _co.tracker["page-header-toolbar"])); var currVal_4 = ɵunv(_v, 1, 2, _ck(_v, 3, 0, ɵnov(_v.parent.parent.parent.parent, 2), _co.pageHeaderToolbarToolbarItemsVisibleStates, "page-header-toolbar", _co.tracker["page-header-toolbar"])); var currVal_5 = "default"; var currVal_6 = "default"; _ck(_v, 1, 0, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).frtCls; var currVal_1 = ɵnov(_v, 1).prCls; _ck(_v, 0, 0, currVal_0, currVal_1); }); }
            function View_RootComponent_5(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 4, "div", [["class", "f-page-header-base"], ["id", "header-nav"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_6)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_7)), ɵdid(4, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); var currVal_1 = true; _ck(_v, 4, 0, currVal_1); }, null); }
            function View_RootComponent_4(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 2, "div", [["class", "f-page-header"], ["id", "page-header"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_5)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); }, null); }
            function View_RootComponent_8(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 88, "div", [["class", "f-page-main"], ["id", "page-main"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 87, "app-datagridcomponent", [], [[8, "className", 0]], null, null, View_DataGridComponent_0, RenderType_DataGridComponent)), ɵprd(4608, null, ViewModel, DataGridComponentViewmodel, []), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, DgYjyheatTreatmentZFromFrmControllerService, DgYjyheatTreatmentZFromFrmControllerService, [CommandService, FrameContext, BeActionService, FormMessageService]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(5120, null, COMMAND_HANDLERS_TOKEN, function (p0_0, p1_0, p2_0, p3_0, p3_1, p4_0, p5_0, p6_0) { return [new ChangePage1Handler(p0_0), new datagridcomponentviewmodelstopdata1Handler(p1_0), new datagridcomponentviewmodelopendata1Handler(p2_0), new datagridcomponentviewmodelLoad1Handler(p3_0, p3_1), new datagridOpenDialog1Handler(p4_0), new datagridUploadAndUpdateRow1Handler(p5_0), new datagridPreviewByAttachmentInfoFieldPath1Handler(p6_0)]; }, [CommandService, DgYjyheatTreatmentZFromFrmControllerService, DgYjyheatTreatmentZFromFrmControllerService, ChangeItemService, ListDataService, DialogService, AttachmentService, AttachmentService]), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, GRID_SETTINGS_HTTP, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, Form, DataGridComponentViewmodelForm, []), ɵprd(4608, null, UIState, DataGridComponentViewmodelUIState, []), ɵprd(512, null, LangService, LangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(2048, null, Repository, null, [DgYjyheatTreatmentRepository]), ɵprd(131584, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(512, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(512, null, FormControlService, FormControlService, []), ɵprd(512, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(512, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵdid(85, 4440064, null, 0, DataGridComponent, [WizardService, KeybindingService, LangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FocusInvalidService, CommonUtils, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "data-grid-component", []), ɵprd(256, null, NAMESPACE, "", []), ɵprd(256, null, EXCEPTION_HANDLER, null, [])], function (_ck, _v) { _ck(_v, 85, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 85).cls; _ck(_v, 1, 0, currVal_0); }); }
            function View_RootComponent_1(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 9, "div", [["class", "f-page f-page-is-managelist f-page-has-scheme"], ["id", "root-layout"]], [[2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "submit"], [null, "reset"]], function (_v, en, $event) { var ad = true; if (("submit" === en)) {
                    var pd_0 = (ɵnov(_v, 1).onSubmit($event) !== false);
                    ad = (pd_0 && ad);
                } if (("reset" === en)) {
                    var pd_1 = (ɵnov(_v, 1).onReset() !== false);
                    ad = (pd_1 && ad);
                } return ad; }, null, null)), ɵdid(1, 540672, null, 0, FormGroupDirective, [[8, null], [8, null]], { form: [0, "form"] }, null), ɵprd(2048, null, ControlContainer, null, [FormGroupDirective]), ɵdid(3, 16384, null, 0, NgControlStatusGroup, [[4, ControlContainer]], null, null), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_2)), ɵdid(5, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_4)), ɵdid(7, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_8)), ɵdid(9, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_7 = _co.viewModel.form; _ck(_v, 1, 0, currVal_7); var currVal_8 = true; _ck(_v, 5, 0, currVal_8); var currVal_9 = true; _ck(_v, 7, 0, currVal_9); var currVal_10 = true; _ck(_v, 9, 0, currVal_10); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 3).ngClassUntouched; var currVal_1 = ɵnov(_v, 3).ngClassTouched; var currVal_2 = ɵnov(_v, 3).ngClassPristine; var currVal_3 = ɵnov(_v, 3).ngClassDirty; var currVal_4 = ɵnov(_v, 3).ngClassValid; var currVal_5 = ɵnov(_v, 3).ngClassInvalid; var currVal_6 = ɵnov(_v, 3).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }); }
            function View_RootComponent_0(_l) { return ɵvid(0, [ɵpid(0, LangPipe, [TranslateService, HttpClient]), ɵpid(0, ToolbarUsabilityPipe, [Injector, FormElementRegistry, ViewRuleRegistry, FrameContext]), ɵpid(0, ToolbarVisibilityPipe, [Injector, FormElementRegistry, ViewRuleRegistry, FrameContext]), (_l()(), ɵand(16777216, null, null, 1, null, View_RootComponent_1)), ɵdid(4, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 4, 0, currVal_0); }, null); }
            function View_RootComponent_Host_0(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 141, "app-rootcomponent", [], [[8, "className", 0]], null, null, View_RootComponent_0, RenderType_RootComponent)), ɵprd(135680, null, DgYjyheatTreatmentRepository, DgYjyheatTreatmentRepository, [Injector]), ɵprd(6144, null, Repository, null, [DgYjyheatTreatmentRepository]), ɵprd(135680, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, ViewModel, RootViewmodel, []), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(135680, null, AppContext, AppContext, [[2, Injector], [2, AppContextManager], [3, AppContext]]), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, DgYjyheatTreatmentZFromFrmControllerService, DgYjyheatTreatmentZFromFrmControllerService, [CommandService, FrameContext, BeActionService, FormMessageService]), ɵprd(5120, null, COMMAND_HANDLERS_TOKEN, function (p0_0, p0_1, p1_0, p1_1, p2_0, p2_1, p3_0, p3_1, p4_0, p4_1, p4_2, p5_0, p5_1, p5_2, p6_0, p6_1, p7_0, p7_1, p8_0, p9_0, p10_0, p10_1, p11_0, p12_0, p13_0) { return [new Load1Handler(p0_0, p0_1), new Search1Handler(p1_0, p1_1), new RemoveRows1Handler(p2_0, p2_1), new Add1Handler(p3_0, p3_1), new View1Handler(p4_0, p4_1, p4_2), new Edit1Handler(p5_0, p5_1, p5_2), new Remove1Handler(p6_0, p6_1), new Filter1Handler(p7_0, p7_1), new rootviewmodelopenDialog1Handler(p8_0), new rootviewmodelopenDialog2Handler(p9_0), new rootviewmodelRemoveRows1Handler(p10_0, p10_1), new rootviewmodelselectOpenTk1Handler(p11_0), new rootviewmodelstopdata1Handler(p12_0), new rootviewmodelopendata1Handler(p13_0)]; }, [ChangeItemService, ListDataService, ListDataService, FilterService, DataGridService, ListDataService, NavigationMiddlewareService, NavigationService, NavigationMiddlewareService, DataCheckService, NavigationService, NavigationMiddlewareService, DataCheckService, NavigationService, DataGridService, ListDataService, ChangeItemService, ListDataService, DialogService, DialogService, DataGridService, ListDataService, DgYjyheatTreatmentZFromFrmControllerService, DgYjyheatTreatmentZFromFrmControllerService, DgYjyheatTreatmentZFromFrmControllerService]), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(4608, null, FormControlService, FormControlService, []), ɵprd(4608, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(4608, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, WFSubmiteService, WFSubmiteService, [Injector, ComponentFactoryResolver, BsModalService, [2, I18nService$1]]), ɵprd(4608, null, WFFlowchartService, WFFlowchartService, [MessagerService, Injector, ComponentFactoryResolver, BsModalService]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, CloudprintService, CloudprintService, [ɵa$1, ComponentFactoryResolver, ɵb$1, ɵc$1, Injector, ApplicationRef, NotifyService, AppService, [2, ɵl], BsModalService]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, FrameworkSessionService, FrameworkSessionService, [[2, SessionService]]), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, ComponentManagerService, ComponentManagerService, []), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(5120, null, RESOLVER_TOKEN, function (p0_0) { return [new EntityDependencyResolver(p0_0), new StateDependencyResolver(), new CommentDependencyResolver()]; }, [Repository]), ɵprd(4608, null, ResolverRegistry, ResolverRegistry, [Injector, [2, RESOLVER_TOKEN]]), ɵprd(4608, null, ResolveService, ResolveService, [Injector, ResolverRegistry]), ɵprd(4608, null, ExpressionExecutor, ExpressionExecutor, []), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, Form, RootViewmodelForm, []), ɵprd(4608, null, UIState, RootViewmodelUIState, []), ɵprd(4608, null, UriService, UriService, [BE_SERVER_URI_TOKEN]), ɵprd(4608, null, DgYjyheatTreatmentProxy, DgYjyheatTreatmentProxy, [HttpClient, UriService]), ɵprd(4608, null, Declaration, EventDeclaration, []), ɵprd(6144, null, TranslateToken, null, [LangService]), ɵprd(5120, null, WEBAPI_PREFIX_TOKEN, ɵ0$5, [GSPFrameworkCommonService]), ɵprd(4608, null, ExpressionResult, ExpressionResult, [Injector]), ɵprd(5120, null, LISTENER_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p0_4, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2, p3_3, p4_0, p4_1, p4_2, p4_3) { return [new UIStateChangeListener(p0_0, p0_1, p0_2, p0_3, p0_4), new RepositoryChangeListener(p1_0, p1_1, p1_2), new BindingDataChangeListener(p2_0, p2_1, p2_2), new StateMachineChangeListener(p3_0, p3_1, p3_2, p3_3), new ExpressionResultChangeListener(p4_0, p4_1, p4_2, p4_3)]; }, [Injector, UIState, NAMESPACE, FRAME_ID, BindingData, Injector, Repository, NAMESPACE, Injector, BindingData, NAMESPACE, Injector, [2, StateMachine], NAMESPACE, FRAME_ID, Injector, ExpressionResult, NAMESPACE, FRAME_ID]), ɵprd(4608, null, ViewRuleRegistry, ViewRuleRegistry, []), ɵprd(5120, null, FORM_RULE_RESOLVERS_TOKEN, function () { return [new BindingDataFormRuleResolver(), new ExpressionFormRuleResolver(), new StateMachineFormRuleResolver(), new StaticFormRuleResolver(), new UIStateFormRuleResolver()]; }, []), ɵprd(4608, null, FormRuleResolverRegistry, FormRuleResolverRegistry, [Injector, FORM_RULE_RESOLVERS_TOKEN]), ɵprd(4608, null, FormRuleResolverService, FormRuleResolverService, [Injector, FormRuleResolverRegistry]), ɵprd(4608, null, FormRuleDependencyRegistry, FormRuleDependencyRegistry, []), ɵprd(4608, null, FormElementRegistry, FormElementRegistry, [Injector, ELEMENT_MANIFEST_SERVICE_TOKEN, FormRuleResolverService, FormRuleDependencyRegistry]), ɵprd(5120, null, EFFECTOR_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2, p3_3, p4_0, p4_1, p4_2, p4_3, p5_0, p5_1, p5_2, p5_3, p5_4, p6_0, p6_1, p6_2, p6_3, p6_4, p7_0, p7_1, p7_2, p7_3, p7_4, p7_5) { return [new RepositoryEffector(p0_0, p0_1, p0_2, p0_3), new UIStateEffector(p1_0, p1_1, p1_2), new ReadonlyEffector(p2_0, p2_1, p2_2), new DependencyEffector(p3_0, p3_1, p3_2, p3_3), new RelativeEffector(p4_0, p4_1, p4_2, p4_3), new ValidateEffector(p5_0, p5_1, p5_2, p5_3, p5_4), new RequiredEffector(p6_0, p6_1, p6_2, p6_3, p6_4), new VisibleEffector(p7_0, p7_1, p7_2, p7_3, p7_4, p7_5)]; }, [Injector, Repository, NAMESPACE, BindingData, Injector, UIState, NAMESPACE, Injector, NAMESPACE, FrameContext, Injector, Repository, NAMESPACE, BindingData, Injector, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN, NAMESPACE, Injector, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN, NAMESPACE, FrameContext, Injector, Repository, NAMESPACE, FrameContext, [2, ViewRuleRegistry], Injector, NAMESPACE, FrameContext, Repository, [2, FormElementRegistry], [2, ViewRuleRegistry]]), ɵprd(4608, null, ListenerRegistry, ListenerRegistry, [[2, LISTENER_TOKEN], [2, Injector]]), ɵprd(4608, null, Listeners, Listeners, [[2, ListenerRegistry]]), ɵprd(4608, null, EffectorRegistry, EffectorRegistry, [Injector, [2, EFFECTOR_TOKEN]]), ɵprd(4608, null, EffectorFactory, EffectorFactory, [Injector, EffectorRegistry]), ɵprd(4608, null, ExpressionRegistry, ExpressionRegistry, [Injector, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, [2, TranslateToken]]), ɵprd(4608, null, ExpressionEventEmitter, ExpressionEventEmitter, [Listeners]), ɵprd(4608, null, ExpressionManager, ExpressionManager, [Injector, ResolveService, ExpressionExecutor, ExpressionRegistry, ExpressionResult, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN]), ɵprd(4608, null, ExpressionResultFactory, ExpressionResultFactory, [Injector, ExpressionRegistry, ExpressionManager, ExpressionResult]), ɵprd(5120, null, EVENT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p0_4, p0_5, p0_6, p1_0, p1_1, p1_2, p1_3, p1_4, p1_5, p1_6, p2_0, p2_1, p2_2, p2_3, p2_4, p2_5, p2_6, p3_0, p3_1, p3_2, p3_3, p3_4, p3_5, p3_6, p4_0, p4_1, p4_2, p4_3, p4_4, p4_5, p4_6, p5_0, p5_1, p5_2, p5_3, p5_4, p5_5, p5_6, p6_0, p6_1, p6_2, p6_3, p6_4, p6_5, p6_6, p7_0, p7_1, p7_2, p7_3, p7_4, p7_5, p7_6, p8_0, p8_1, p8_2, p8_3, p8_4, p8_5, p8_6, p9_0, p9_1, p9_2, p9_3, p9_4, p9_5, p9_6, p10_0, p10_1, p10_2, p10_3, p10_4, p10_5, p10_6) { return [new RepositoryAddEntityEventHandler(p0_0, p0_1, p0_2, p0_3, p0_4, p0_5, p0_6), new RepositoryRemoveEntityEventHandler(p1_0, p1_1, p1_2, p1_3, p1_4, p1_5, p1_6), new EntityValueChangedEventHandler(p2_0, p2_1, p2_2, p2_3, p2_4, p2_5, p2_6), new StateValueChangedEventHandler(p3_0, p3_1, p3_2, p3_3, p3_4, p3_5, p3_6), new RepositoryLoadEventHandler(p4_0, p4_1, p4_2, p4_3, p4_4, p4_5, p4_6), new EntityUpdateEventHandler(p5_0, p5_1, p5_2, p5_3, p5_4, p5_5, p5_6), new BindingDataAppendObjectEventHandler(p6_0, p6_1, p6_2, p6_3, p6_4, p6_5, p6_6), new BindingDataValueChangeEventHandler(p7_0, p7_1, p7_2, p7_3, p7_4, p7_5, p7_6), new BindingDataRemoveObjectEventHandler(p8_0, p8_1, p8_2, p8_3, p8_4, p8_5, p8_6), new BindingDataLoadEventHandler(p9_0, p9_1, p9_2, p9_3, p9_4, p9_5, p9_6), new BindingDataSelectionChangedEventHandler(p10_0, p10_1, p10_2, p10_3, p10_4, p10_5, p10_6)]; }, [Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult]), ɵprd(4608, null, EventHandlerRegistry, EventHandlerRegistry, [[2, EVENT_HANDLER_TOKEN]]), ɵprd(4608, null, ExpressionEngineImpl, ExpressionEngineImpl, [Injector, ExpressionRegistry, ExpressionEventEmitter, ResolverRegistry, EventHandlerRegistry, ResolveService]), ɵprd(4608, null, EventsEmitter, EventsEmitter, [Listeners]), ɵprd(4608, null, BindingPathParser, BindingPathParser, [Injector]), ɵprd(5120, null, FORM_ELEMENT_FILTERS_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2) { return [new BindingDataEventFormElementFilter(p0_0, p0_1, p0_2, p0_3), new StateChangeEventFormElementFilter(p1_0, p1_1, p1_2), new StateMachineChangeFormElementFilter(p2_0, p2_1, p2_2), new ExpressionResultChangeEventFormElementFilter(p3_0, p3_1, p3_2)]; }, [Injector, FormRuleDependencyRegistry, FormElementRegistry, BindingPathParser, Injector, FormRuleDependencyRegistry, FormElementRegistry, Injector, FormRuleDependencyRegistry, FormElementRegistry, Injector, FormRuleDependencyRegistry, FormElementRegistry]), ɵprd(4608, null, FormElementFilterRegistry, FormElementFilterRegistry, [Injector, FORM_ELEMENT_FILTERS_TOKEN]), ɵprd(4608, null, FormElementFilterService, FormElementFilterService, [FormElementFilterRegistry]), ɵprd(4608, null, ViewTracker, ViewTracker, [Injector, EventsEmitter, FormElementFilterService, ChangeDetectorRef, [2, FormElementRegistry]]), ɵprd(5120, null, VIEW_RULE_EFFECTOR_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p1_0, p1_1, p1_2, p1_3, p2_0, p2_1, p2_2, p2_3) { return [new ReadonlyViewRuleEffector(p0_0, p0_1, p0_2, p0_3), new RequiredViewRuleEffector(p1_0, p1_1, p1_2, p1_3), new VisibleViewRuleEffector(p2_0, p2_1, p2_2, p2_3)]; }, [Injector, BindingPathParser, FrameContext, NAMESPACE, Injector, BindingPathParser, FrameContext, NAMESPACE, Injector, BindingPathParser, FrameContext, NAMESPACE]), ɵprd(4608, null, ViewRuleEffectorRegistry, ViewRuleEffectorRegistry, [Injector, VIEW_RULE_EFFECTOR_TOKEN]), ɵprd(4608, null, ViewRuleEngine, ViewRuleEngine, [Injector, ViewRuleRegistry, FormElementRegistry, ViewRuleEffectorRegistry, ViewTracker, BindingPathParser]), ɵprd(4608, null, EXCEPTION_HANDLER, ExceptionHandler, [FormErrorService, [2, LanguageService], AppContext]), ɵprd(4608, null, BACK_END_MESSAGE_HANDLER_TOKEN, BackEndMessageHandler, [Injector, FrameContext, TranslateToken]), ɵprd(512, null, LangService, LangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(512, null, VerifyDetailService, VerifyDetailService, [ComponentFactoryResolver, Injector, ApplicationRef]), ɵprd(512, null, StateMachine, RootViewmodelStateMachine, []), ɵdid(132, 4440064, null, 0, RootComponent, [WizardService, KeybindingService, LangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FrameworkService, ApplicationParamService, VerifyDetailService, StateMachine, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "root-component", []), ɵprd(256, null, NAMESPACE, "", []), ɵprd(256, null, FORM_METADATA_ID_TOKEN, "489d19bc-50b1-4ddd-aafc-ac9e616419ac", []), ɵprd(256, null, ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, false, []), ɵprd(256, null, PARAM_TYPE_TRANSFORM_TOKEN, false, []), ɵprd(256, null, FORM_ID, "b851985c-87f1-4b35-a666-137b30d1e844", []), ɵprd(256, null, BE_SESSION_HANDLING_STRATEGY_TOKEN, "SeparatedSession", []), ɵprd(256, null, FARRIS_FORM_COMPONENTS, ɵ1$4, []), ɵprd(256, null, CHANGE_SET_POLICY_TOKEN, "valid", [])], function (_ck, _v) { _ck(_v, 132, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 132).cls; _ck(_v, 0, 0, currVal_0); }); }
            var RootComponentNgFactory = ɵccf("app-rootcomponent", RootComponent, View_RootComponent_Host_0, {}, {}, []);

            /**
             * @fileoverview This file was generated by the Angular template compiler. Do not edit.
             *
             * @suppress {suspiciousCode,uselessCode,missingProperties,missingOverride,checkTypes}
             * tslint:disable
             */ 
            var styles$2 = ["myfarris-input-wrap[_ngcontent-%COMP%]\r\n {\r\n    width: 60vw  !important;\r\n    display: block}\r\n    .myfarris-input-wrap[_ngcontent-%COMP%]\r\n {\r\n    width: 60vw  !important;\r\n    display: block}"];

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
            var styles_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent = [styles$3];
            var RenderType_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent = ɵcrt({ encapsulation: 0, styles: styles_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent, data: {} });
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_4(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_5(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "input", [["class", "form-control"], ["formControlName", "momHeatNumber"], ["id", "momHeatNumber_0ce9dbb5_sy0i"], ["input-end-edit", ""], ["maxlength", "255"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3), ɵppd(11, 3)], function (_ck, _v) { var currVal_10 = "255"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "momHeatNumber"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 0, 0, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 3), !_co.viewModel.stateMachine["editable"], "momHeatNumber_0ce9dbb5_sy0i", _co.tracker["momHeatNumber_0ce9dbb5_sy0i"])); var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momHeatNumber_0ce9dbb5_sy0i/placeHolder", _co.lang, "")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_6(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momHeatNumber"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momHeatNumber"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_3(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 20, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 19, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 18, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 7, "label", [["class", "col-form-label"], ["for", "momHeatNumber_0ce9dbb5_sy0i"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_4)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(11, null, ["", ""])), ɵppd(12, 3), (_l()(), ɵeld(13, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_5)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(16, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(17, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(18, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_6)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent.parent, 2), true, "momHeatNumber_0ce9dbb5_sy0i", _co.tracker["momHeatNumber_0ce9dbb5_sy0i"])); _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 15, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momHeatNumber"); _ck(_v, 17, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 20, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momHeatNumber_0ce9dbb5_sy0i", _co.lang, "\u70ED\u5904\u7406\u5178\u5361\u53F7")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momHeatNumber_0ce9dbb5_sy0i", _co.lang, "\u70ED\u5904\u7406\u5178\u5361\u53F7")); _ck(_v, 11, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 16, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_8(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_9(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "input", [["class", "form-control"], ["formControlName", "momPage"], ["id", "momPage_11be0055_7p0u"], ["input-end-edit", ""], ["maxlength", "255"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3), ɵppd(11, 3)], function (_ck, _v) { var currVal_10 = "255"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "momPage"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 0, 0, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 3), !_co.viewModel.stateMachine["editable"], "momPage_11be0055_7p0u", _co.tracker["momPage_11be0055_7p0u"])); var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momPage_11be0055_7p0u/placeHolder", _co.lang, "XXX/XXX")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_10(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momPage"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momPage"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_7(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 20, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 19, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 18, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 7, "label", [["class", "col-form-label"], ["for", "momPage_11be0055_7p0u"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_8)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(11, null, ["", ""])), ɵppd(12, 3), (_l()(), ɵeld(13, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_9)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(16, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(17, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(18, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_10)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent.parent, 2), false, "momPage_11be0055_7p0u", _co.tracker["momPage_11be0055_7p0u"])); _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 15, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momPage"); _ck(_v, 17, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 20, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momPage_11be0055_7p0u", _co.lang, "\u9875\u6570")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momPage_11be0055_7p0u", _co.lang, "\u9875\u6570")); _ck(_v, 11, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 16, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_12(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_13(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "input", [["class", "form-control"], ["formControlName", "momMaterial"], ["id", "momMaterial_b1fe3831_n4yj"], ["input-end-edit", ""], ["maxlength", "255"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3), ɵppd(11, 3)], function (_ck, _v) { var currVal_10 = "255"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "momMaterial"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 0, 0, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 3), !_co.viewModel.stateMachine["editable"], "momMaterial_b1fe3831_n4yj", _co.tracker["momMaterial_b1fe3831_n4yj"])); var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momMaterial_b1fe3831_n4yj/placeHolder", _co.lang, "")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_14(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momMaterial"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momMaterial"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_11(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 20, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 19, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 18, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 7, "label", [["class", "col-form-label"], ["for", "momMaterial_b1fe3831_n4yj"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_12)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(11, null, ["", ""])), ɵppd(12, 3), (_l()(), ɵeld(13, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_13)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(16, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(17, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(18, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_14)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent.parent, 2), false, "momMaterial_b1fe3831_n4yj", _co.tracker["momMaterial_b1fe3831_n4yj"])); _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 15, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momMaterial"); _ck(_v, 17, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 20, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momMaterial_b1fe3831_n4yj", _co.lang, "\u6750\u8D28")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momMaterial_b1fe3831_n4yj", _co.lang, "\u6750\u8D28")); _ck(_v, 11, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 16, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_16(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_17(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "farris-number-spinner", [["formControlName", "momHeatPreservation"], ["id", "momHeatPreservation_0797d3ec_y2dg"], ["input-end-edit", ""], ["numberSpinnerRef", ""]], [[2, "f-cmp-number-spinner", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], null, null, View_NumberSpinnerComponent_0, RenderType_NumberSpinnerComponent)), ɵdid(1, 4964352, null, 0, NumberSpinnerComponent, [ElementRef, Renderer2, Injector], { readonly: [0, "readonly"], placeholder: [1, "placeholder"], step: [2, "step"], bigNumber: [3, "bigNumber"], showButton: [4, "showButton"], useThousands: [5, "useThousands"], textAlign: [6, "textAlign"], canNull: [7, "canNull"], precision: [8, "precision"], showZero: [9, "showZero"] }, null), ɵppd(2, 3), ɵppd(3, 3), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [NumberSpinnerComponent]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4407296, null, 0, NumberSpinnerComponentRefDirective, [Injector, NumberSpinnerComponent, ElementRef, FrameContext], null, null), ɵdid(10, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = ɵunv(_v, 1, 0, _ck(_v, 2, 0, ɵnov(_v.parent.parent.parent.parent, 3), !_co.viewModel.stateMachine["editable"], "momHeatPreservation_0797d3ec_y2dg", _co.tracker["momHeatPreservation_0797d3ec_y2dg"])); var currVal_9 = ɵinlineInterpolate(1, "", ɵunv(_v, 1, 1, _ck(_v, 3, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_NumberSpinner/momHeatPreservation_0797d3ec_y2dg/placeHolder", _co.lang, "")), ""); var currVal_10 = 1; var currVal_11 = false; var currVal_12 = true; var currVal_13 = true; var currVal_14 = "left"; var currVal_15 = true; var currVal_16 = 0; var currVal_17 = true; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17); var currVal_18 = "momHeatPreservation"; _ck(_v, 5, 0, currVal_18); _ck(_v, 8, 0); _ck(_v, 9, 0); var currVal_19 = (0 - 1); _ck(_v, 10, 0, currVal_19); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).hostClass; var currVal_1 = ɵnov(_v, 7).ngClassUntouched; var currVal_2 = ɵnov(_v, 7).ngClassTouched; var currVal_3 = ɵnov(_v, 7).ngClassPristine; var currVal_4 = ɵnov(_v, 7).ngClassDirty; var currVal_5 = ɵnov(_v, 7).ngClassValid; var currVal_6 = ɵnov(_v, 7).ngClassInvalid; var currVal_7 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_18(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momHeatPreservation"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"], textAlign: [3, "textAlign"], option: [4, "option"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "number"; var currVal_11 = "left"; var currVal_12 = _co.momHeatPreservation0797d3ecY2dgTextOptions; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12); var currVal_13 = "momHeatPreservation"; _ck(_v, 3, 0, currVal_13); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_15(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 20, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 19, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 18, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 7, "label", [["class", "col-form-label"], ["for", "momHeatPreservation_0797d3ec_y2dg"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_16)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(11, null, ["", ""])), ɵppd(12, 3), (_l()(), ɵeld(13, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_17)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(16, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(17, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(18, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_18)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent.parent, 2), false, "momHeatPreservation_0797d3ec_y2dg", _co.tracker["momHeatPreservation_0797d3ec_y2dg"])); _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 15, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momHeatPreservation"); _ck(_v, 17, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 20, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momHeatPreservation_0797d3ec_y2dg", _co.lang, "\u4FDD\u6E29\u6E29\u5EA6")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momHeatPreservation_0797d3ec_y2dg", _co.lang, "\u4FDD\u6E29\u6E29\u5EA6")); _ck(_v, 11, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 16, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_20(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_21(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "farris-number-spinner", [["formControlName", "momLowerLimit"], ["id", "momLowerLimit_c2298afb_ie24"], ["input-end-edit", ""], ["numberSpinnerRef", ""]], [[2, "f-cmp-number-spinner", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], null, null, View_NumberSpinnerComponent_0, RenderType_NumberSpinnerComponent)), ɵdid(1, 4964352, null, 0, NumberSpinnerComponent, [ElementRef, Renderer2, Injector], { readonly: [0, "readonly"], placeholder: [1, "placeholder"], step: [2, "step"], bigNumber: [3, "bigNumber"], showButton: [4, "showButton"], useThousands: [5, "useThousands"], textAlign: [6, "textAlign"], canNull: [7, "canNull"], precision: [8, "precision"], showZero: [9, "showZero"] }, null), ɵppd(2, 3), ɵppd(3, 3), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [NumberSpinnerComponent]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4407296, null, 0, NumberSpinnerComponentRefDirective, [Injector, NumberSpinnerComponent, ElementRef, FrameContext], null, null), ɵdid(10, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = ɵunv(_v, 1, 0, _ck(_v, 2, 0, ɵnov(_v.parent.parent.parent.parent, 3), !_co.viewModel.stateMachine["editable"], "momLowerLimit_c2298afb_ie24", _co.tracker["momLowerLimit_c2298afb_ie24"])); var currVal_9 = ɵinlineInterpolate(1, "", ɵunv(_v, 1, 1, _ck(_v, 3, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_NumberSpinner/momLowerLimit_c2298afb_ie24/placeHolder", _co.lang, "")), ""); var currVal_10 = 1; var currVal_11 = false; var currVal_12 = true; var currVal_13 = true; var currVal_14 = "left"; var currVal_15 = true; var currVal_16 = 0; var currVal_17 = true; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17); var currVal_18 = "momLowerLimit"; _ck(_v, 5, 0, currVal_18); _ck(_v, 8, 0); _ck(_v, 9, 0); var currVal_19 = (0 - 1); _ck(_v, 10, 0, currVal_19); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).hostClass; var currVal_1 = ɵnov(_v, 7).ngClassUntouched; var currVal_2 = ɵnov(_v, 7).ngClassTouched; var currVal_3 = ɵnov(_v, 7).ngClassPristine; var currVal_4 = ɵnov(_v, 7).ngClassDirty; var currVal_5 = ɵnov(_v, 7).ngClassValid; var currVal_6 = ɵnov(_v, 7).ngClassInvalid; var currVal_7 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_22(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momLowerLimit"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"], textAlign: [3, "textAlign"], option: [4, "option"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "number"; var currVal_11 = "left"; var currVal_12 = _co.momLowerLimitC2298afbIe24TextOptions; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12); var currVal_13 = "momLowerLimit"; _ck(_v, 3, 0, currVal_13); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_19(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 20, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 19, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 18, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 7, "label", [["class", "col-form-label"], ["for", "momLowerLimit_c2298afb_ie24"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_20)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(11, null, ["", ""])), ɵppd(12, 3), (_l()(), ɵeld(13, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_21)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(16, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(17, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(18, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_22)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent.parent, 2), false, "momLowerLimit_c2298afb_ie24", _co.tracker["momLowerLimit_c2298afb_ie24"])); _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 15, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momLowerLimit"); _ck(_v, 17, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 20, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momLowerLimit_c2298afb_ie24", _co.lang, "\u4E0B\u9650\u6E29\u5EA6")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momLowerLimit_c2298afb_ie24", _co.lang, "\u4E0B\u9650\u6E29\u5EA6")); _ck(_v, 11, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 16, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_24(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_25(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "farris-number-spinner", [["formControlName", "momUpperLimit"], ["id", "momUpperLimit_85003dff_5w40"], ["input-end-edit", ""], ["numberSpinnerRef", ""]], [[2, "f-cmp-number-spinner", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], null, null, View_NumberSpinnerComponent_0, RenderType_NumberSpinnerComponent)), ɵdid(1, 4964352, null, 0, NumberSpinnerComponent, [ElementRef, Renderer2, Injector], { readonly: [0, "readonly"], placeholder: [1, "placeholder"], step: [2, "step"], bigNumber: [3, "bigNumber"], showButton: [4, "showButton"], useThousands: [5, "useThousands"], textAlign: [6, "textAlign"], canNull: [7, "canNull"], precision: [8, "precision"], showZero: [9, "showZero"] }, null), ɵppd(2, 3), ɵppd(3, 3), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [NumberSpinnerComponent]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4407296, null, 0, NumberSpinnerComponentRefDirective, [Injector, NumberSpinnerComponent, ElementRef, FrameContext], null, null), ɵdid(10, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = ɵunv(_v, 1, 0, _ck(_v, 2, 0, ɵnov(_v.parent.parent.parent.parent, 3), !_co.viewModel.stateMachine["editable"], "momUpperLimit_85003dff_5w40", _co.tracker["momUpperLimit_85003dff_5w40"])); var currVal_9 = ɵinlineInterpolate(1, "", ɵunv(_v, 1, 1, _ck(_v, 3, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_NumberSpinner/momUpperLimit_85003dff_5w40/placeHolder", _co.lang, "")), ""); var currVal_10 = 1; var currVal_11 = false; var currVal_12 = true; var currVal_13 = true; var currVal_14 = "left"; var currVal_15 = true; var currVal_16 = 0; var currVal_17 = true; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17); var currVal_18 = "momUpperLimit"; _ck(_v, 5, 0, currVal_18); _ck(_v, 8, 0); _ck(_v, 9, 0); var currVal_19 = (0 - 1); _ck(_v, 10, 0, currVal_19); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).hostClass; var currVal_1 = ɵnov(_v, 7).ngClassUntouched; var currVal_2 = ɵnov(_v, 7).ngClassTouched; var currVal_3 = ɵnov(_v, 7).ngClassPristine; var currVal_4 = ɵnov(_v, 7).ngClassDirty; var currVal_5 = ɵnov(_v, 7).ngClassValid; var currVal_6 = ɵnov(_v, 7).ngClassInvalid; var currVal_7 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_26(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momUpperLimit"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"], textAlign: [3, "textAlign"], option: [4, "option"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var _co = _v.component; var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "number"; var currVal_11 = "left"; var currVal_12 = _co.momUpperLimit85003dff5w40TextOptions; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12); var currVal_13 = "momUpperLimit"; _ck(_v, 3, 0, currVal_13); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_23(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 20, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 19, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 18, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 7, "label", [["class", "col-form-label"], ["for", "momUpperLimit_85003dff_5w40"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_24)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(11, null, ["", ""])), ɵppd(12, 3), (_l()(), ɵeld(13, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_25)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(16, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(17, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(18, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_26)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent.parent, 2), false, "momUpperLimit_85003dff_5w40", _co.tracker["momUpperLimit_85003dff_5w40"])); _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 15, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momUpperLimit"); _ck(_v, 17, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 20, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momUpperLimit_85003dff_5w40", _co.lang, "\u4E0A\u9650\u6E29\u5EA6")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momUpperLimit_85003dff_5w40", _co.lang, "\u4E0A\u9650\u6E29\u5EA6")); _ck(_v, 11, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 16, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_28(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_29(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "input", [["class", "form-control"], ["formControlName", "momAddTime"], ["id", "momAddTime_e9216e7c_2szl"], ["input-end-edit", ""], ["maxlength", "255"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3), ɵppd(11, 3)], function (_ck, _v) { var currVal_10 = "255"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "momAddTime"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 0, 0, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 3), !_co.viewModel.stateMachine["editable"], "momAddTime_e9216e7c_2szl", _co.tracker["momAddTime_e9216e7c_2szl"])); var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momAddTime_e9216e7c_2szl/placeHolder", _co.lang, "")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_30(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momAddTime"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momAddTime"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_27(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 20, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 19, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 18, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 7, "label", [["class", "col-form-label"], ["for", "momAddTime_e9216e7c_2szl"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_28)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(11, null, ["", ""])), ɵppd(12, 3), (_l()(), ɵeld(13, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_29)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(16, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(17, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(18, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_30)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent.parent, 2), false, "momAddTime_e9216e7c_2szl", _co.tracker["momAddTime_e9216e7c_2szl"])); _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 15, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momAddTime"); _ck(_v, 17, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 20, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momAddTime_e9216e7c_2szl", _co.lang, "\u5141\u8BB8\u589E\u52A0\u65F6\u95F4")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momAddTime_e9216e7c_2szl", _co.lang, "\u5141\u8BB8\u589E\u52A0\u65F6\u95F4")); _ck(_v, 11, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 16, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_32(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_33(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 16, "farris-combo-lookup", [["comboLookupRef", ""], ["formControlName", "momWorkshop_MomWorkshop_MomFactoryName"], ["id", "momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn"], ["input-end-edit", ""]], [[2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], null, null, View_ComboLookupComponent_0, RenderType_ComboLookupComponent)), ɵprd(4608, null, LookupUtils, LookupUtils, [CommonUtils, RuntimeStateService, NgZone]), ɵprd(512, null, ComboService, ComboService, [HttpClient, LoadingService, Injector]), ɵdid(3, 4440064, null, 0, ComboLookupComponent, [ElementRef, ChangeDetectorRef, DOCUMENT, Renderer2, ComboService, Injector], { disabled: [0, "disabled"], readonly: [1, "readonly"], editable: [2, "editable"], placeholder: [3, "placeholder"], autoWidth: [4, "autoWidth"], enableClear: [5, "enableClear"], mapFields: [6, "mapFields"], nosearch: [7, "nosearch"], context: [8, "context"], idField: [9, "idField"], valueField: [10, "valueField"], textField: [11, "textField"], multiSelect: [12, "multiSelect"], uri: [13, "uri"], treeToList: [14, "treeToList"], navTreeToList: [15, "navTreeToList"], showHeader: [16, "showHeader"], displayType: [17, "displayType"], expandLevel: [18, "expandLevel"], loadTreeDataType: [19, "loadTreeDataType"], enableFullTree: [20, "enableFullTree"] }, null), ɵppd(4, 3), ɵppd(5, 3), ɵpod(6, { "id": 0, "momFactoryName": 1 }), ɵpod(7, { "enableExtendLoadMethod": 0 }), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [ComboLookupComponent]), ɵdid(9, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"], isDisabled: [1, "isDisabled"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(11, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(12, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(13, 4407296, null, 0, ComboLookupComponentRefDirective, [Injector, ComboLookupComponent, ElementRef, FrameContext], null, null), ɵdid(14, 81920, null, 0, ComboLookupDataMappingDirective, [[2, ViewModel], [6, ComboLookupComponent]], { mapfields: [0, "mapfields"] }, null), ɵpod(15, { "id": 0, "momFactoryName": 1 }), ɵdid(16, 4276224, null, 0, ɵa$3, [ElementRef, Injector, Renderer2, [8, null]], { tabIndex: [0, "tabIndex"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_7 = false; var currVal_8 = ɵunv(_v, 3, 1, _ck(_v, 4, 0, ɵnov(_v.parent.parent.parent.parent, 3), !_co.viewModel.stateMachine["editable"], "momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn", _co.tracker["momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn"])); var currVal_9 = false; var currVal_10 = ɵinlineInterpolate(1, "", ɵunv(_v, 3, 3, _ck(_v, 5, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn/placeHolder", _co.lang, "")), ""); var currVal_11 = true; var currVal_12 = true; var currVal_13 = _ck(_v, 6, 0, "momWorkshop.momWorkshop", "momWorkshop.momWorkshop_MomFactoryName"); var currVal_14 = false; var currVal_15 = _ck(_v, 7, 0, true); var currVal_16 = "id"; var currVal_17 = "momFactoryName"; var currVal_18 = "momFactoryName"; var currVal_19 = false; var currVal_20 = "DgYjyheatTreatment.momWorkshop_MomWorkshop_MomFactoryName"; var currVal_21 = false; var currVal_22 = false; var currVal_23 = true; var currVal_24 = "LOOKUPLIST"; var currVal_25 = (0 - 1); var currVal_26 = "default"; var currVal_27 = false; _ck(_v, 3, 1, [currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12, currVal_13, currVal_14, currVal_15, currVal_16, currVal_17, currVal_18, currVal_19, currVal_20, currVal_21, currVal_22, currVal_23, currVal_24, currVal_25, currVal_26, currVal_27]); var currVal_28 = "momWorkshop_MomWorkshop_MomFactoryName"; var currVal_29 = false; _ck(_v, 9, 0, currVal_28, currVal_29); _ck(_v, 12, 0); _ck(_v, 13, 0); var currVal_30 = _ck(_v, 15, 0, "momWorkshop.momWorkshop", "momWorkshop.momWorkshop_MomFactoryName"); _ck(_v, 14, 0, currVal_30); var currVal_31 = (0 - 1); _ck(_v, 16, 0, currVal_31); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 11).ngClassUntouched; var currVal_1 = ɵnov(_v, 11).ngClassTouched; var currVal_2 = ɵnov(_v, 11).ngClassPristine; var currVal_3 = ɵnov(_v, 11).ngClassDirty; var currVal_4 = ɵnov(_v, 11).ngClassValid; var currVal_5 = ɵnov(_v, 11).ngClassInvalid; var currVal_6 = ɵnov(_v, 11).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_34(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momWorkshop_MomWorkshop_MomFactoryName"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momWorkshop_MomWorkshop_MomFactoryName"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_31(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 20, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 19, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 18, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 7, "label", [["class", "col-form-label"], ["for", "momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_32)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(11, null, ["", ""])), ɵppd(12, 3), (_l()(), ɵeld(13, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_33)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(16, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(17, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(18, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_34)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent.parent, 2), false, "momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn", _co.tracker["momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn"])); _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 15, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momWorkshop_MomWorkshop_MomFactoryName"); _ck(_v, 17, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 20, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn", _co.lang, "\u5DE5\u5382\u540D\u79F0")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn", _co.lang, "\u5DE5\u5382\u540D\u79F0")); _ck(_v, 11, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 16, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_36(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_37(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "input", [["class", "form-control"], ["formControlName", "momInStoveTemp"], ["id", "momInStoveTemp_38e2c512_p5j3"], ["input-end-edit", ""], ["maxlength", "360"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3), ɵppd(11, 3)], function (_ck, _v) { var currVal_10 = "360"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "momInStoveTemp"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 0, 0, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 3), !_co.viewModel.stateMachine["editable"], "momInStoveTemp_38e2c512_p5j3", _co.tracker["momInStoveTemp_38e2c512_p5j3"])); var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momInStoveTemp_38e2c512_p5j3/placeHolder", _co.lang, "")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_38(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momInStoveTemp"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momInStoveTemp"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_35(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 20, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 19, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 18, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 7, "label", [["class", "col-form-label"], ["for", "momInStoveTemp_38e2c512_p5j3"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_36)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(11, null, ["", ""])), ɵppd(12, 3), (_l()(), ɵeld(13, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_37)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(16, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(17, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(18, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_38)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent.parent, 2), false, "momInStoveTemp_38e2c512_p5j3", _co.tracker["momInStoveTemp_38e2c512_p5j3"])); _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 15, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momInStoveTemp"); _ck(_v, 17, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 20, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momInStoveTemp_38e2c512_p5j3", _co.lang, "\u5165\u7089\u6E29\u5EA6")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momInStoveTemp_38e2c512_p5j3", _co.lang, "\u5165\u7089\u6E29\u5EA6")); _ck(_v, 11, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 16, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_40(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_41(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "input", [["class", "form-control"], ["formControlName", "momInterrogSpeed"], ["id", "momInterrogSpeed_9cd741b8_g85v"], ["input-end-edit", ""], ["maxlength", "360"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3), ɵppd(11, 3)], function (_ck, _v) { var currVal_10 = "360"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "momInterrogSpeed"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 0, 0, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 3), !_co.viewModel.stateMachine["editable"], "momInterrogSpeed_9cd741b8_g85v", _co.tracker["momInterrogSpeed_9cd741b8_g85v"])); var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momInterrogSpeed_9cd741b8_g85v/placeHolder", _co.lang, "")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_42(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momInterrogSpeed"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momInterrogSpeed"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_39(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 20, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 19, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 18, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 7, "label", [["class", "col-form-label"], ["for", "momInterrogSpeed_9cd741b8_g85v"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_40)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(11, null, ["", ""])), ɵppd(12, 3), (_l()(), ɵeld(13, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_41)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(16, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(17, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(18, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_42)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent.parent, 2), false, "momInterrogSpeed_9cd741b8_g85v", _co.tracker["momInterrogSpeed_9cd741b8_g85v"])); _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 15, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momInterrogSpeed"); _ck(_v, 17, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 20, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momInterrogSpeed_9cd741b8_g85v", _co.lang, "\u5347\u6E29\u901F\u5EA6")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momInterrogSpeed_9cd741b8_g85v", _co.lang, "\u5347\u6E29\u901F\u5EA6")); _ck(_v, 11, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 16, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_44(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_45(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "input", [["class", "form-control"], ["formControlName", "momHoldingTime"], ["id", "momHoldingTime_22c11620_9ztb"], ["input-end-edit", ""], ["maxlength", "360"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3), ɵppd(11, 3)], function (_ck, _v) { var currVal_10 = "360"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "momHoldingTime"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 0, 0, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 3), !_co.viewModel.stateMachine["editable"], "momHoldingTime_22c11620_9ztb", _co.tracker["momHoldingTime_22c11620_9ztb"])); var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momHoldingTime_22c11620_9ztb/placeHolder", _co.lang, "")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_46(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momHoldingTime"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momHoldingTime"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_43(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 20, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 19, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 18, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 7, "label", [["class", "col-form-label"], ["for", "momHoldingTime_22c11620_9ztb"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_44)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(11, null, ["", ""])), ɵppd(12, 3), (_l()(), ɵeld(13, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_45)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(16, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(17, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(18, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_46)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent.parent, 2), false, "momHoldingTime_22c11620_9ztb", _co.tracker["momHoldingTime_22c11620_9ztb"])); _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 15, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momHoldingTime"); _ck(_v, 17, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 20, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momHoldingTime_22c11620_9ztb", _co.lang, "\u4FDD\u6E29\u65F6\u95F4")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momHoldingTime_22c11620_9ztb", _co.lang, "\u4FDD\u6E29\u65F6\u95F4")); _ck(_v, 11, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 16, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_48(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_49(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "input", [["class", "form-control"], ["formControlName", "momCoolingRate"], ["id", "momCoolingRate_e99389d8_afja"], ["input-end-edit", ""], ["maxlength", "360"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3), ɵppd(11, 3)], function (_ck, _v) { var currVal_10 = "360"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "momCoolingRate"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 0, 0, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 3), !_co.viewModel.stateMachine["editable"], "momCoolingRate_e99389d8_afja", _co.tracker["momCoolingRate_e99389d8_afja"])); var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momCoolingRate_e99389d8_afja/placeHolder", _co.lang, "")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_50(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momCoolingRate"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momCoolingRate"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_47(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 20, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 19, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 18, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 7, "label", [["class", "col-form-label"], ["for", "momCoolingRate_e99389d8_afja"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_48)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(11, null, ["", ""])), ɵppd(12, 3), (_l()(), ɵeld(13, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_49)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(16, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(17, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(18, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_50)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent.parent, 2), false, "momCoolingRate_e99389d8_afja", _co.tracker["momCoolingRate_e99389d8_afja"])); _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 15, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momCoolingRate"); _ck(_v, 17, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 20, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momCoolingRate_e99389d8_afja", _co.lang, "\u964D\u6E29\u901F\u5EA6")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momCoolingRate_e99389d8_afja", _co.lang, "\u964D\u6E29\u901F\u5EA6")); _ck(_v, 11, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 16, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_52(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_53(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "input", [["class", "form-control"], ["formControlName", "momCoolingType"], ["id", "momCoolingType_6ccbad9a_22sk"], ["input-end-edit", ""], ["maxlength", "360"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3), ɵppd(11, 3)], function (_ck, _v) { var currVal_10 = "360"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "momCoolingType"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 0, 0, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 3), !_co.viewModel.stateMachine["editable"], "momCoolingType_6ccbad9a_22sk", _co.tracker["momCoolingType_6ccbad9a_22sk"])); var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momCoolingType_6ccbad9a_22sk/placeHolder", _co.lang, "")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_54(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momCoolingType"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momCoolingType"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_51(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 20, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 19, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 18, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 7, "label", [["class", "col-form-label"], ["for", "momCoolingType_6ccbad9a_22sk"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_52)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(11, null, ["", ""])), ɵppd(12, 3), (_l()(), ɵeld(13, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_53)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(16, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(17, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(18, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_54)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent.parent, 2), false, "momCoolingType_6ccbad9a_22sk", _co.tracker["momCoolingType_6ccbad9a_22sk"])); _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 15, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momCoolingType"); _ck(_v, 17, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 20, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momCoolingType_6ccbad9a_22sk", _co.lang, "\u51B7\u5374\u65B9\u5F0F")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momCoolingType_6ccbad9a_22sk", _co.lang, "\u51B7\u5374\u65B9\u5F0F")); _ck(_v, 11, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 16, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_56(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_57(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "input", [["class", "form-control"], ["formControlName", "momOutStoveTemp"], ["id", "momOutStoveTemp_4bf3905f_76in"], ["input-end-edit", ""], ["maxlength", "360"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3), ɵppd(11, 3)], function (_ck, _v) { var currVal_10 = "360"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "momOutStoveTemp"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 0, 0, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 3), !_co.viewModel.stateMachine["editable"], "momOutStoveTemp_4bf3905f_76in", _co.tracker["momOutStoveTemp_4bf3905f_76in"])); var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momOutStoveTemp_4bf3905f_76in/placeHolder", _co.lang, "")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_58(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "momOutStoveTemp"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "momOutStoveTemp"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_55(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 20, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 19, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 18, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 7, "label", [["class", "col-form-label"], ["for", "momOutStoveTemp_4bf3905f_76in"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_56)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(11, null, ["", ""])), ɵppd(12, 3), (_l()(), ɵeld(13, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_57)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(16, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(17, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(18, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_58)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent.parent, 2), false, "momOutStoveTemp_4bf3905f_76in", _co.tracker["momOutStoveTemp_4bf3905f_76in"])); _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 15, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momOutStoveTemp"); _ck(_v, 17, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 20, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momOutStoveTemp_4bf3905f_76in", _co.lang, "\u51FA\u7089\u6E29\u5EA6")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momOutStoveTemp_4bf3905f_76in", _co.lang, "\u51FA\u7089\u6E29\u5EA6")); _ck(_v, 11, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 16, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_60(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_61(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 13, "textarea", [["class", "form-control"], ["formControlName", "momNotes"], ["id", "momNotes_1a936b51_379v"], ["input-end-edit", ""], ["kendoTextArea", ""], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [2, "k-textarea", null], [1, "dir", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"], [null, "change"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 737280, null, 0, TextAreaDirective, [Renderer2, ElementRef, NgZone, ChangeDetectorRef, Injector, [2, RTL]], null, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0, p1_0) { return [p0_0, p1_0]; }, [DefaultValueAccessor, TextAreaDirective]), ɵdid(4, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(6, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(7, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(8, 4800512, null, 0, TextareaAutoSizeDirective, [ElementRef, NgControl, Injector], { enable: [0, "enable"], maxHeight: [1, "maxHeight"] }, null), ɵdid(9, 4931584, null, 0, TextareaWordcountDirective, [ElementRef, Renderer2, Injector], { useWordCount: [0, "useWordCount"], countType: [1, "countType"], onlyShowInDialog: [2, "onlyShowInDialog"] }, null), ɵdid(10, 4931584, null, 0, TextareaZoomDirective, [ElementRef, Renderer2, Injector, [2, TextareaWordcountDirective]], { useZoom: [0, "useZoom"] }, null), ɵdid(11, 4931584, null, 0, TextareaCommentsDirective, [Injector, ElementRef, Renderer2, LocaleService, ComponentFactoryResolver], { useComments: [0, "useComments"], maxHeight: [1, "maxHeight"] }, null), ɵppd(12, 3), ɵppd(13, 3)], function (_ck, _v) { _ck(_v, 2, 0); var currVal_11 = "momNotes"; _ck(_v, 4, 0, currVal_11); _ck(_v, 7, 0); var currVal_12 = false; var currVal_13 = 500; _ck(_v, 8, 0, currVal_12, currVal_13); var currVal_14 = false; var currVal_15 = "surplus"; var currVal_16 = false; _ck(_v, 9, 0, currVal_14, currVal_15, currVal_16); var currVal_17 = false; _ck(_v, 10, 0, currVal_17); var currVal_18 = false; var currVal_19 = 500; _ck(_v, 11, 0, currVal_18, currVal_19); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 0, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent.parent, 3), !_co.viewModel.stateMachine["editable"], "momNotes_1a936b51_379v", _co.tracker["momNotes_1a936b51_379v"])); var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 13, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_MultiTextBox/momNotes_1a936b51_379v/placeHolder", _co.lang, "")), ""); var currVal_2 = ɵnov(_v, 2).elementClass; var currVal_3 = ɵnov(_v, 2).direction; var currVal_4 = ɵnov(_v, 6).ngClassUntouched; var currVal_5 = ɵnov(_v, 6).ngClassTouched; var currVal_6 = ɵnov(_v, 6).ngClassPristine; var currVal_7 = ɵnov(_v, 6).ngClassDirty; var currVal_8 = ɵnov(_v, 6).ngClassValid; var currVal_9 = ɵnov(_v, 6).ngClassInvalid; var currVal_10 = ɵnov(_v, 6).ngClassPending; _ck(_v, 0, 1, [currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10]); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_62(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 6, "farris-text", [["formControlName", "momNotes"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { isTextArea: [0, "isTextArea"], autoSize: [1, "autoSize"], maxHeight: [2, "maxHeight"], type: [3, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(6, 4931584, null, 0, TextareaZoomDirective, [ElementRef, Renderer2, Injector, [2, TextareaWordcountDirective]], { useZoom: [0, "useZoom"] }, null)], function (_ck, _v) { var currVal_8 = true; var currVal_9 = false; var currVal_10 = 500; var currVal_11 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10, currVal_11); var currVal_12 = "momNotes"; _ck(_v, 3, 0, currVal_12); var currVal_13 = false; _ck(_v, 6, 0, currVal_13); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_59(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 20, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 19, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 18, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 7, "label", [["class", "col-form-label col-form-label-multi"], ["for", "momNotes_1a936b51_379v"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_60)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(11, null, ["", ""])), ɵppd(12, 3), (_l()(), ɵeld(13, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_61)), ɵdid(15, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(16, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(17, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(18, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_62)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent.parent, 2), false, "momNotes_1a936b51_379v", _co.tracker["momNotes_1a936b51_379v"])); _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 15, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("momNotes"); _ck(_v, 17, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 20, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momNotes_1a936b51_379v", _co.lang, "\u5907\u6CE8")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_momNotes_1a936b51_379v", _co.lang, "\u5907\u6CE8")); _ck(_v, 11, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 16, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_64(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 1, "span", [["class", "farris-label-info text-danger"]], null, null, null, null, null)), (_l()(), ɵted(-1, null, ["*"]))], null, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_65(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 10, "input", [["class", "form-control"], ["formControlName", "mompdfFile_FileName"], ["id", "mompdfFile_FileName_9ea9650f_3qrl"], ["input-end-edit", ""], ["maxlength", "512"], ["tabindex", "-1"]], [[8, "readOnly", 0], [8, "placeholder", 0], [1, "maxlength", 0], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "input"], [null, "blur"], [null, "compositionstart"], [null, "compositionend"]], function (_v, en, $event) { var ad = true; if (("input" === en)) {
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
                } return ad; }, null, null)), ɵdid(1, 16384, null, 0, DefaultValueAccessor, [Renderer2, ElementRef, [2, COMPOSITION_BUFFER_MODE]], null, null), ɵdid(2, 540672, null, 0, MaxLengthValidator, [], { maxlength: [0, "maxlength"] }, null), ɵprd(1024, null, NG_VALIDATORS, function (p0_0) { return [p0_0]; }, [MaxLengthValidator]), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [DefaultValueAccessor]), ɵdid(5, 671744, null, 0, FormControlName, [[3, ControlContainer], [6, NG_VALIDATORS], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(7, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null), ɵdid(8, 212992, null, 0, InputEndEditDirective, [AppContext, ElementRef], null, null), ɵdid(9, 4341760, null, 0, FInputTipsDirective, [ElementRef, NgZone, Renderer2], { enableTips: [0, "enableTips"] }, null), ɵppd(10, 3)], function (_ck, _v) { var currVal_10 = "512"; _ck(_v, 2, 0, currVal_10); var currVal_11 = "mompdfFile_FileName"; _ck(_v, 5, 0, currVal_11); _ck(_v, 8, 0); var currVal_12 = true; _ck(_v, 9, 0, currVal_12); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = true; var currVal_1 = ɵinlineInterpolate(1, "", ɵunv(_v, 0, 1, _ck(_v, 10, 0, ɵnov(_v.parent.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/mompdfFile_FileName_9ea9650f_3qrl/placeHolder", _co.lang, "")), ""); var currVal_2 = (ɵnov(_v, 2).maxlength ? ɵnov(_v, 2).maxlength : null); var currVal_3 = ɵnov(_v, 7).ngClassUntouched; var currVal_4 = ɵnov(_v, 7).ngClassTouched; var currVal_5 = ɵnov(_v, 7).ngClassPristine; var currVal_6 = ɵnov(_v, 7).ngClassDirty; var currVal_7 = ɵnov(_v, 7).ngClassValid; var currVal_8 = ɵnov(_v, 7).ngClassInvalid; var currVal_9 = ɵnov(_v, 7).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7, currVal_8, currVal_9); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_66(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 5, "farris-text", [["formControlName", "mompdfFile_FileName"]], [[2, "f-component-text", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "mouseenter"]], function (_v, en, $event) { var ad = true; if (("mouseenter" === en)) {
                    var pd_0 = (ɵnov(_v, 1).changeTitle($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_TextComponent_0, RenderType_TextComponent)), ɵdid(1, 4440064, null, 0, TextComponent, [DateTimeHelperService, NumberHelperService, Injector, NgZone], { autoSize: [0, "autoSize"], maxHeight: [1, "maxHeight"], type: [2, "type"] }, null), ɵprd(1024, null, NG_VALUE_ACCESSOR, function (p0_0) { return [p0_0]; }, [TextComponent]), ɵdid(3, 671744, null, 0, FormControlName, [[3, ControlContainer], [8, null], [8, null], [6, NG_VALUE_ACCESSOR], [2, ɵangular_packages_forms_forms_k]], { name: [0, "name"] }, null), ɵprd(2048, null, NgControl, null, [FormControlName]), ɵdid(5, 16384, null, 0, NgControlStatus, [[4, NgControl]], null, null)], function (_ck, _v) { var currVal_8 = false; var currVal_9 = 500; var currVal_10 = "string"; _ck(_v, 1, 0, currVal_8, currVal_9, currVal_10); var currVal_11 = "mompdfFile_FileName"; _ck(_v, 3, 0, currVal_11); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).cls; var currVal_1 = ɵnov(_v, 5).ngClassUntouched; var currVal_2 = ɵnov(_v, 5).ngClassTouched; var currVal_3 = ɵnov(_v, 5).ngClassPristine; var currVal_4 = ɵnov(_v, 5).ngClassDirty; var currVal_5 = ɵnov(_v, 5).ngClassValid; var currVal_6 = ɵnov(_v, 5).ngClassInvalid; var currVal_7 = ɵnov(_v, 5).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_63(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 19, "div", [["class", "col-12 col-md-6 col-xl-6 col-el-6"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 18, "div", [["class", "farris-group-wrap"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 17, "div", [["class", "form-group farris-form-group"]], null, null, null, null, null)), ɵdid(3, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(4, { "form-group--has-tips": 0 }), (_l()(), ɵeld(5, 0, null, null, 6, "label", [["class", "col-form-label"], ["for", "mompdfFile_FileName_9ea9650f_3qrl"]], [[8, "title", 0]], null, null, null, null)), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_64)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(9, 0, null, null, 2, "span", [["class", "farris-label-text"]], null, null, null, null, null)), (_l()(), ɵted(10, null, ["", ""])), ɵppd(11, 3), (_l()(), ɵeld(12, 0, null, null, 7, "div", [["class", "farris-input-wrap"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_65)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵeld(15, 0, null, null, 1, "validationMessage", [], [[8, "hidden", 0]], null, null, View_ValidationMessageComponent_0, RenderType_ValidationMessageComponent)), ɵdid(16, 573440, null, 0, ValidationMessageComponent, [ElementRef], { errors: [0, "errors"] }, null), (_l()(), ɵeld(17, 0, null, null, 0, "div", [["class", "farris-feedback"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_66)), ɵdid(19, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_0 = "form-group farris-form-group"; var currVal_1 = _ck(_v, 4, 0, false); _ck(_v, 3, 0, currVal_0, currVal_1); var currVal_3 = false; _ck(_v, 8, 0, currVal_3); var currVal_5 = _co.viewModel.stateMachine["editable"]; _ck(_v, 14, 0, currVal_5); var currVal_7 = _co.viewModel.form.getCardControlErrors("mompdfFile_FileName"); _ck(_v, 16, 0, currVal_7); var currVal_8 = !_co.viewModel.stateMachine["editable"]; _ck(_v, 19, 0, currVal_8); }, function (_ck, _v) { var _co = _v.component; var currVal_2 = ɵinlineInterpolate(1, "", ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_mompdfFile_FileName_9ea9650f_3qrl", _co.lang, "\u9644\u4EF6\u540D\u79F0")), ""); _ck(_v, 5, 0, currVal_2); var currVal_4 = ɵunv(_v, 10, 0, _ck(_v, 11, 0, ɵnov(_v.parent.parent.parent, 1), "modalcontainer_0549_dgyjyheattreatmenttfrom_mompdfFile_FileName_9ea9650f_3qrl", _co.lang, "\u9644\u4EF6\u540D\u79F0")); _ck(_v, 10, 0, currVal_4); var currVal_6 = !_co.viewModel.form.isShowValidationMsg; _ck(_v, 15, 0, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_2(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 51, "div", [["class", "f-form-layout farris-form farris-form-controls-inline"], ["id", "basic-form-layout"]], [[2, "farris-form-controls-inline", null], [2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "submit"], [null, "reset"]], function (_v, en, $event) { var ad = true; if (("submit" === en)) {
                    var pd_0 = (ɵnov(_v, 1).onSubmit($event) !== false);
                    ad = (pd_0 && ad);
                } if (("reset" === en)) {
                    var pd_1 = (ɵnov(_v, 1).onReset() !== false);
                    ad = (pd_1 && ad);
                } return ad; }, null, null)), ɵdid(1, 540672, null, 0, FormGroupDirective, [[8, null], [8, null]], { form: [0, "form"] }, null), ɵprd(2048, null, ControlContainer, null, [FormGroupDirective]), ɵdid(3, 16384, null, 0, NgControlStatusGroup, [[4, ControlContainer]], null, null), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_3)), ɵdid(5, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(6, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_7)), ɵdid(8, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(9, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_11)), ɵdid(11, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(12, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_15)), ɵdid(14, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(15, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_19)), ɵdid(17, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(18, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_23)), ɵdid(20, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(21, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_27)), ɵdid(23, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(24, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_31)), ɵdid(26, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(27, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_35)), ɵdid(29, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(30, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_39)), ɵdid(32, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(33, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_43)), ɵdid(35, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(36, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_47)), ɵdid(38, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(39, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_51)), ɵdid(41, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(42, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_55)), ɵdid(44, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(45, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_59)), ɵdid(47, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(48, 3), (_l()(), ɵand(16777216, null, null, 2, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_63)), ɵdid(50, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), ɵppd(51, 3)], function (_ck, _v) { var _co = _v.component; var currVal_8 = _co.viewModel.form; _ck(_v, 1, 0, currVal_8); var currVal_9 = ɵunv(_v, 5, 0, _ck(_v, 6, 0, ɵnov(_v.parent.parent, 0), true, "momHeatNumber_0ce9dbb5_sy0i", _co.tracker["momHeatNumber_0ce9dbb5_sy0i"])); _ck(_v, 5, 0, currVal_9); var currVal_10 = ɵunv(_v, 8, 0, _ck(_v, 9, 0, ɵnov(_v.parent.parent, 0), true, "momPage_11be0055_7p0u", _co.tracker["momPage_11be0055_7p0u"])); _ck(_v, 8, 0, currVal_10); var currVal_11 = ɵunv(_v, 11, 0, _ck(_v, 12, 0, ɵnov(_v.parent.parent, 0), true, "momMaterial_b1fe3831_n4yj", _co.tracker["momMaterial_b1fe3831_n4yj"])); _ck(_v, 11, 0, currVal_11); var currVal_12 = ɵunv(_v, 14, 0, _ck(_v, 15, 0, ɵnov(_v.parent.parent, 0), true, "momHeatPreservation_0797d3ec_y2dg", _co.tracker["momHeatPreservation_0797d3ec_y2dg"])); _ck(_v, 14, 0, currVal_12); var currVal_13 = ɵunv(_v, 17, 0, _ck(_v, 18, 0, ɵnov(_v.parent.parent, 0), true, "momLowerLimit_c2298afb_ie24", _co.tracker["momLowerLimit_c2298afb_ie24"])); _ck(_v, 17, 0, currVal_13); var currVal_14 = ɵunv(_v, 20, 0, _ck(_v, 21, 0, ɵnov(_v.parent.parent, 0), true, "momUpperLimit_85003dff_5w40", _co.tracker["momUpperLimit_85003dff_5w40"])); _ck(_v, 20, 0, currVal_14); var currVal_15 = ɵunv(_v, 23, 0, _ck(_v, 24, 0, ɵnov(_v.parent.parent, 0), true, "momAddTime_e9216e7c_2szl", _co.tracker["momAddTime_e9216e7c_2szl"])); _ck(_v, 23, 0, currVal_15); var currVal_16 = ɵunv(_v, 26, 0, _ck(_v, 27, 0, ɵnov(_v.parent.parent, 0), true, "momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn", _co.tracker["momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn"])); _ck(_v, 26, 0, currVal_16); var currVal_17 = ɵunv(_v, 29, 0, _ck(_v, 30, 0, ɵnov(_v.parent.parent, 0), true, "momInStoveTemp_38e2c512_p5j3", _co.tracker["momInStoveTemp_38e2c512_p5j3"])); _ck(_v, 29, 0, currVal_17); var currVal_18 = ɵunv(_v, 32, 0, _ck(_v, 33, 0, ɵnov(_v.parent.parent, 0), true, "momInterrogSpeed_9cd741b8_g85v", _co.tracker["momInterrogSpeed_9cd741b8_g85v"])); _ck(_v, 32, 0, currVal_18); var currVal_19 = ɵunv(_v, 35, 0, _ck(_v, 36, 0, ɵnov(_v.parent.parent, 0), true, "momHoldingTime_22c11620_9ztb", _co.tracker["momHoldingTime_22c11620_9ztb"])); _ck(_v, 35, 0, currVal_19); var currVal_20 = ɵunv(_v, 38, 0, _ck(_v, 39, 0, ɵnov(_v.parent.parent, 0), true, "momCoolingRate_e99389d8_afja", _co.tracker["momCoolingRate_e99389d8_afja"])); _ck(_v, 38, 0, currVal_20); var currVal_21 = ɵunv(_v, 41, 0, _ck(_v, 42, 0, ɵnov(_v.parent.parent, 0), true, "momCoolingType_6ccbad9a_22sk", _co.tracker["momCoolingType_6ccbad9a_22sk"])); _ck(_v, 41, 0, currVal_21); var currVal_22 = ɵunv(_v, 44, 0, _ck(_v, 45, 0, ɵnov(_v.parent.parent, 0), true, "momOutStoveTemp_4bf3905f_76in", _co.tracker["momOutStoveTemp_4bf3905f_76in"])); _ck(_v, 44, 0, currVal_22); var currVal_23 = ɵunv(_v, 47, 0, _ck(_v, 48, 0, ɵnov(_v.parent.parent, 0), true, "momNotes_1a936b51_379v", _co.tracker["momNotes_1a936b51_379v"])); _ck(_v, 47, 0, currVal_23); var currVal_24 = ɵunv(_v, 50, 0, _ck(_v, 51, 0, ɵnov(_v.parent.parent, 0), true, "mompdfFile_FileName_9ea9650f_3qrl", _co.tracker["mompdfFile_FileName_9ea9650f_3qrl"])); _ck(_v, 50, 0, currVal_24); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ((_co.lang === "zh-CHS") || (_co.lang === "zh-CHT")); var currVal_1 = ɵnov(_v, 3).ngClassUntouched; var currVal_2 = ɵnov(_v, 3).ngClassTouched; var currVal_3 = ɵnov(_v, 3).ngClassPristine; var currVal_4 = ɵnov(_v, 3).ngClassDirty; var currVal_5 = ɵnov(_v, 3).ngClassValid; var currVal_6 = ɵnov(_v, 3).ngClassInvalid; var currVal_7 = ɵnov(_v, 3).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6, currVal_7); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_1(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 11, "farris-section", [["class", "f-section-form f-section-in-mainsubcard"], ["id", "basic-form-section"], ["sectionRef", ""]], [[2, "f-section", null], [2, "f-section-maximize", null], [2, "f-section-fill", null], [2, "f-section-accordion", null], [2, "f-state-collapse", null], [2, "f-section-custom-accordion", null]], null, null, View_FarrisSectionComponent_0, RenderType_FarrisSectionComponent)), ɵdid(1, 245760, null, 7, FarrisSectionComponent, [[2, Injector]], { mainTitle: [0, "mainTitle"], subTitle: [1, "subTitle"], showHeader: [2, "showHeader"], enableMaximize: [3, "enableMaximize"], fill: [4, "fill"], expandStatus: [5, "expandStatus"], index: [6, "index"] }, null), ɵqud(335544320, 2, { headerDirective: 0 }), ɵqud(335544320, 3, { headerTitleDirective: 0 }), ɵqud(335544320, 4, { headerContentDirective: 0 }), ɵqud(335544320, 5, { headerToolbarDirective: 0 }), ɵqud(335544320, 6, { extendDirective: 0 }), ɵqud(335544320, 7, { contentDirective: 0 }), ɵqud(335544320, 8, { viewChangeDirective: 0 }), ɵdid(9, 4407296, null, 0, SectionComponentRefDirective, [Injector, FarrisSectionComponent, ElementRef, FrameContext], null, null), (_l()(), ɵand(16777216, null, 0, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_2)), ɵdid(11, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_6 = _co.SectionbasicformsectionMainTitle; var currVal_7 = _co.SectionbasicformsectionSubTitle; var currVal_8 = true; var currVal_9 = false; var currVal_10 = false; var currVal_11 = true; var currVal_12 = _co.index; _ck(_v, 1, 0, currVal_6, currVal_7, currVal_8, currVal_9, currVal_10, currVal_11, currVal_12); _ck(_v, 9, 0); var currVal_13 = true; _ck(_v, 11, 0, currVal_13); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).baseCls; var currVal_1 = ɵnov(_v, 1).maxStatusCls; var currVal_2 = ɵnov(_v, 1).fillCls; var currVal_3 = ɵnov(_v, 1).enableAccordionCls; var currVal_4 = ɵnov(_v, 1).enableCollapseCls; var currVal_5 = ɵnov(_v, 1).enableCustomAccordionCls; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_0(_l) { return ɵvid(0, [ɵpid(0, ElementVisibilityPipe, [Injector, FormElementRegistry, ViewRuleRegistry, [2, FrameContext]]), ɵpid(0, Modalcontainer0549dgyjyheattreatmenttfromLangPipe, [TranslateService, HttpClient]), ɵpid(0, ElementRequiredPipe, [Injector, FormElementRegistry, ViewRuleRegistry]), ɵpid(0, ElementReadonlyPipe, [Injector, FormElementRegistry, ViewRuleRegistry]), ɵqud(402653184, 1, { momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn: 0 }), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_1)), ɵdid(6, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 6, 0, currVal_0); }, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_Host_0(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 84, "app-basicformcomponent", [], [[8, "className", 0]], null, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_0, RenderType_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent)), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, ViewModel, Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodel, []), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, Form, Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm, []), ɵprd(4608, null, UIState, Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelUIState, []), ɵprd(512, null, Modalcontainer0549dgyjyheattreatmenttfromLangService, Modalcontainer0549dgyjyheattreatmenttfromLangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(2048, null, Repository, null, [Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentRepository]), ɵprd(131584, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(512, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(512, null, FormControlService, FormControlService, []), ɵprd(512, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(512, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵdid(81, 4440064, null, 0, Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent, [WizardService, KeybindingService, Modalcontainer0549dgyjyheattreatmenttfromLangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FocusInvalidService, ComponentManagerService, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "DgYjyheatTreatmentTFrom-605t-component_dgyjyheattreatmenttfrom_basic-form-component", []), ɵprd(256, null, NAMESPACE, "DgYjyheatTreatmentTFrom-605t-component_dgyjyheattreatmenttfrom", []), ɵprd(256, null, EXCEPTION_HANDLER, null, [])], function (_ck, _v) { _ck(_v, 81, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 81).cls; _ck(_v, 0, 0, currVal_0); }); }
            var Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponentNgFactory = ɵccf("app-basicformcomponent", Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_Host_0, {}, {}, []);

            /**
             * @fileoverview This file was generated by the Angular template compiler. Do not edit.
             *
             * @suppress {suspiciousCode,uselessCode,missingProperties,missingOverride,checkTypes}
             * tslint:disable
             */ 
            var styles_Modalcontainer0549dgyjyheattreatmenttfromRootComponent = [styles$2];
            var RenderType_Modalcontainer0549dgyjyheattreatmenttfromRootComponent = ɵcrt({ encapsulation: 0, styles: styles_Modalcontainer0549dgyjyheattreatmenttfromRootComponent, data: {} });
            function View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_4(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 12, "div", [["class", "f-title"], ["id", "header-title-container"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 1, "span", [["class", "f-title-icon f-text-orna-bill"]], null, null, null, null, null)), (_l()(), ɵeld(2, 0, null, null, 0, "i", [["class", "f-icon f-icon-page-title-record"]], null, null, null, null, null)), (_l()(), ɵeld(3, 0, null, null, 2, "h4", [["class", "f-title-text"]], null, null, null, null, null)), (_l()(), ɵted(4, null, ["", ""])), ɵppd(5, 3), (_l()(), ɵeld(6, 0, null, null, 6, "div", [["class", "f-title-pagination"]], null, null, null, null, null)), (_l()(), ɵeld(7, 0, null, null, 2, "span", [["class", "f-icon f-icon-arrow-w"]], null, [[null, "click"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("click" === en)) {
                    var pd_0 = ((_co.viewModel.stateMachine["canEdit"] && _co.viewModel.ChangeItem1()) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, null, null)), ɵdid(8, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(9, { "f-state-disabled": 0 }), (_l()(), ɵeld(10, 0, null, null, 2, "span", [["class", "f-icon f-icon-arrow-e"]], null, [[null, "click"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("click" === en)) {
                    var pd_0 = ((_co.viewModel.stateMachine["canEdit"] && _co.viewModel.ChangeItem2()) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, null, null)), ɵdid(11, 278528, null, 0, NgClass, [IterableDiffers, KeyValueDiffers, ElementRef, Renderer2], { klass: [0, "klass"], ngClass: [1, "ngClass"] }, null), ɵpod(12, { "f-state-disabled": 0 })], function (_ck, _v) { var _co = _v.component; var currVal_1 = "f-icon f-icon-arrow-w"; var currVal_2 = _ck(_v, 9, 0, !_co.viewModel.stateMachine["canEdit"]); _ck(_v, 8, 0, currVal_1, currVal_2); var currVal_3 = "f-icon f-icon-arrow-e"; var currVal_4 = _ck(_v, 12, 0, !_co.viewModel.stateMachine["canEdit"]); _ck(_v, 11, 0, currVal_3, currVal_4); }, function (_ck, _v) { var _co = _v.component; var currVal_0 = ɵunv(_v, 4, 0, _ck(_v, 5, 0, ɵnov(_v.parent.parent.parent.parent, 0), "title", _co.lang, "\u70ED\u5904\u7406\u5178\u5361\u7EF4\u62A4")); _ck(_v, 4, 0, currVal_0); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_5(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 3, "f-response-toolbar", [["class", "col-7 f-toolbar"], ["id", "page-header-toolbar"]], [[2, "f-response-toolbar", null], [2, "position-relative", null]], [[null, "rtClickEvent"]], function (_v, en, $event) { var ad = true; var _co = _v.component; if (("rtClickEvent" === en)) {
                    var pd_0 = (_co.pageHeaderToolbarClickHandler($event) !== false);
                    ad = (pd_0 && ad);
                } return ad; }, View_ResponseToolbarComponent_0, RenderType_ResponseToolbarComponent)), ɵdid(1, 13090816, [["responsebar", 4]], 0, ResponseToolbarComponent, [ElementRef, Renderer2, ChangeDetectorRef, LocaleService], { datas: [0, "datas"], btnState: [1, "btnState"], btnVisible: [2, "btnVisible"], buttonSize: [3, "buttonSize"], popDirection: [4, "popDirection"] }, { rtClickEvent: "rtClickEvent" }), ɵppd(2, 3), ɵppd(3, 3)], function (_ck, _v) { var _co = _v.component; var currVal_2 = _co.pageHeaderToolbarToolbarItems; var currVal_3 = ɵunv(_v, 1, 1, _ck(_v, 2, 0, ɵnov(_v.parent.parent.parent.parent, 1), _co.pageHeaderToolbarToolbarItemsStates, "page-header-toolbar", _co.tracker["page-header-toolbar"])); var currVal_4 = ɵunv(_v, 1, 2, _ck(_v, 3, 0, ɵnov(_v.parent.parent.parent.parent, 2), _co.pageHeaderToolbarToolbarItemsVisibleStates, "page-header-toolbar", _co.tracker["page-header-toolbar"])); var currVal_5 = "default"; var currVal_6 = "default"; _ck(_v, 1, 0, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 1).frtCls; var currVal_1 = ɵnov(_v, 1).prCls; _ck(_v, 0, 0, currVal_0, currVal_1); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_3(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 4, "div", [["class", "f-page-header-base"], ["id", "header-nav"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_4)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_5)), ɵdid(4, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); var currVal_1 = true; _ck(_v, 4, 0, currVal_1); }, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_2(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 2, "div", [["class", "f-page-header"], ["id", "page-header"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_3)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); }, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_7(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 85, "div", [["class", "f-struct-like-card"], ["id", "like-card-container"]], null, null, null, null, null)), (_l()(), ɵeld(1, 0, null, null, 84, "app-basicformcomponent", [], [[8, "className", 0]], null, null, View_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent_0, RenderType_Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent)), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, ViewModel, Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodel, []), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, Form, Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelForm, []), ɵprd(4608, null, UIState, Modalcontainer0549dgyjyheattreatmenttfromBasicFormViewmodelUIState, []), ɵprd(512, null, Modalcontainer0549dgyjyheattreatmenttfromLangService, Modalcontainer0549dgyjyheattreatmenttfromLangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(2048, null, Repository, null, [Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentRepository]), ɵprd(131584, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(512, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(512, null, FormControlService, FormControlService, []), ɵprd(512, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(512, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵdid(82, 4440064, null, 0, Modalcontainer0549dgyjyheattreatmenttfromBasicFormComponent, [WizardService, KeybindingService, Modalcontainer0549dgyjyheattreatmenttfromLangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FocusInvalidService, ComponentManagerService, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "DgYjyheatTreatmentTFrom-605t-component_dgyjyheattreatmenttfrom_basic-form-component", []), ɵprd(256, null, NAMESPACE, "DgYjyheatTreatmentTFrom-605t-component_dgyjyheattreatmenttfrom", []), ɵprd(256, null, EXCEPTION_HANDLER, null, [])], function (_ck, _v) { _ck(_v, 82, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 82).cls; _ck(_v, 1, 0, currVal_0); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_6(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 2, "div", [["class", "f-page-main"], ["id", "main-container"]], null, null, null, null, null)), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_7)), ɵdid(2, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 2, 0, currVal_0); }, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_1(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 7, "div", [["class", "f-page f-page-card f-page-is-mainsubcard"], ["id", "root-layout"]], [[2, "ng-untouched", null], [2, "ng-touched", null], [2, "ng-pristine", null], [2, "ng-dirty", null], [2, "ng-valid", null], [2, "ng-invalid", null], [2, "ng-pending", null]], [[null, "submit"], [null, "reset"]], function (_v, en, $event) { var ad = true; if (("submit" === en)) {
                    var pd_0 = (ɵnov(_v, 1).onSubmit($event) !== false);
                    ad = (pd_0 && ad);
                } if (("reset" === en)) {
                    var pd_1 = (ɵnov(_v, 1).onReset() !== false);
                    ad = (pd_1 && ad);
                } return ad; }, null, null)), ɵdid(1, 540672, null, 0, FormGroupDirective, [[8, null], [8, null]], { form: [0, "form"] }, null), ɵprd(2048, null, ControlContainer, null, [FormGroupDirective]), ɵdid(3, 16384, null, 0, NgControlStatusGroup, [[4, ControlContainer]], null, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_2)), ɵdid(5, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_6)), ɵdid(7, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var _co = _v.component; var currVal_7 = _co.viewModel.form; _ck(_v, 1, 0, currVal_7); var currVal_8 = true; _ck(_v, 5, 0, currVal_8); var currVal_9 = true; _ck(_v, 7, 0, currVal_9); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 3).ngClassUntouched; var currVal_1 = ɵnov(_v, 3).ngClassTouched; var currVal_2 = ɵnov(_v, 3).ngClassPristine; var currVal_3 = ɵnov(_v, 3).ngClassDirty; var currVal_4 = ɵnov(_v, 3).ngClassValid; var currVal_5 = ɵnov(_v, 3).ngClassInvalid; var currVal_6 = ɵnov(_v, 3).ngClassPending; _ck(_v, 0, 0, currVal_0, currVal_1, currVal_2, currVal_3, currVal_4, currVal_5, currVal_6); }); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_0(_l) { return ɵvid(0, [ɵpid(0, Modalcontainer0549dgyjyheattreatmenttfromLangPipe, [TranslateService, HttpClient]), ɵpid(0, ToolbarUsabilityPipe, [Injector, FormElementRegistry, ViewRuleRegistry, FrameContext]), ɵpid(0, ToolbarVisibilityPipe, [Injector, FormElementRegistry, ViewRuleRegistry, FrameContext]), (_l()(), ɵand(16777216, null, null, 1, null, View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_1)), ɵdid(4, 16384, null, 0, NgIf, [ViewContainerRef, TemplateRef], { ngIf: [0, "ngIf"] }, null)], function (_ck, _v) { var currVal_0 = true; _ck(_v, 4, 0, currVal_0); }, null); }
            function View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_Host_0(_l) { return ɵvid(0, [(_l()(), ɵeld(0, 0, null, null, 135, "app-dgyjyheattreatmenttfrom605tcomponentdgyjyheattreatmenttfromrootcomponent", [], [[8, "className", 0]], null, null, View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_0, RenderType_Modalcontainer0549dgyjyheattreatmenttfromRootComponent)), ɵprd(4608, null, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵprd(135680, null, FrameContext, FrameContext, [Injector, [3, FrameContext]]), ɵprd(4608, null, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵprd(4608, null, ViewModel, Modalcontainer0549dgyjyheattreatmenttfromRootViewmodel, []), ɵprd(4608, null, CommandService, CommandService, [ViewModel, AppContext]), ɵprd(4608, null, CardDataService, CardDataService, [FormMessageService, FrameContext, FormLoadingService, FormNotifyService, [2, LanguageService], FormErrorService, RuntimeFrameworkService, CommandService]), ɵprd(4608, null, NavigationMiddlewareService, NavigationMiddlewareService, [NavigationService, FrameContext, FormMessageService, [2, LanguageService], CardDataService]), ɵprd(4608, null, StateMachineService, StateMachineService, [[2, StateMachine]]), ɵprd(135680, null, Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentRepository, Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentRepository, [Injector]), ɵprd(6144, null, Repository, null, [Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentRepository]), ɵprd(4608, null, ValidationService, ValidationService, [Repository, FrameContext, [2, FormNotifyService], [2, LanguageService]]), ɵprd(4608, null, EndEditService, EndEditService, [FrameContext]), ɵprd(4608, null, PaginationService, PaginationService, [Injector, FrameContext]), ɵprd(4608, null, ChangeItemService, ChangeItemService, [Repository, FrameContext, FormNotifyService, LanguageService]), ɵprd(135680, null, BindingData, BindingData, []), ɵprd(4608, null, ListDataService, ListDataService, [FormMessageService, Repository, BindingData, FormLoadingService, [2, LanguageService], FormNotifyService, FormErrorService, ViewModel, FilterConditionService]), ɵprd(4608, null, DgYjyheatTreatmentTFromFrmControllerService, DgYjyheatTreatmentTFromFrmControllerService, [FrameContext, CommandService]), ɵprd(4608, null, AttachmentDataService, AttachmentDataService, [FrameContext, FormLoadingService]), ɵprd(4608, null, AttachmentService, AttachmentService, [FrameContext, AttachmentDataService, FormNotifyService, UploadDialogService, [2, DownloadService]]), ɵprd(5120, null, COMMAND_HANDLERS_TOKEN, function (p0_0, p0_1, p1_0, p1_1, p2_0, p2_1, p3_0, p3_1, p4_0, p4_1, p5_0, p5_1, p6_0, p6_1, p6_2, p6_3, p7_0, p7_1, p7_2, p7_3, p7_4, p8_0, p8_1, p8_2, p8_3, p9_0, p9_1, p9_2, p9_3, p10_0, p10_1, p10_2, p10_3, p10_4, p11_0, p11_1, p11_2, p11_3, p11_4, p12_0, p13_0, p13_1, p14_0, p15_0) { return [new Modalcontainer0549dgyjyheattreatmenttfromLoad1Handler(p0_0, p0_1), new Modalcontainer0549dgyjyheattreatmenttfromLoadAndAdd1Handler(p1_0, p1_1), new Modalcontainer0549dgyjyheattreatmenttfromLoadAndView1Handler(p2_0, p2_1), new Modalcontainer0549dgyjyheattreatmenttfromLoadAndEdit1Handler(p3_0, p3_1), new Modalcontainer0549dgyjyheattreatmenttfromAdd1Handler(p4_0, p4_1), new Modalcontainer0549dgyjyheattreatmenttfromEdit1Handler(p5_0, p5_1), new Modalcontainer0549dgyjyheattreatmenttfromSave1Handler(p6_0, p6_1, p6_2, p6_3), new Modalcontainer0549dgyjyheattreatmenttfromCancel1Handler(p7_0, p7_1, p7_2, p7_3, p7_4), new Modalcontainer0549dgyjyheattreatmenttfromChangeItem1Handler(p8_0, p8_1, p8_2, p8_3), new Modalcontainer0549dgyjyheattreatmenttfromChangeItem2Handler(p9_0, p9_1, p9_2, p9_3), new Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose1Handler(p10_0, p10_1, p10_2, p10_3, p10_4), new Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelSaveAndClose2Handler(p11_0, p11_1, p11_2, p11_3, p11_4), new Modalcontainer0549dgyjyheattreatmenttfromtoolBarItemClickHandler(p12_0), new Modalcontainer0549dgyjyheattreatmenttfromrootviewmodelClose2Handler(p13_0, p13_1), new Modalcontainer0549dgyjyheattreatmenttfromrootUploadAndUpdateRow1Handler(p14_0), new Modalcontainer0549dgyjyheattreatmenttfromrootPreviewByAttachmentInfoFieldPath1Handler(p15_0)]; }, [NavigationMiddlewareService, CommandService, CardDataService, StateMachineService, CardDataService, StateMachineService, CardDataService, StateMachineService, CardDataService, StateMachineService, CardDataService, StateMachineService, ValidationService, EndEditService, CardDataService, StateMachineService, ValidationService, EndEditService, PaginationService, CardDataService, StateMachineService, ChangeItemService, PaginationService, CardDataService, StateMachineService, ChangeItemService, PaginationService, CardDataService, StateMachineService, ValidationService, ListDataService, EndEditService, NavigationService, StateMachineService, ValidationService, ListDataService, EndEditService, NavigationService, StateMachineService, DgYjyheatTreatmentTFromFrmControllerService, EndEditService, NavigationService, AttachmentService, AttachmentService]), ɵprd(4608, null, CommandHandlerRegistry, CommandHandlerRegistry, [[2, COMMAND_HANDLERS_TOKEN]]), ɵprd(4608, null, CommandHandlerExtenderRegistry, CommandHandlerExtenderRegistry, [[2, COMMAND_HANDLER_EXTENDERS_TOKEN]]), ɵprd(4608, null, CommandHandlerFactory, CommandHandlerFactory, [CommandHandlerRegistry, CommandHandlerExtenderRegistry, FrameContext, VariableParseService]), ɵprd(4608, null, CommandBus, CommandBus, [CommandHandlerFactory]), ɵprd(4608, null, BindingPathService, BindingPathService, [Injector, AppContext, Repository]), ɵprd(4608, null, FormControlService, FormControlService, []), ɵprd(4608, null, FrameContextService, FrameContextService, [Injector, AppContext, FrameContext, Repository, BindingPathService, FormControlService]), ɵprd(4608, null, FocusInvalidService, FocusInvalidService, [Repository, FrameContext, FrameContextService, FormControlService]), ɵprd(4608, null, UIStateService, UIStateService, []), ɵprd(4608, null, BindingDataService, BindingDataService, [BindingData, AppContext]), ɵprd(4608, null, EntityTraversingService, EntityTraversingService, [FrameContext]), ɵprd(4608, null, EntityManipulationService, EntityManipulationService, [FrameContext]), ɵprd(4608, null, EntityAggregationService, EntityAggregationService, [FrameContext]), ɵprd(4608, null, EntityListService, EntityListService, [BindingData]), ɵprd(4608, null, EntityService, EntityService, [FrameContext]), ɵprd(4608, null, TreeDataService, TreeDataService, [FrameContext, FormMessageService, FormLoadingService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, SubTreeDataService, SubTreeDataService, [FrameContext, ViewModel, FormMessageService, FormLoadingService, FormErrorService, FormNotifyService, [2, LanguageService]]), ɵprd(4608, null, SubListDataService, SubListDataService, [FormMessageService, Repository, FormLoadingService, ViewModel, [2, LanguageService], FormNotifyService, FormErrorService]), ɵprd(4608, null, RemoveDataService, RemoveDataService, [FrameContext]), ɵprd(4608, null, SaveDataService, SaveDataService, [FrameContext]), ɵprd(4608, null, EditDataService, EditDataService, [FrameContext]), ɵprd(4608, null, FilterConditionDataService, FilterConditionDataService, [ViewModel, FilterConditionService, CommandService]), ɵprd(4608, null, RemoteSummaryService, RemoteSummaryService, [ViewModel]), ɵprd(4608, null, BeActionService, BeActionService, [Repository, FormLoadingService, FormMessageService, FormNotifyService, FormErrorService, [2, LanguageService]]), ɵprd(4608, null, WFSubmiteService, WFSubmiteService, [Injector, ComponentFactoryResolver, BsModalService, [2, I18nService$1]]), ɵprd(4608, null, WFFlowchartService, WFFlowchartService, [MessagerService, Injector, ComponentFactoryResolver, BsModalService]), ɵprd(4608, null, ApproveService, ApproveService, [FormLoadingService, BeActionService, FormMessageService, FormNotifyService, [2, LanguageService], FormErrorService, FrameContext, [2, WFSubmiteService], [2, WFFlowchartService], [2, WfTaskHandlerService]]), ɵprd(4608, null, CloudprintService, CloudprintService, [ɵa$1, ComponentFactoryResolver, ɵb$1, ɵc$1, Injector, ApplicationRef, NotifyService, AppService, [2, ɵl], BsModalService]), ɵprd(4608, null, PrintService, PrintService, [FormMessageService, LanguageService, CloudprintService, [2, FormNotifyService]]), ɵprd(4608, null, FileService, FileService, [FrameContext, AttachmentDataService, EntityService, SubListDataService, FormNotifyService, LanguageService, ListDataService, [2, FormLoadingService]]), ɵprd(4608, null, GridMiddlewareService, GridMiddlewareService, [FrameContext, FormMessageService, [2, LanguageService], ViewModel, CommandService]), ɵprd(4608, null, SidebarService, SidebarService, [FrameContext, FarrisSidebarService, FormMessageService, [2, LanguageService]]), ɵprd(4608, null, FarrisFormService, FarrisFormService, [[2, FARRIS_FORM_COMPONENTS]]), ɵprd(4608, null, DialogService, DialogService, [BsModalService, FarrisFormService, ComponentFactoryResolver, FrameContext, [2, Injector]]), ɵprd(4608, null, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵprd(4608, null, AuthorityService, AuthorityService, []), ɵprd(4608, null, FrameworkSessionService, FrameworkSessionService, [[2, SessionService]]), ɵprd(4608, null, QUERYSOLUTION_HANDLER_TOKEN, ɵb, [FrameContext, FrameworkSessionService]), ɵprd(4608, null, LISTFILTER_HANDLER_TOKEN, ɵc, [FrameContext]), ɵprd(4608, null, BatchEditDialogService, BatchEditDialogService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService]), ɵprd(4608, null, BatchEditService, BatchEditService, [Injector, ComponentManagerService, ViewModel, Repository, BatchEditDialogService, DateTimeHelperService, LanguageService, FormNotifyService, UploadService]), ɵprd(4608, null, DiscussionGroupService, DiscussionGroupService, [Injector, FrameContext, FormLoadingService, RuntimeFrameworkService]), ɵprd(4608, null, DataGridService, DataGridService, []), ɵprd(4608, null, FormAttentionService, FormAttentionService, [Injector, FrameContext, AttentionService]), ɵprd(4608, null, FeatureEditorService, FeatureEditorService, [Injector, BsModalService, ComponentFactoryResolver, LocaleService, I18nService]), ɵprd(4608, null, FeatureDataService, FeatureDataService, [Injector, FeatureRepository, [2, LOCALE_ID]]), ɵprd(4608, null, FeatureEditService, FeatureEditService, [Injector, FeatureEditorService, FeatureDataService, FormLoadingService, FormNotifyService, LanguageService]), ɵprd(5120, null, RESOLVER_TOKEN, function (p0_0) { return [new EntityDependencyResolver(p0_0), new StateDependencyResolver(), new CommentDependencyResolver()]; }, [Repository]), ɵprd(4608, null, ResolverRegistry, ResolverRegistry, [Injector, [2, RESOLVER_TOKEN]]), ɵprd(4608, null, ResolveService, ResolveService, [Injector, ResolverRegistry]), ɵprd(4608, null, ExpressionExecutor, ExpressionExecutor, []), ɵprd(4608, null, ExpressionService, ExpressionService, [Injector, ResolveService, FrameContext, ExpressionExecutor]), ɵprd(4608, null, PopUpService, PopUpService, [Injector, FrameContext, Repository, LanguageService, FormMessageService]), ɵprd(4608, null, DirtyCheckingService, DirtyCheckingService, [Injector, ChangeDetectorRef, ApplicationRef]), ɵprd(4608, null, FormService, FormService, [Injector, AppContext, Repository]), ɵprd(4608, null, ViewModelService, ViewModelService, []), ɵprd(4608, null, FORM_MANIFEST_SERVICE_TOKEN, FormManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, FormExpressionManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, MESSAGE_SERVICE_TOKEN, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵprd(4608, null, NOTIFY_SERVICE_TOKEN, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵprd(5120, null, FRAME_COMPONENT_INIT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3) { return [new WorkFlowMessageHandler(p0_0, p0_1, p0_2, p0_3)]; }, [Injector, FrameContext, WorkFlowMessageService, WorkFlowMessage]), ɵprd(4608, null, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN, FormElementManifestService, [Injector, FORM_PATH_TOKEN, HttpClient]), ɵprd(4608, null, ELEMENT_MANIFEST_SERVICE_TOKEN, ElementManifestService, [Injector, FrameContext, HttpClient, FORM_PATH_TOKEN, FORM_ELEMENT_MANIFEST_SERVICE_TOKEN]), ɵprd(4608, null, RuntimeFrameworkContextService, RuntimeFrameworkContextService, [Injector, RuntimeFrameworkService]), ɵprd(5120, null, RUNTIME_FRAMEWORK_CONTEXT_TOKEN, ɵa, [RuntimeFrameworkContextService]), ɵprd(4608, null, ServerSideToken, BefLookupRestService, [Repository, [2, FrameContext]]), ɵprd(4608, null, ComboServerSideToken, DefaultComboHttpService, [Repository]), ɵprd(4608, null, Form, Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelForm, []), ɵprd(4608, null, UIState, Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelUIState, []), ɵprd(4608, null, UriService, UriService, [BE_SERVER_URI_TOKEN]), ɵprd(4608, null, Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentProxy, Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentProxy, [HttpClient, UriService]), ɵprd(4608, null, Declaration, Modalcontainer0549dgyjyheattreatmenttfromEventDeclaration, []), ɵprd(6144, null, TranslateToken, null, [Modalcontainer0549dgyjyheattreatmenttfromLangService]), ɵprd(5120, null, WEBAPI_PREFIX_TOKEN, ɵ0$4, [GSPFrameworkCommonService]), ɵprd(4608, null, ExpressionResult, ExpressionResult, [Injector]), ɵprd(5120, null, LISTENER_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p0_4, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2, p3_3, p4_0, p4_1, p4_2, p4_3) { return [new UIStateChangeListener(p0_0, p0_1, p0_2, p0_3, p0_4), new RepositoryChangeListener(p1_0, p1_1, p1_2), new BindingDataChangeListener(p2_0, p2_1, p2_2), new StateMachineChangeListener(p3_0, p3_1, p3_2, p3_3), new ExpressionResultChangeListener(p4_0, p4_1, p4_2, p4_3)]; }, [Injector, UIState, NAMESPACE, FRAME_ID, BindingData, Injector, Repository, NAMESPACE, Injector, BindingData, NAMESPACE, Injector, [2, StateMachine], NAMESPACE, FRAME_ID, Injector, ExpressionResult, NAMESPACE, FRAME_ID]), ɵprd(4608, null, ViewRuleRegistry, ViewRuleRegistry, []), ɵprd(5120, null, FORM_RULE_RESOLVERS_TOKEN, function () { return [new BindingDataFormRuleResolver(), new ExpressionFormRuleResolver(), new StateMachineFormRuleResolver(), new StaticFormRuleResolver(), new UIStateFormRuleResolver()]; }, []), ɵprd(4608, null, FormRuleResolverRegistry, FormRuleResolverRegistry, [Injector, FORM_RULE_RESOLVERS_TOKEN]), ɵprd(4608, null, FormRuleResolverService, FormRuleResolverService, [Injector, FormRuleResolverRegistry]), ɵprd(4608, null, FormRuleDependencyRegistry, FormRuleDependencyRegistry, []), ɵprd(4608, null, FormElementRegistry, FormElementRegistry, [Injector, ELEMENT_MANIFEST_SERVICE_TOKEN, FormRuleResolverService, FormRuleDependencyRegistry]), ɵprd(5120, null, EFFECTOR_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2, p3_3, p4_0, p4_1, p4_2, p4_3, p5_0, p5_1, p5_2, p5_3, p5_4, p6_0, p6_1, p6_2, p6_3, p6_4, p7_0, p7_1, p7_2, p7_3, p7_4, p7_5) { return [new RepositoryEffector(p0_0, p0_1, p0_2, p0_3), new UIStateEffector(p1_0, p1_1, p1_2), new ReadonlyEffector(p2_0, p2_1, p2_2), new DependencyEffector(p3_0, p3_1, p3_2, p3_3), new RelativeEffector(p4_0, p4_1, p4_2, p4_3), new ValidateEffector(p5_0, p5_1, p5_2, p5_3, p5_4), new RequiredEffector(p6_0, p6_1, p6_2, p6_3, p6_4), new VisibleEffector(p7_0, p7_1, p7_2, p7_3, p7_4, p7_5)]; }, [Injector, Repository, NAMESPACE, BindingData, Injector, UIState, NAMESPACE, Injector, NAMESPACE, FrameContext, Injector, Repository, NAMESPACE, BindingData, Injector, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN, NAMESPACE, Injector, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN, NAMESPACE, FrameContext, Injector, Repository, NAMESPACE, FrameContext, [2, ViewRuleRegistry], Injector, NAMESPACE, FrameContext, Repository, [2, FormElementRegistry], [2, ViewRuleRegistry]]), ɵprd(4608, null, ListenerRegistry, ListenerRegistry, [[2, LISTENER_TOKEN], [2, Injector]]), ɵprd(4608, null, Listeners, Listeners, [[2, ListenerRegistry]]), ɵprd(4608, null, EffectorRegistry, EffectorRegistry, [Injector, [2, EFFECTOR_TOKEN]]), ɵprd(4608, null, EffectorFactory, EffectorFactory, [Injector, EffectorRegistry]), ɵprd(4608, null, ExpressionRegistry, ExpressionRegistry, [Injector, FORM_EXPRESSION_MANIFEST_SERVICE_TOKEN, [2, TranslateToken]]), ɵprd(4608, null, ExpressionEventEmitter, ExpressionEventEmitter, [Listeners]), ɵprd(4608, null, ExpressionManager, ExpressionManager, [Injector, ResolveService, ExpressionExecutor, ExpressionRegistry, ExpressionResult, MESSAGE_SERVICE_TOKEN, NOTIFY_SERVICE_TOKEN]), ɵprd(4608, null, ExpressionResultFactory, ExpressionResultFactory, [Injector, ExpressionRegistry, ExpressionManager, ExpressionResult]), ɵprd(5120, null, EVENT_HANDLER_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p0_4, p0_5, p0_6, p1_0, p1_1, p1_2, p1_3, p1_4, p1_5, p1_6, p2_0, p2_1, p2_2, p2_3, p2_4, p2_5, p2_6, p3_0, p3_1, p3_2, p3_3, p3_4, p3_5, p3_6, p4_0, p4_1, p4_2, p4_3, p4_4, p4_5, p4_6, p5_0, p5_1, p5_2, p5_3, p5_4, p5_5, p5_6, p6_0, p6_1, p6_2, p6_3, p6_4, p6_5, p6_6, p7_0, p7_1, p7_2, p7_3, p7_4, p7_5, p7_6, p8_0, p8_1, p8_2, p8_3, p8_4, p8_5, p8_6, p9_0, p9_1, p9_2, p9_3, p9_4, p9_5, p9_6, p10_0, p10_1, p10_2, p10_3, p10_4, p10_5, p10_6) { return [new RepositoryAddEntityEventHandler(p0_0, p0_1, p0_2, p0_3, p0_4, p0_5, p0_6), new RepositoryRemoveEntityEventHandler(p1_0, p1_1, p1_2, p1_3, p1_4, p1_5, p1_6), new EntityValueChangedEventHandler(p2_0, p2_1, p2_2, p2_3, p2_4, p2_5, p2_6), new StateValueChangedEventHandler(p3_0, p3_1, p3_2, p3_3, p3_4, p3_5, p3_6), new RepositoryLoadEventHandler(p4_0, p4_1, p4_2, p4_3, p4_4, p4_5, p4_6), new EntityUpdateEventHandler(p5_0, p5_1, p5_2, p5_3, p5_4, p5_5, p5_6), new BindingDataAppendObjectEventHandler(p6_0, p6_1, p6_2, p6_3, p6_4, p6_5, p6_6), new BindingDataValueChangeEventHandler(p7_0, p7_1, p7_2, p7_3, p7_4, p7_5, p7_6), new BindingDataRemoveObjectEventHandler(p8_0, p8_1, p8_2, p8_3, p8_4, p8_5, p8_6), new BindingDataLoadEventHandler(p9_0, p9_1, p9_2, p9_3, p9_4, p9_5, p9_6), new BindingDataSelectionChangedEventHandler(p10_0, p10_1, p10_2, p10_3, p10_4, p10_5, p10_6)]; }, [Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult, Injector, Repository, BindingData, ExpressionRegistry, EffectorFactory, ExpressionExecutor, ExpressionResult]), ɵprd(4608, null, EventHandlerRegistry, EventHandlerRegistry, [[2, EVENT_HANDLER_TOKEN]]), ɵprd(4608, null, ExpressionEngineImpl, ExpressionEngineImpl, [Injector, ExpressionRegistry, ExpressionEventEmitter, ResolverRegistry, EventHandlerRegistry, ResolveService]), ɵprd(4608, null, EventsEmitter, EventsEmitter, [Listeners]), ɵprd(4608, null, BindingPathParser, BindingPathParser, [Injector]), ɵprd(5120, null, FORM_ELEMENT_FILTERS_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p1_0, p1_1, p1_2, p2_0, p2_1, p2_2, p3_0, p3_1, p3_2) { return [new BindingDataEventFormElementFilter(p0_0, p0_1, p0_2, p0_3), new StateChangeEventFormElementFilter(p1_0, p1_1, p1_2), new StateMachineChangeFormElementFilter(p2_0, p2_1, p2_2), new ExpressionResultChangeEventFormElementFilter(p3_0, p3_1, p3_2)]; }, [Injector, FormRuleDependencyRegistry, FormElementRegistry, BindingPathParser, Injector, FormRuleDependencyRegistry, FormElementRegistry, Injector, FormRuleDependencyRegistry, FormElementRegistry, Injector, FormRuleDependencyRegistry, FormElementRegistry]), ɵprd(4608, null, FormElementFilterRegistry, FormElementFilterRegistry, [Injector, FORM_ELEMENT_FILTERS_TOKEN]), ɵprd(4608, null, FormElementFilterService, FormElementFilterService, [FormElementFilterRegistry]), ɵprd(4608, null, ViewTracker, ViewTracker, [Injector, EventsEmitter, FormElementFilterService, ChangeDetectorRef, [2, FormElementRegistry]]), ɵprd(5120, null, VIEW_RULE_EFFECTOR_TOKEN, function (p0_0, p0_1, p0_2, p0_3, p1_0, p1_1, p1_2, p1_3, p2_0, p2_1, p2_2, p2_3) { return [new ReadonlyViewRuleEffector(p0_0, p0_1, p0_2, p0_3), new RequiredViewRuleEffector(p1_0, p1_1, p1_2, p1_3), new VisibleViewRuleEffector(p2_0, p2_1, p2_2, p2_3)]; }, [Injector, BindingPathParser, FrameContext, NAMESPACE, Injector, BindingPathParser, FrameContext, NAMESPACE, Injector, BindingPathParser, FrameContext, NAMESPACE]), ɵprd(4608, null, ViewRuleEffectorRegistry, ViewRuleEffectorRegistry, [Injector, VIEW_RULE_EFFECTOR_TOKEN]), ɵprd(4608, null, ViewRuleEngine, ViewRuleEngine, [Injector, ViewRuleRegistry, FormElementRegistry, ViewRuleEffectorRegistry, ViewTracker, BindingPathParser]), ɵprd(4608, null, BACK_END_MESSAGE_HANDLER_TOKEN, BackEndMessageHandler, [Injector, FrameContext, TranslateToken]), ɵprd(512, null, Modalcontainer0549dgyjyheattreatmenttfromLangService, Modalcontainer0549dgyjyheattreatmenttfromLangService, [TranslateService]), ɵprd(512, null, LocalizationService, LocalizationService, [Injector, UserSettingsToken]), ɵprd(512, null, VerifyDetailService, VerifyDetailService, [ComponentFactoryResolver, Injector, ApplicationRef]), ɵprd(512, null, StateMachine, Modalcontainer0549dgyjyheattreatmenttfromRootViewmodelStateMachine, []), ɵdid(129, 4440064, null, 0, Modalcontainer0549dgyjyheattreatmenttfromRootComponent, [WizardService, KeybindingService, Modalcontainer0549dgyjyheattreatmenttfromLangService, ActivatedRoute, Router, ElementRef, LocalizationService, FrmI18nSettingService, FrameworkService, ApplicationParamService, VerifyDetailService, StateMachine, DomSanitizer, Injector], null, null), ɵprd(256, null, FRAME_ID, "DgYjyheatTreatmentTFrom-605t-component_dgyjyheattreatmenttfrom_root-component", []), ɵprd(256, null, NAMESPACE, "DgYjyheatTreatmentTFrom-605t-component_dgyjyheattreatmenttfrom", []), ɵprd(256, null, FORM_METADATA_ID_TOKEN, "addaf473-49ba-4e11-8db8-e702928d5e0f", []), ɵprd(256, null, ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, true, []), ɵprd(256, null, EXCEPTION_HANDLER, null, []), ɵprd(256, null, CHANGE_SET_POLICY_TOKEN, "valid", [])], function (_ck, _v) { _ck(_v, 129, 0); }, function (_ck, _v) { var currVal_0 = ɵnov(_v, 129).cls; _ck(_v, 0, 0, currVal_0); }); }
            var Modalcontainer0549dgyjyheattreatmenttfromRootComponentNgFactory = ɵccf("app-dgyjyheattreatmenttfrom605tcomponentdgyjyheattreatmenttfromrootcomponent", Modalcontainer0549dgyjyheattreatmenttfromRootComponent, View_Modalcontainer0549dgyjyheattreatmenttfromRootComponent_Host_0, {}, {}, []);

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
            var DgYjyheatTreatmentZFromModuleNgFactory = exports('DgYjyheatTreatmentZFromModuleNgFactory', ɵcmf(DgYjyheatTreatmentZFromModule, [RootComponent], function (_l) { return ɵmod([ɵmpd(512, ComponentFactoryResolver, ɵCodegenComponentFactoryResolver, [[8, [LoadingComponentNgFactory, TooltipComponentNgFactory, ModalBackdropComponentNgFactory, ModalContainerComponentNgFactory, MessagerComponentNgFactory, NotifyContainerComponentNgFactory, PopoverContainerComponentNgFactory, SingleListComponentNgFactory, PopupComponentNgFactory, ɵbNgFactory, ɵiNgFactory, ɵwNgFactory, ɵbfNgFactory, ɵcNgFactory, ɵeNgFactory, ɵbbNgFactory, ɵbcNgFactory, FileListComponentNgFactory, WfApprovalLogsComponentNgFactory, TimePickerPanelComponentNgFactory, CalendarComponentNgFactory, FarrisContextMenuComponentNgFactory, SearchPanelComponentNgFactory, SearchFieldPanelComponentNgFactory, DataTableComponentNgFactory, TreeTableComponentNgFactory, LookupLeftComponentNgFactory, LookupTabsComponentNgFactory, LookupQuickSelectPanelComponentNgFactory, LookupAdvancedLayoutComponentNgFactory, LookupFilterBarComponentNgFactory, FilterPanelComponentNgFactory, NgbTooltipWindowNgFactory, ɵaNgFactory, UIFlowchartComponentNgFactory, ɵEmptyOutletComponentNgFactory, LanguageTextPanelComponentNgFactory, EnumEditorComponentNgFactory, FilterEditorComponentNgFactory, SortEditorComponentNgFactory, ɵlNgFactory, DatagridTextboxComponentNgFactory, DatagridTextareaComponentNgFactory, ɵaNgFactory$1, ɵbNgFactory$1, ɵcNgFactory$1, ɵdNgFactory, ɵeNgFactory$1, ɵfNgFactory, ɵgNgFactory, ɵhNgFactory, ɵiNgFactory$1, ɵjNgFactory, ɵkNgFactory, DatagridEnumEditorComponentNgFactory, DatagridSortEditorComponentNgFactory, DatagridFilterEditorComponentNgFactory, TaskExecuteComponentNgFactory, TaskAssigninfoComponentNgFactory, ProcessSelectorComponentNgFactory, AssigneeInfoComponentNgFactory, TaskCommentComponentNgFactory, CommentManageComponentNgFactory, VerifyDetailComponentNgFactory, StringFilterCellComponentNgFactory, NumericFilterCellComponentNgFactory, BooleanFilterCellComponentNgFactory, DateFilterCellComponentNgFactory, StringFilterMenuComponentNgFactory, NumericFilterMenuComponentNgFactory, DateFilterMenuComponentNgFactory, BooleanFilterMenuComponentNgFactory, FileUploadComponentNgFactory, UploadDialogComponentNgFactory, ɵbNgFactory$2, QueryConditionComponentNgFactory, OrganizationSelectorComponentNgFactory, GridOrganizationSelectorComponentNgFactory, ɵcNgFactory$2, ɵeNgFactory$2, ProcessSelectorComponentNgFactory$1, WfWorkitemHandleComponentNgFactory, UserHelperComponentNgFactory, TaskAssignComponentNgFactory, TaskSignaddComponentNgFactory, TaskTransferComponentNgFactory, ɵaNgFactory$2, FilterRowComponentNgFactory, FilterTextboxComponentNgFactory, FilterCheckboxComponentNgFactory, ConditionEditorComponentNgFactory, FilterDatalistComponentNgFactory, FilterRowPanelComponentNgFactory, FilterRowEditorComponentNgFactory, FilterSelectComponentNgFactory, ɵdNgFactory$1, ɵfNgFactory$1, ɵgNgFactory$1, ɵhNgFactory$1, ɵiNgFactory$2, ɵbNgFactory$3, ɵcNgFactory$3, ɵdNgFactory$2, ɵeNgFactory$3, ɵfNgFactory$2, ɵgNgFactory$2, ɵhNgFactory$2, BatchEditDialogComponentNgFactory, ResultConfirmComponentNgFactory, DiscussionPersonnelComponentNgFactory, MultiDownloadInfoComponentNgFactory, PreviewTextboxComponentNgFactory, PreviewComboListComponentNgFactory, DatagridSettingsComponentNgFactory, SimpleColumnsComponentNgFactory, NewSchemeComponentNgFactory, SchemeListComponentNgFactory, NewHeaderFormComponentNgFactory, SetColumnsComponentNgFactory, PreviewMultiHeadersComponentNgFactory, FEPageModalComponentNgFactory, FEModalBackdropComponentNgFactory, ɵaNgFactory$3, FeatureEditorComponentNgFactory, RootComponentNgFactory, Modalcontainer0549dgyjyheattreatmenttfromRootComponentNgFactory]], [3, ComponentFactoryResolver], NgModuleRef]), ɵmpd(4608, NgLocalization, NgLocaleLocalization, [LOCALE_ID, [2, ɵangular_packages_common_common_a]]), ɵmpd(4608, ɵangular_packages_forms_forms_j, ɵangular_packages_forms_forms_j, []), ɵmpd(4608, FormBuilder, FormBuilder, []), ɵmpd(4608, CommonUtils, CommonUtils, []), ɵmpd(4608, RuntimeStateService, RuntimeStateService, [CommonUtils]), ɵmpd(4608, IdService, IdService, []), ɵmpd(4608, OverLayHiddenService, OverLayHiddenService, []), ɵmpd(4608, DialogService$1, DialogService$1, []), ɵmpd(135680, GridComponent, GridComponent, [BrowserSupportService, SelectionService, ElementRef, GroupInfoService, GroupsService, ChangeNotificationService, DetailsService, EditService$1, FilterService$1, PDFService, ResponsiveService, Renderer2, ExcelService, NgZone, ScrollSyncService, DomEventsService, ColumnResizingService, ChangeDetectorRef, ColumnReorderService, ColumnInfoService, NavigationService$1, SortService, LocalizationService$1]), ɵmpd(4608, DateTimeHelperService, DateTimeHelperService, []), ɵmpd(4608, NumberHelperService, NumberHelperService, []), ɵmpd(4608, FarrisKendoGridFormatService, FarrisKendoGridFormatService, [DateTimeHelperService, NumberHelperService]), ɵmpd(4608, FarrisTreetableFormatService, FarrisTreetableFormatService, []), ɵmpd(4608, LocaleService, LocaleService, [LOCALE_ID, CommonUtils, [2, FARRIS_LOCAL_CUSTOM_DATA]]), ɵmpd(4608, AttentionService, AttentionService, [RendererFactory2, NgZone]), ɵmpd(4608, PositioningService, PositioningService, [RendererFactory2, PLATFORM_ID]), ɵmpd(4608, ComponentLoaderFactory, ComponentLoaderFactory, [ComponentFactoryResolver, NgZone, Injector, PositioningService, ApplicationRef]), ɵmpd(4608, BsModalService, BsModalService, [RendererFactory2, ComponentLoaderFactory, NgZone]), ɵmpd(4608, NotifyService, NotifyService, [ComponentFactoryResolver, Injector, ApplicationRef]), ɵmpd(4608, PaginationService$1, PaginationService$1, []), ɵmpd(4608, PopoverConfig, PopoverConfig, []), ɵmpd(4608, MessagerService, MessagerService, [BsModalService, Injector]), ɵmpd(4608, ColumnFormatService, ColumnFormatService, [DateTimeHelperService, NumberHelperService]), ɵmpd(4608, HttpXsrfTokenExtractor, ɵangular_packages_common_http_http_g, [DOCUMENT, PLATFORM_ID, ɵangular_packages_common_http_http_e]), ɵmpd(4608, ɵangular_packages_common_http_http_h, ɵangular_packages_common_http_http_h, [HttpXsrfTokenExtractor, ɵangular_packages_common_http_http_f]), ɵmpd(5120, HTTP_INTERCEPTORS, function (p0_0) { return [p0_0]; }, [ɵangular_packages_common_http_http_h]), ɵmpd(4608, LoadingService, LoadingService, [ApplicationRef, ComponentFactoryResolver, Injector]), ɵmpd(4608, ComboLocaleService, ComboLocaleService, [LocaleService]), ɵmpd(4608, PopupService, PopupService, [ApplicationRef, ComponentFactoryResolver, Injector, [2, POPUP_CONTAINER]]), ɵmpd(4608, ɵj, ɵj, []), ɵmpd(4608, ɵs, ɵs, []), ɵmpd(4608, ɵn, ɵn, []), ɵmpd(4608, ɵu, ɵu, []), ɵmpd(4608, ɵv, ɵv, [ɵu]), ɵmpd(4608, SessionService, SessionService, []), ɵmpd(4608, HttpService, HttpService, [HttpClient, SessionService]), ɵmpd(4608, ɵo, ɵo, []), ɵmpd(4608, ɵz, ɵz, []), ɵmpd(4608, ɵd, ɵd, [HttpService, HttpClient, ɵz]), ɵmpd(4608, ɵa$4, ɵa$4, [HttpService, HttpClient]), ɵmpd(4608, ɵy, ɵy, []), ɵmpd(4608, ɵa$1, ɵa$1, [HttpClient]), ɵmpd(4608, ɵb$1, ɵb$1, [HttpClient]), ɵmpd(4608, ɵc$1, ɵc$1, [HttpClient]), ɵmpd(4608, FrameworkVariableService, FrameworkVariableService, []), ɵmpd(4608, CookieService, CookieService, [DOCUMENT, PLATFORM_ID]), ɵmpd(4608, LanguageService$1, LanguageService$1, [CookieService]), ɵmpd(4608, FrmI18nSettingService, FrmI18nSettingService, [FrameworkVariableService, LanguageService$1, HttpService]), ɵmpd(4608, AppService, AppService, [HttpService, SessionService, [2, FrmI18nSettingService]]), ɵmpd(4608, CloudprintService, CloudprintService, [ɵa$1, ComponentFactoryResolver, ɵb$1, ɵc$1, Injector, ApplicationRef, NotifyService, AppService, [2, ɵl], BsModalService]), ɵmpd(4608, WindowContainerService, WindowContainerService, []), ɵmpd(4608, WindowService, WindowService, [ComponentFactoryResolver, WindowContainerService]), ɵmpd(4608, WfApprovalLogsService, WfApprovalLogsService, [MessagerService, Injector, ComponentFactoryResolver, BsModalService]), ɵmpd(4608, NgbDropdownConfig, NgbDropdownConfig, []), ɵmpd(4608, FarrisContextMenuService, FarrisContextMenuService, [ComponentFactoryResolver, Injector]), ɵmpd(4608, TreetableService, TreetableService, []), ɵmpd(4608, ResizeService, ResizeService, []), ɵmpd(4608, TTHotkeys, TTHotkeys, [EventManager]), ɵmpd(4608, QuerySolutionService, QuerySolutionService, []), ɵmpd(4608, FilterService$2, FilterService$2, []), ɵmpd(4608, ConvertorService$1, ConvertorService$1, []), ɵmpd(4608, SolutionService$1, SolutionService$1, []), ɵmpd(4608, ErrorHandler, ɵt, []), ɵmpd(4608, ValidatorMessagerService, ValidatorMessagerService, []), ɵmpd(4608, NgbTooltipConfig, NgbTooltipConfig, []), ɵmpd(4608, TabService, TabService, [[2, TabConfig]]), ɵmpd(4608, UiFlowchartService, UiFlowchartService, [HttpService]), ɵmpd(4608, WFFlowchartService, WFFlowchartService, [MessagerService, Injector, ComponentFactoryResolver, BsModalService]), ɵmpd(4608, TaskService, TaskService, [HttpService, MessagerService]), ɵmpd(4608, I18nService$2, I18nService$2, []), ɵmpd(4608, CacheStorageAbstract, CacheMemoryStorage, []), ɵmpd(4608, CacheService, CacheService, [[2, CacheStorageAbstract]]), ɵmpd(4608, FrmEventBus, FrmEventBus, []), ɵmpd(4608, FuncsService, FuncsService, [[2, FrameworkVariableService]]), ɵmpd(4608, FrameworkService, FrameworkService, [HttpService, Router, CacheService, SessionService, FrmEventBus, FuncsService, LoadingService$1, [2, AppService], [2, FrmI18nSettingService]]), ɵmpd(4608, WfTaskHandlerService, WfTaskHandlerService, [WfApprovalLogsService, WFFlowchartService, Injector, ComponentFactoryResolver, BsModalService, TaskService, NotifyService, I18nService$2, FrameworkService, ApplicationRef]), ɵmpd(4608, AppContextManager, AppContextManager, []), ɵmpd(135680, AppContext, AppContext, [[2, Injector], [2, AppContextManager], [3, AppContext]]), ɵmpd(4608, FormLoadingService, FormLoadingService, [LoadingService, [2, HideEventService], [2, AppContext]]), ɵmpd(4608, LanguageService, LanguageService, [[2, LOCALE_ID]]), ɵmpd(4608, FormMessageService, FormMessageService, [MessagerService, [2, LanguageService], LOCALE_ID]), ɵmpd(4608, FormNotifyService, FormNotifyService, [NotifyService, [2, LanguageService]]), ɵmpd(4608, FormErrorService, FormErrorService, [FormMessageService, [2, LanguageService]]), ɵmpd(4608, WizardService, WizardService, []), ɵmpd(4608, FormWizardService, FormWizardService, [WizardService]), ɵmpd(4608, CheckService, CheckService, []), ɵmpd(4608, DataCheckService, DataCheckService, [FormMessageService, FormNotifyService, [2, LanguageService]]), ɵmpd(4608, FrameEventBus, FrameEventBus, []), ɵmpd(4608, EventService, EventService, [FrameEventBus]), ɵmpd(4608, ComponentManagerService, ComponentManagerService, []), ɵmpd(4608, FilterService, FilterService, []), ɵmpd(4608, KeybindingService, KeybindingService, []), ɵmpd(4608, QuerystringService, QuerystringService, []), ɵmpd(4608, RuntimeFrameworkService, RuntimeFrameworkService, []), ɵmpd(4608, ParamService, ParamService, [QuerystringService, RuntimeFrameworkService]), ɵmpd(4608, MenuStateService, MenuStateService, []), ɵmpd(4608, NavigationEventService, NavigationEventService, [RuntimeFrameworkService, MenuStateService, QuerystringService]), ɵmpd(4608, NavigationService, NavigationService, [RuntimeFrameworkService, MenuStateService, NavigationEventService, QuerystringService, [2, FrameContext], [2, Injector], [2, LanguageService]]), ɵmpd(4608, RouterParamService, RouterParamService, []), ɵmpd(4608, RouterService, RouterService, [Router, RouterParamService, FrameworkService, [2, AppService], [2, MenuStateService], [2, LanguageService]]), ɵmpd(4608, ApplicationParamService, ApplicationParamService, [[2, ParamService], [2, RuntimeFrameworkService]]), ɵmpd(4608, FilterConditionService, FilterConditionService, []), ɵmpd(4608, UserSettingsToken, UserSettingsService, [Injector, [2, FrmI18nSettingService]]), ɵmpd(4608, VerifyDetailService, VerifyDetailService, [ComponentFactoryResolver, Injector, ApplicationRef]), ɵmpd(4608, BasePathService, BasePathService, []), ɵmpd(4608, GSPFrameworkCommonService, GSPFrameworkCommonService, []), ɵmpd(4608, IntlService, CldrIntlService, [LOCALE_ID]), ɵmpd(4608, DOMService, DOMService, []), ɵmpd(4608, CenturyViewService, CenturyViewService, []), ɵmpd(4608, DecadeViewService, DecadeViewService, []), ɵmpd(4608, MonthViewService, MonthViewService, [IntlService]), ɵmpd(4608, YearViewService, YearViewService, [IntlService]), ɵmpd(4608, WeekNamesService, WeekNamesService, [IntlService]), ɵmpd(135680, ResizeBatchService, ResizeBatchService, [NgZone]), ɵmpd(4608, NavigationService$2, NavigationService$2, [BusViewService]), ɵmpd(4608, DOMService$1, DOMService$1, []), ɵmpd(4608, HoursService, HoursService, [IntlService]), ɵmpd(4608, MinutesService, MinutesService, [IntlService]), ɵmpd(4608, SecondsService, SecondsService, [IntlService]), ɵmpd(4608, DayPeriodService, DayPeriodService, [IntlService]), ɵmpd(4608, UploadService, UploadService, [HttpService, HttpClient]), ɵmpd(4608, DownloadService, DownloadService, []), ɵmpd(4608, UploadDialogService, UploadDialogService, [BsModalService, ComponentFactoryResolver, Injector]), ɵmpd(4608, SolutionService, SolutionService, [NotifyService]), ɵmpd(4608, ConvertorService, ConvertorService, []), ɵmpd(4608, StateService, StateService, [NotifyService, LocaleService]), ɵmpd(4608, TaskCommentService, TaskCommentService, [HttpService]), ɵmpd(4608, TaskCommentUIState, TaskCommentUIState, []), ɵmpd(4608, TaskCommentViewModel, TaskCommentViewModel, [TaskCommentUIState, HttpService]), ɵmpd(4608, I18nService$3, I18nService$3, []), ɵmpd(4608, TaskCommentRepository, TaskCommentRepository, []), ɵmpd(4608, TaskService$1, TaskService$1, [HttpService]), ɵmpd(4608, UserService, UserService, [HttpClient, HttpService, SessionService]), ɵmpd(4608, I18nService$1, I18nService$1, []), ɵmpd(4608, WFSubmiteService, WFSubmiteService, [Injector, ComponentFactoryResolver, BsModalService, [2, I18nService$1]]), ɵmpd(4608, CloudPrintAttachmentService, CloudPrintAttachmentService, [ɵa$1, ComponentFactoryResolver, Injector, ApplicationRef, NotifyService, AppService, BsModalService, HttpClient, CloudprintService]), ɵmpd(4608, ɵe, ɵe, [HttpClient]), ɵmpd(4608, ViewChangeService, ViewChangeService, []), ɵmpd(4608, ViewChangeManageService, ViewChangeManageService, []), ɵmpd(4608, ConvertorService$2, ConvertorService$2, []), ɵmpd(4608, SolutionService$2, SolutionService$2, []), ɵmpd(4608, QuerySolutionService$1, QuerySolutionService$1, []), ɵmpd(135680, FarrisScrollSpyService, FarrisScrollSpyService, [NgZone]), ɵmpd(4608, DiscussionListService, DiscussionListService, []), ɵmpd(4608, FFileUploadAdaptUnifileConfigService, FFileUploadAdaptUnifileConfigService, [[2, FFileUploadAdaptUnifileConfigToken]]), ɵmpd(4608, UploadServerService, FfileuploadAdaptUnifileService, [UploadService, FFileUploadAdaptUnifileConfigService, [2, Injector]]), ɵmpd(4608, FFileUploaderService, FFileUploaderService, [[2, UploadServerService], [2, Injector]]), ɵmpd(4608, FileViewerService, FileViewerService, [BsModalService, ComponentFactoryResolver, Injector, ɵa$4, MessagerService, CloudprintService, AppService]), ɵmpd(4608, FfilepreviewAdaptUnifileService, FfilepreviewAdaptUnifileService, [FileViewerService, FFileUploadAdaptUnifileConfigService, [2, DownloadService], [2, Injector]]), ɵmpd(4608, EditorService, EditorService, []), ɵmpd(4608, I18nService, I18nService, [[2, LOCALE_ID]]), ɵmpd(4608, FEScrollCollapsibleAreaService, FEScrollCollapsibleAreaService, []), ɵmpd(4608, GRID_SETTINGS_SERVICE, DatagridSettingsService, [Injector, BsModalService, MessagerService, IdService, LocaleService]), ɵmpd(4608, WindowVariableService, WindowVariableService, []), ɵmpd(4608, TabEntityService, TabEntityService, []), ɵmpd(4608, FEPageModalService, FEPageModalService, [RendererFactory2, [2, ComponentLoaderFactory], Injector, NgZone]), ɵmpd(4608, EventBus, EventBus, []), ɵmpd(4608, Subscription, Subscription, []), ɵmpd(4608, RestfulService, RestfulService, [HttpClient]), ɵmpd(5120, VARIABLE_PARSERS, function () { return [new FrameIdVariableParser(), new ɵa$5(), new EventParamVariableParser(), new DataVariableParser(), new UIStateVariableParser(), new StateMachineVariableParser(), new CommandVariableParser(), new FrameIdVariableParser(), new ɵa$5(), new EventParamVariableParser(), new DataVariableParser(), new UIStateVariableParser(), new StateMachineVariableParser(), new CommandVariableParser()]; }, []), ɵmpd(4608, VariableParseService, VariableParseService, [VARIABLE_PARSERS]), ɵmpd(5120, BE_SERVER_URI_TOKEN, ɵ2$4, []), ɵmpd(1073742336, CommonModule, CommonModule, []), ɵmpd(1073742336, ɵangular_packages_forms_forms_bc, ɵangular_packages_forms_forms_bc, []), ɵmpd(1073742336, FormsModule, FormsModule, []), ɵmpd(1073742336, ReactiveFormsModule, ReactiveFormsModule, []), ɵmpd(1073742336, PanelBarModule, PanelBarModule, []), ɵmpd(1073742336, SplitterModule$1, SplitterModule$1, []), ɵmpd(1073742336, TabStripModule, TabStripModule, []), ɵmpd(1073742336, LayoutModule, LayoutModule, []), ɵmpd(1073742336, FarrisCommonModule, FarrisCommonModule, []), ɵmpd(1073742336, KendoBindingModule, KendoBindingModule, []), ɵmpd(1073742336, FlexLayoutModule, FlexLayoutModule, []), ɵmpd(1073742336, LocaleModule, LocaleModule, []), ɵmpd(1073742336, LoadingModule, LoadingModule, []), ɵmpd(1073742336, PerfectScrollbarModule, PerfectScrollbarModule, []), ɵmpd(1073742336, AngularDraggableModule, AngularDraggableModule, []), ɵmpd(1073742336, FAreaResponseModule, FAreaResponseModule, []), ɵmpd(1073742336, FarrisTooltipModule, FarrisTooltipModule, []), ɵmpd(1073742336, ModalModule, ModalModule, []), ɵmpd(1073742336, MessagerModule, MessagerModule, []), ɵmpd(1073742336, NotifyModule, NotifyModule, []), ɵmpd(1073742336, PaginationModule, PaginationModule, []), ɵmpd(1073742336, PopoverModule, PopoverModule, []), ɵmpd(1073742336, InputGroupModule, InputGroupModule, []), ɵmpd(1073742336, DateHelperModule, DateHelperModule, []), ɵmpd(1073742336, NumberHelperModule, NumberHelperModule, []), ɵmpd(1073742336, DataColumnModule, DataColumnModule, []), ɵmpd(1073742336, FarrisFormsModule, FarrisFormsModule, []), ɵmpd(1073742336, DataTableModule, DataTableModule, []), ɵmpd(1073742336, FarrisDialogModule, FarrisDialogModule, []), ɵmpd(1073742336, HttpClientXsrfModule, HttpClientXsrfModule, []), ɵmpd(1073742336, HttpClientModule, HttpClientModule, []), ɵmpd(1073742336, DatalistModule, DatalistModule, []), ɵmpd(1073742336, ComboListModule, ComboListModule, []), ɵmpd(1073742336, ButtonModule, ButtonModule, []), ɵmpd(1073742336, ButtonGroupModule, ButtonGroupModule, []), ɵmpd(1073742336, PopupModule, PopupModule, []), ɵmpd(1073742336, ListModule, ListModule, []), ɵmpd(1073742336, SplitButtonModule, SplitButtonModule, []), ɵmpd(1073742336, DropDownButtonModule, DropDownButtonModule, []), ɵmpd(1073742336, ButtonsModule, ButtonsModule, []), ɵmpd(1073742336, ɵf, ɵf, []), ɵmpd(1073742336, ɵh, ɵh, []), ɵmpd(1073742336, ɵbe, ɵbe, []), ɵmpd(1073742336, ɵg, ɵg, []), ɵmpd(1073742336, ɵt$1, ɵt$1, []), ɵmpd(1073742336, ɵbg, ɵbg, []), ɵmpd(1073742336, ɵbh, ɵbh, []), ɵmpd(1073742336, FileListModule, FileListModule, []), ɵmpd(1073742336, WfApprovalLogsModule, WfApprovalLogsModule, []), ɵmpd(1073742336, LayoutModule$1, LayoutModule$1, []), ɵmpd(1073742336, FDropdownDirectiveTypeModule, FDropdownDirectiveTypeModule, []), ɵmpd(1073742336, NgbDropdownModule, NgbDropdownModule, []), ɵmpd(1073742336, FarrisSectionModule, FarrisSectionModule, []), ɵmpd(1073742336, NgxPaginationModule, NgxPaginationModule, []), ɵmpd(1073742336, ScrollbarModule, ScrollbarModule, []), ɵmpd(1073742336, TimePickerModule, TimePickerModule, []), ɵmpd(1073742336, FarrisDatePickerModule, FarrisDatePickerModule, []), ɵmpd(1073742336, FarrisContextMenuModule, FarrisContextMenuModule, []), ɵmpd(1073742336, TreeTableModule, TreeTableModule, []), ɵmpd(1073742336, SwitchModule, SwitchModule, []), ɵmpd(1073742336, NumberSpinnerModule, NumberSpinnerModule, []), ɵmpd(1073742336, SearchBoxModule, SearchBoxModule, []), ɵmpd(1073742336, LookupModule, LookupModule, []), ɵmpd(1073742336, FilterConditionModule, FilterConditionModule, []), ɵmpd(1073742336, FilterPanelModule, FilterPanelModule, []), ɵmpd(1073742336, FarrisSidebarModule, FarrisSidebarModule, []), ɵmpd(1073742336, SimpleFilterModule, SimpleFilterModule, []), ɵmpd(1073742336, DatagridSmartFilterModule, DatagridSmartFilterModule, []), ɵmpd(1073742336, DatagridModule, DatagridModule, []), ɵmpd(1073742336, NgbTooltipModule, NgbTooltipModule, []), ɵmpd(1073742336, FarrisTabsModule, FarrisTabsModule, []), ɵmpd(1073742336, SplitterModule, SplitterModule, []), ɵmpd(1073742336, UiFlowchartModule, UiFlowchartModule, []), ɵmpd(1073742336, RouterModule, RouterModule, [[2, ɵangular_packages_router_router_a], [2, Router]]), ɵmpd(1073742336, CommonSharedModule, CommonSharedModule, []), ɵmpd(1073742336, TaskImplApiModule, TaskImplApiModule, []), ɵmpd(1073742336, WfSignModule, WfSignModule, []), ɵmpd(1073742336, AvatarModule, AvatarModule, []), ɵmpd(1073742336, ComboLookupModule, ComboLookupModule, []), ɵmpd(1073742336, LanguageTextboxModule, LanguageTextboxModule, []), ɵmpd(1073742336, EnumEditorModule, EnumEditorModule, []), ɵmpd(1073742336, FilterModule, FilterModule, []), ɵmpd(1073742336, SorterModule, SorterModule, []), ɵmpd(1073742336, DatagridEditorsModule, DatagridEditorsModule, []), ɵmpd(1073742336, WfTaskHandlerModule, WfTaskHandlerModule, []), ɵmpd(512, WorkFlowMessageService, WorkFlowMessageService, []), ɵmpd(512, WorkFlowMessage, WorkFlowMessage, [Injector, WorkFlowMessageService]), ɵmpd(1073742336, CommandServicesModule, CommandServicesModule, [WorkFlowMessage]), ɵmpd(1073742336, FResponseToolbarModule, FResponseToolbarModule, []), ɵmpd(1073742336, FormMessageModule, FormMessageModule, []), ɵmpd(1073742336, TranslateModule, TranslateModule, []), ɵmpd(1073742336, VerifyDetailModule, VerifyDetailModule, []), ɵmpd(1073742336, FarrisRTFModule, FarrisRTFModule, []), ɵmpd(1073742336, SharedModule, SharedModule, []), ɵmpd(1073742336, DragAndDropModule, DragAndDropModule, []), ɵmpd(1073742336, GroupModule, GroupModule, []), ɵmpd(1073742336, EventsModule, EventsModule, []), ɵmpd(1073742336, NumericTextBoxModule, NumericTextBoxModule, []), ɵmpd(1073742336, IntlModule, IntlModule, []), ɵmpd(1073742336, EventsModule$1, EventsModule$1, []), ɵmpd(1073742336, DateInputModule, DateInputModule, []), ɵmpd(1073742336, CalendarCommonModule, CalendarCommonModule, []), ɵmpd(1073742336, TemplatesModule, TemplatesModule, []), ɵmpd(1073742336, VirtualizationModule, VirtualizationModule, []), ɵmpd(1073742336, CalendarModule$1, CalendarModule$1, []), ɵmpd(1073742336, DatePickerModule, DatePickerModule, []), ɵmpd(1073742336, BodyModule, BodyModule, []), ɵmpd(1073742336, ResizeSensorModule, ResizeSensorModule, []), ɵmpd(1073742336, SharedDirectivesModule, SharedDirectivesModule, []), ɵmpd(1073742336, SharedModule$1, SharedModule$1, []), ɵmpd(1073742336, DropDownListModule, DropDownListModule, []), ɵmpd(1073742336, AutoCompleteModule, AutoCompleteModule, []), ɵmpd(1073742336, TextBoxModule, TextBoxModule, []), ɵmpd(1073742336, DraggableModule, DraggableModule, []), ɵmpd(1073742336, SliderModule, SliderModule, []), ɵmpd(1073742336, SwitchModule$1, SwitchModule$1, []), ɵmpd(1073742336, MaskedTextBoxModule, MaskedTextBoxModule, []), ɵmpd(1073742336, InputsModule, InputsModule, []), ɵmpd(1073742336, SharedFilterModule, SharedFilterModule, []), ɵmpd(1073742336, RowFilterModule, RowFilterModule, []), ɵmpd(1073742336, FilterMenuModule, FilterMenuModule, []), ɵmpd(1073742336, ColumnMenuModule, ColumnMenuModule, []), ɵmpd(1073742336, HeaderModule, HeaderModule, []), ɵmpd(1073742336, FooterModule, FooterModule, []), ɵmpd(1073742336, PagerModule, PagerModule, []), ɵmpd(1073742336, GridModule, GridModule, []), ɵmpd(1073742336, MultiViewCalendarModule, MultiViewCalendarModule, []), ɵmpd(1073742336, CalendarsModule, CalendarsModule, []), ɵmpd(1073742336, TimePickerModule$1, TimePickerModule$1, []), ɵmpd(1073742336, DateRangeModule, DateRangeModule, []), ɵmpd(1073742336, DateInputsModule, DateInputsModule, []), ɵmpd(1073742336, ComboBoxModule, ComboBoxModule, []), ɵmpd(1073742336, MultiSelectModule$1, MultiSelectModule$1, []), ɵmpd(1073742336, DropDownsModule, DropDownsModule, []), ɵmpd(1073742336, FarrisTagModule, FarrisTagModule, []), ɵmpd(1073742336, ProgressModule, ProgressModule, []), ɵmpd(1073742336, UploadModule, UploadModule, []), ɵmpd(1073742336, UploadDialogMoudle, UploadDialogMoudle, []), ɵmpd(1073742336, FieldGroupModule, FieldGroupModule, []), ɵmpd(1073742336, FarrisTimeSpinnerModule, FarrisTimeSpinnerModule, []), ɵmpd(1073742336, ProgressStepModule, ProgressStepModule, []), ɵmpd(1073742336, WizardModule, WizardModule, []), ɵmpd(1073742336, MultiSelectModule, MultiSelectModule, []), ɵmpd(1073742336, QueryConditionModule, QueryConditionModule, []), ɵmpd(1073742336, OrganizationSelectorModule, OrganizationSelectorModule, []), ɵmpd(1073742336, QuerySolutionModule, QuerySolutionModule, []), ɵmpd(1073742336, FarrisButtonModule, FarrisButtonModule, []), ɵmpd(1073742336, ListViewModule, ListViewModule, []), ɵmpd(1073742336, ListNavModule, ListNavModule, []), ɵmpd(1073742336, TextModule, TextModule, []), ɵmpd(1073742336, WFCommentModule, WFCommentModule, []), ɵmpd(1073742336, WFRuntimeModule, WFRuntimeModule, []), ɵmpd(1073742336, DatagridFilterRowModule, DatagridFilterRowModule, []), ɵmpd(1073742336, FarrisPanelModule, FarrisPanelModule, []), ɵmpd(1073742336, CloudPrintModule, CloudPrintModule, []), ɵmpd(1073742336, FarrisHtmlEditorModule, FarrisHtmlEditorModule, []), ɵmpd(1073742336, ViewChangeModule, ViewChangeModule, []), ɵmpd(1073742336, ListFilterModule, ListFilterModule, []), ɵmpd(1073742336, CalendarModule, CalendarModule, []), ɵmpd(1073742336, ScrollspyModule, ScrollspyModule, []), ɵmpd(1073742336, DynamicControlGroupModule, DynamicControlGroupModule, []), ɵmpd(1073742336, FarrisFooterModule, FarrisFooterModule, []), ɵmpd(1073742336, BatchEditDialogModule, BatchEditDialogModule, []), ɵmpd(1073742336, TreeModule, TreeModule, []), ɵmpd(1073742336, DiscussionGroupModule, DiscussionGroupModule, []), ɵmpd(1073742336, NavModule, NavModule, []), ɵmpd(1073742336, TagsModule, TagsModule, []), ɵmpd(1073742336, FFileUploadModule, FFileUploadModule, []), ɵmpd(1073742336, FfileuploadAdaptUnifileModule, FfileuploadAdaptUnifileModule, []), ɵmpd(1073742336, DatagridSettingsModule, DatagridSettingsModule, []), ɵmpd(1073742336, EditorModule, EditorModule, []), ɵmpd(1073742336, FrmCommonModule, FrmCommonModule, []), ɵmpd(1073742336, FEHeaderFooterModule, FEHeaderFooterModule, []), ɵmpd(1073742336, FEPageModalModule, FEPageModalModule, []), ɵmpd(1073742336, FeatureEditorModule, FeatureEditorModule, []), ɵmpd(1073742336, FEScrollCollapsibleAreaModule, FEScrollCollapsibleAreaModule, []), ɵmpd(1073742336, DgYjyheatTreatmentZFromRoutingModule, DgYjyheatTreatmentZFromRoutingModule, []), ɵmpd(1073742336, Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromRoutingModule, Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromRoutingModule, []), ɵmpd(512, TranslateStore, TranslateStore, []), ɵmpd(512, ɵangular_packages_common_http_http_d, ɵangular_packages_common_http_http_d, []), ɵmpd(2048, XhrFactory, null, [ɵangular_packages_common_http_http_d]), ɵmpd(512, HttpXhrBackend, HttpXhrBackend, [XhrFactory]), ɵmpd(2048, HttpBackend, null, [HttpXhrBackend]), ɵmpd(512, HttpHandler, ɵHttpInterceptingHandler, [HttpBackend, Injector]), ɵmpd(512, HttpClient, HttpClient, [HttpHandler]), ɵmpd(1024, TranslateLoader, ɵ0$8, [HttpClient]), ɵmpd(512, TranslateCompiler, TranslateFakeCompiler, []), ɵmpd(512, TranslateParser, TranslateDefaultParser, []), ɵmpd(512, MissingTranslationHandler, JitMissingTranslationHandler, []), ɵmpd(256, USE_DEFAULT_LANG, undefined, []), ɵmpd(256, USE_STORE, undefined, []), ɵmpd(512, TranslateService, TranslateService, [TranslateStore, TranslateLoader, TranslateCompiler, TranslateParser, MissingTranslationHandler, USE_DEFAULT_LANG, USE_STORE]), ɵmpd(512, Modalcontainer0549dgyjyheattreatmenttfromTranslateResolveService, Modalcontainer0549dgyjyheattreatmenttfromTranslateResolveService, [TranslateService, HttpClient]), ɵmpd(1073742336, Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromModule, Modalcontainer0549dgyjyheattreatmenttfromDgYjyheatTreatmentTFromModule, [Modalcontainer0549dgyjyheattreatmenttfromTranslateResolveService]), ɵmpd(512, TranslateResolveService, TranslateResolveService, [TranslateService, HttpClient]), ɵmpd(1073742336, DgYjyheatTreatmentZFromModule, DgYjyheatTreatmentZFromModule, [TranslateResolveService]), ɵmpd(256, LOCALE_ID, ɵ1$6, []), ɵmpd(256, FARRIS_LOCAL_CUSTOM_DATA, {}, []), ɵmpd(256, MESSAGER_DEFAULT_CONFIG, MessagerDefaultConfig, []), ɵmpd(256, ɵangular_packages_common_http_http_e, "XSRF-TOKEN", []), ɵmpd(256, ɵangular_packages_common_http_http_f, "X-XSRF-TOKEN", []), ɵmpd(256, LOADING_DEFAULT_CONFIG, loaddingDefaultConfig, []), ɵmpd(256, SWITCH_OPTIONS, {}, []), ɵmpd(256, SCROLLBAR_CONFIG, { minScrollbarLength: 20 }, []), ɵmpd(256, TabConfig, undefined, []), ɵmpd(1024, GRID_EDITORS, function () { return [{ name: "textarea", value: DatagridTextareaComponent }, { name: "textbox", value: DatagridTextboxComponent }, { name: "checkbox", value: ɵa$6 }, { name: "datepicker", value: ɵb$3 }, { name: "input-group", value: ɵc$2 }, { name: "select", value: ɵd$1 }, { name: "lookup", value: ɵe$1 }, { name: "numberbox", value: ɵf$1 }, { name: "combolist", value: ɵg$1 }, { name: "switch", value: ɵh$1 }, { name: "timepicker", value: ɵi }, { name: "combo-lookup", value: ɵj$1 }, { name: "language-textbox", value: ɵk }, { name: "enum-editor", value: DatagridEnumEditorComponent }, { name: "filter-editor", value: DatagridFilterEditorComponent }, { name: "sort-editor", value: DatagridSortEditorComponent }, { name: "textarea", value: DatagridTextareaComponent }, { name: "textbox", value: DatagridTextboxComponent }, { name: "checkbox", value: ɵa$6 }, { name: "datepicker", value: ɵb$3 }, { name: "input-group", value: ɵc$2 }, { name: "select", value: ɵd$1 }, { name: "lookup", value: ɵe$1 }, { name: "numberbox", value: ɵf$1 }, { name: "combolist", value: ɵg$1 }, { name: "switch", value: ɵh$1 }, { name: "timepicker", value: ɵi }, { name: "combo-lookup", value: ɵj$1 }, { name: "language-textbox", value: ɵk }, { name: "enum-editor", value: DatagridEnumEditorComponent }, { name: "filter-editor", value: DatagridFilterEditorComponent }, { name: "sort-editor", value: DatagridSortEditorComponent }, { name: "textarea", value: DatagridTextareaComponent }, { name: "textbox", value: DatagridTextboxComponent }, { name: "checkbox", value: ɵa$6 }, { name: "datepicker", value: ɵb$3 }, { name: "input-group", value: ɵc$2 }, { name: "select", value: ɵd$1 }, { name: "lookup", value: ɵe$1 }, { name: "numberbox", value: ɵf$1 }, { name: "combolist", value: ɵg$1 }, { name: "switch", value: ɵh$1 }, { name: "timepicker", value: ɵi }, { name: "combo-lookup", value: ɵj$1 }, { name: "language-textbox", value: ɵk }, { name: "enum-editor", value: DatagridEnumEditorComponent }, { name: "filter-editor", value: DatagridFilterEditorComponent }, { name: "sort-editor", value: DatagridSortEditorComponent }]; }, []), ɵmpd(256, TOUCH_ENABLED, touchEnabled, []), ɵmpd(256, TOUCH_ENABLED$1, touchEnabled$1, []), ɵmpd(256, GRID_FILTER_ROW, FilterRowComponent, []), ɵmpd(256, ɵb$4, { modules: defaultModules }, []), ɵmpd(256, FFileUploadAPIServiceToken, null, []), ɵmpd(1024, ROUTES, function () { return [[{ path: "", component: RootComponent, children: [], resolve: { "translate": TranslateResolveService } }], [{ path: "", component: Modalcontainer0549dgyjyheattreatmenttfromRootComponent, children: [], resolve: { "translate": Modalcontainer0549dgyjyheattreatmenttfromTranslateResolveService } }]]; }, []), ɵmpd(256, TINYMCE_SCRIPT_SRC, "/platform/common/web/assets/tinymce/tinymce.min.js", []), ɵmpd(256, FORM_PATH_TOKEN, "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheattreatmentzfrom/", [])]); }));

        }
    };
});
