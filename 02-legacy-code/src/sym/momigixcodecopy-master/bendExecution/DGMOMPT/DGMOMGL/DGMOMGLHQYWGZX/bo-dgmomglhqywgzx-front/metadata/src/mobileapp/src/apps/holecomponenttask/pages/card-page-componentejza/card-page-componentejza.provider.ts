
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


import { CardPageComponentejzaForm } from "./card-page-componentejza.form";
import { CardPageComponentejzaUIState } from "./card-page-componentejza.uistate";
import { CardPageComponentejzaStateMachine } from "./card-page-componentejza.statemachine";
import { CardPageComponentejzaViewModel } from "./card-page-componentejza.viewmodel";
import { LoadPageForCardejzaHandler } from "./handlers/loadpageforcardejza.handler";
import { LoadAndAddForCardejzaHandler } from "./handlers/loadandaddforcardejza.handler";
import { LoadAndEditForCardejzaHandler } from "./handlers/loadandeditforcardejza.handler";
import { SaveejzaHandler } from "./handlers/saveejza.handler";
import { CancelejzaHandler } from "./handlers/cancelejza.handler";
import { GoBackAndCheckejzaHandler } from "./handlers/gobackandcheckejza.handler";
import {CardPageComponentejzaBindingData} from "./card-page-componentejza.bindingdata";

export const CardPageComponentejzaProvider: StaticProvider[] = [
    { provide: Repository, useExisting: ModelRepository, deps: []},
    { provide: BindingData, useClass: CardPageComponentejzaBindingData, deps: []},
    { provide: UIState, useClass: CardPageComponentejzaUIState, deps: []},
    { provide: StateMachine, useClass: CardPageComponentejzaStateMachine, deps: []},
    { provide: Form, useClass: CardPageComponentejzaForm, deps: [ViewModelContext ] },
    { provide: ViewModel, useClass: CardPageComponentejzaViewModel, deps: [Injector] },
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadPageForCardejzaHandler, deps: [CommandService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadAndAddForCardejzaHandler, deps: [StateMachineService, CreateDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadAndEditForCardejzaHandler, deps: [StateMachineService, LoadDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: SaveejzaHandler, deps: [ValidatorServices, StateMachineService, SaveDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: CancelejzaHandler, deps: [CancelDataService, StateMachineService, UpdateDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: GoBackAndCheckejzaHandler, deps: [RouterService, CheckDataService], multi: true},
].concat(COMMAND_SERVICES_VIEWMODEL_PROVIDERS).concat(BEF_VIEWMODEL_PROVIDERS);