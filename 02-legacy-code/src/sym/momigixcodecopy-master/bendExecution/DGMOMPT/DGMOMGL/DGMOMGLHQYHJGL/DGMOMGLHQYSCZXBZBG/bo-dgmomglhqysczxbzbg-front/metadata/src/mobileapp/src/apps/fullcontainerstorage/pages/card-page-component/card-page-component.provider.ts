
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
import { FullContainerStorageMfrmControllerService as FullContainerStorageMfrmControllerService1 } from "../../services/fullcontainerstorage_mfrm_controller";

import { CardPageComponentForm } from "./card-page-component.form";
import { CardPageComponentUIState } from "./card-page-component.uistate";
import { CardPageComponentStateMachine } from "./card-page-component.statemachine";
import { CardPageComponentViewModel } from "./card-page-component.viewmodel";
import { LoadPageForCardHandler } from "./handlers/loadpageforcard.handler";
import { LoadAndAddForCardHandler } from "./handlers/loadandaddforcard.handler";
import { LoadAndEditForCardHandler } from "./handlers/loadandeditforcard.handler";
import { SaveHandler } from "./handlers/save.handler";
import { CancelHandler } from "./handlers/cancel.handler";
import { GoBackAndCheckHandler } from "./handlers/gobackandcheck.handler";
import { CardpageviewmodeltakeData1Handler } from "./handlers/cardpageviewmodeltakedata1.handler";
import { CardpageviewmodelNavigate1Handler } from "./handlers/cardpageviewmodelnavigate1.handler";
import { CardpageviewmodelreportFull1Handler } from "./handlers/cardpageviewmodelreportfull1.handler";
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
    { provide: COMMAND_HANDLERS_TOKEN, useClass: CancelHandler, deps: [CancelDataService, StateMachineService, UpdateDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: GoBackAndCheckHandler, deps: [RouterService, CheckDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: CardpageviewmodeltakeData1Handler, deps: [FullContainerStorageMfrmControllerService1, CreateDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: CardpageviewmodelNavigate1Handler, deps: [RouterService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: CardpageviewmodelreportFull1Handler, deps: [FullContainerStorageMfrmControllerService1], multi: true},
    { provide: FullContainerStorageMfrmControllerService1, useClass: FullContainerStorageMfrmControllerService1, deps: [ViewModelContext]},
].concat(COMMAND_SERVICES_VIEWMODEL_PROVIDERS).concat(BEF_VIEWMODEL_PROVIDERS);