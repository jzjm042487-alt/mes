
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
import { PlanToDispatchWorkMfrmControllerService as PlanToDispatchWorkMfrmControllerService1 } from "../../services/plantodispatchwork_mfrm_controller";

import { CardPageComponentForm } from "./card-page-component.form";
import { CardPageComponentUIState } from "./card-page-component.uistate";
import { CardPageComponentStateMachine } from "./card-page-component.statemachine";
import { CardPageComponentViewModel } from "./card-page-component.viewmodel";
import { LoadPageForCardHandler } from "./handlers/loadpageforcard.handler";
import { LoadAndAddForCardHandler } from "./handlers/loadandaddforcard.handler";
import { LoadAndEditForCardHandler } from "./handlers/loadandeditforcard.handler";
import { SaveHandler } from "./handlers/save.handler";
import { GoBackAndCheckHandler } from "./handlers/gobackandcheck.handler";
import { OpenChildCardAndAddFordgmomhqybzbgdmxHandler } from "./handlers/openchildcardandaddfordgmomhqybzbgdmx.handler";
import { CardpageviewmodelapplyDatas1Handler } from "./handlers/cardpageviewmodelapplydatas1.handler";
import { OnUserHelpChangee1baHandler } from "./handlers/onuserhelpchangee1ba.handler";
import { CardpageviewmodelCancel1Handler } from "./handlers/cardpageviewmodelcancel1.handler";
import { CardpageviewmodelmomCompletedQuantNoFieldValueChanged21Handler } from "./handlers/cardpageviewmodelmomcompletedquantnofieldvaluechanged21.handler";
import { CardpageviewmodeltoolBarItemClick21Handler } from "./handlers/cardpageviewmodeltoolbaritemclick21.handler";
import {CardPageComponentBindingData} from "./card-page-component.bindingdata";

export const CardPageComponentProvider: StaticProvider[] = [
    { provide: Repository, useExisting: ModelRepository, deps: []},
    { provide: BindingData, useClass: CardPageComponentBindingData, deps: []},
    { provide: UIState, useClass: CardPageComponentUIState, deps: []},
    { provide: StateMachine, useClass: CardPageComponentStateMachine, deps: []},
    { provide: Form, useClass: CardPageComponentForm, deps: [ViewModelContext ] },
    { provide: ViewModel, useClass: CardPageComponentViewModel, deps: [Injector] },
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadPageForCardHandler, deps: [CommandService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadAndAddForCardHandler, deps: [ValidatorServices, StateMachineService, CreateDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadAndEditForCardHandler, deps: [ValidatorServices, StateMachineService, LoadDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: SaveHandler, deps: [ValidatorServices, StateMachineService, SaveDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: GoBackAndCheckHandler, deps: [RouterService, CheckDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: OpenChildCardAndAddFordgmomhqybzbgdmxHandler, deps: [RouterService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: CardpageviewmodelapplyDatas1Handler, deps: [PlanToDispatchWorkMfrmControllerService1, CreateDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: OnUserHelpChangee1baHandler, deps: [PlanToDispatchWorkMfrmControllerService1], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: CardpageviewmodelCancel1Handler, deps: [CancelDataService, StateMachineService, UpdateDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: CardpageviewmodelmomCompletedQuantNoFieldValueChanged21Handler, deps: [PlanToDispatchWorkMfrmControllerService1], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: CardpageviewmodeltoolBarItemClick21Handler, deps: [PlanToDispatchWorkMfrmControllerService1], multi: true},
    { provide: PlanToDispatchWorkMfrmControllerService1, useClass: PlanToDispatchWorkMfrmControllerService1, deps: [ViewModelContext]},
].concat(COMMAND_SERVICES_VIEWMODEL_PROVIDERS).concat(BEF_VIEWMODEL_PROVIDERS);