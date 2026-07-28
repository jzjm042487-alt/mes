
import {
    StaticProvider, Injector, Repository,
    ViewModel, BindingData, UIState, StateMachine, Form, ViewModelContext, COMMAND_HANDLERS_TOKEN
} from '@farris/mobile-devkit';
import { BEF_VIEWMODEL_PROVIDERS } from '@farris/mobile-bef';
import {
    LoadDataService,
    RemoveDataService,
    RouterService,
    CreateDataService,
    COMMAND_SERVICES_VIEWMODEL_PROVIDERS,
    CommandService,SaveDataService,
    CancelDataService,
    ApproveService,
    StateMachineService,
    AttachmentService,
    EditDataService,
    UpdateDataService,
    CcWorkService,
    ValidatorServices,
    BusinessAttachmentService,
    CheckDataService,
    DiscussionGroupService,
    DialogService,
    LoadingService,
    NotifyService,
    ToastService,
    JsBridgeService,
    VoVariableService,
    UIDataService
} from '@farris/mobile-command-services';
import { ModelRepository } from '../../models/model.repository'
import { DGMOMBendReportMfrmControllerService as DGMOMBendReportMfrmControllerService1 } from "../../services/dgmombendreport_mfrm_controller";

import { CardPageComponentkvnbForm } from "./card-page-componentkvnb.form";
import { CardPageComponentkvnbUIState } from "./card-page-componentkvnb.uistate";
import { CardPageComponentkvnbStateMachine } from "./card-page-componentkvnb.statemachine";
import { CardPageComponentkvnbViewModel } from "./card-page-componentkvnb.viewmodel";
import { LoadPageForCardkvnbHandler } from "./handlers/loadpageforcardkvnb.handler";
import { LoadAndAddForCardkvnbHandler } from "./handlers/loadandaddforcardkvnb.handler";
import { LoadAndEditForCardkvnbHandler } from "./handlers/loadandeditforcardkvnb.handler";
import { SavekvnbHandler } from "./handlers/savekvnb.handler";
import { CancelkvnbHandler } from "./handlers/cancelkvnb.handler";
import { GoBackAndCheckkvnbHandler } from "./handlers/gobackandcheckkvnb.handler";
import { NumericBoxFieldValueChangedHandler } from "./handlers/numericboxfieldvaluechanged.handler";
import { CardpageviewmodelkvnbnumericBoxFieldreport1Handler } from "./handlers/cardpageviewmodelkvnbnumericboxfieldreport1.handler";
import {CardPageComponentkvnbBindingData} from "./card-page-componentkvnb.bindingdata";

export const CardPageComponentkvnbProvider: StaticProvider[] = [
    { provide: Repository, useExisting: ModelRepository, deps: []},
    { provide: BindingData, useClass: CardPageComponentkvnbBindingData, deps: []},
    { provide: UIState, useClass: CardPageComponentkvnbUIState, deps: []},
    { provide: StateMachine, useClass: CardPageComponentkvnbStateMachine, deps: []},
    { provide: Form, useClass: CardPageComponentkvnbForm, deps: [ViewModelContext ] },
    { provide: ViewModel, useClass: CardPageComponentkvnbViewModel, deps: [Injector] },
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadPageForCardkvnbHandler, deps: [CommandService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadAndAddForCardkvnbHandler, deps: [ValidatorServices, StateMachineService, CreateDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadAndEditForCardkvnbHandler, deps: [ValidatorServices, StateMachineService, LoadDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: SavekvnbHandler, deps: [ValidatorServices, StateMachineService, SaveDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: CancelkvnbHandler, deps: [CancelDataService, StateMachineService, UpdateDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: GoBackAndCheckkvnbHandler, deps: [RouterService, CheckDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: NumericBoxFieldValueChangedHandler, deps: [DGMOMBendReportMfrmControllerService1], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: CardpageviewmodelkvnbnumericBoxFieldreport1Handler, deps: [DGMOMBendReportMfrmControllerService1], multi: true},
    { provide: DGMOMBendReportMfrmControllerService1, useClass: DGMOMBendReportMfrmControllerService1, deps: [ViewModelContext]},
].concat(COMMAND_SERVICES_VIEWMODEL_PROVIDERS).concat(BEF_VIEWMODEL_PROVIDERS);