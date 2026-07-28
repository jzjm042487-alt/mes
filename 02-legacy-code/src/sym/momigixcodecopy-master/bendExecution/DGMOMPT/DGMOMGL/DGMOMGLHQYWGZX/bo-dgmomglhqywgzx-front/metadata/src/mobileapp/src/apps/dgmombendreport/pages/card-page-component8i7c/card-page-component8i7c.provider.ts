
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

import { CardPageComponent8i7cForm } from "./card-page-component8i7c.form";
import { CardPageComponent8i7cUIState } from "./card-page-component8i7c.uistate";
import { CardPageComponent8i7cStateMachine } from "./card-page-component8i7c.statemachine";
import { CardPageComponent8i7cViewModel } from "./card-page-component8i7c.viewmodel";
import { LoadPageForCard8i7cHandler } from "./handlers/loadpageforcard8i7c.handler";
import { LoadAndAddForCard8i7cHandler } from "./handlers/loadandaddforcard8i7c.handler";
import { LoadAndEditForCard8i7cHandler } from "./handlers/loadandeditforcard8i7c.handler";
import { Save8i7cHandler } from "./handlers/save8i7c.handler";
import { Cancel8i7cHandler } from "./handlers/cancel8i7c.handler";
import { GoBackAndCheck8i7cHandler } from "./handlers/gobackandcheck8i7c.handler";
import { NumericBoxFieldValueChanged2Handler } from "./handlers/numericboxfieldvaluechanged2.handler";
import { Cardpageviewmodel8i7cbendreport1Handler } from "./handlers/cardpageviewmodel8i7cbendreport1.handler";
import {CardPageComponent8i7cBindingData} from "./card-page-component8i7c.bindingdata";

export const CardPageComponent8i7cProvider: StaticProvider[] = [
    { provide: Repository, useExisting: ModelRepository, deps: []},
    { provide: BindingData, useClass: CardPageComponent8i7cBindingData, deps: []},
    { provide: UIState, useClass: CardPageComponent8i7cUIState, deps: []},
    { provide: StateMachine, useClass: CardPageComponent8i7cStateMachine, deps: []},
    { provide: Form, useClass: CardPageComponent8i7cForm, deps: [ViewModelContext ] },
    { provide: ViewModel, useClass: CardPageComponent8i7cViewModel, deps: [Injector] },
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadPageForCard8i7cHandler, deps: [CommandService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadAndAddForCard8i7cHandler, deps: [ValidatorServices, StateMachineService, CreateDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadAndEditForCard8i7cHandler, deps: [ValidatorServices, StateMachineService, LoadDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: Save8i7cHandler, deps: [ValidatorServices, StateMachineService, SaveDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: Cancel8i7cHandler, deps: [CancelDataService, StateMachineService, UpdateDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: GoBackAndCheck8i7cHandler, deps: [RouterService, CheckDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: NumericBoxFieldValueChanged2Handler, deps: [DGMOMBendReportMfrmControllerService1], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: Cardpageviewmodel8i7cbendreport1Handler, deps: [DGMOMBendReportMfrmControllerService1], multi: true},
    { provide: DGMOMBendReportMfrmControllerService1, useClass: DGMOMBendReportMfrmControllerService1, deps: [ViewModelContext]},
].concat(COMMAND_SERVICES_VIEWMODEL_PROVIDERS).concat(BEF_VIEWMODEL_PROVIDERS);