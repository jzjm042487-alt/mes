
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

import { BlankPageComponento2uwForm } from "./blank-page-componento2uw.form";
import { BlankPageComponento2uwUIState } from "./blank-page-componento2uw.uistate";
import { BlankPageComponento2uwStateMachine } from "./blank-page-componento2uw.statemachine";
import { BlankPageComponento2uwViewModel } from "./blank-page-componento2uw.viewmodel";
import { LoadPageo2uwHandler } from "./handlers/loadpageo2uw.handler";
import { GoBacko2uwHandler } from "./handlers/gobacko2uw.handler";
import {BlankPageComponento2uwBindingData} from "./blank-page-componento2uw.bindingdata";

export const BlankPageComponento2uwProvider: StaticProvider[] = [
    { provide: Repository, useExisting: ModelRepository, deps: []},
    { provide: BindingData, useClass: BlankPageComponento2uwBindingData, deps: []},
    { provide: UIState, useClass: BlankPageComponento2uwUIState, deps: []},
    { provide: StateMachine, useClass: BlankPageComponento2uwStateMachine, deps: []},
    { provide: Form, useClass: BlankPageComponento2uwForm, deps: [ViewModelContext ] },
    { provide: ViewModel, useClass: BlankPageComponento2uwViewModel, deps: [Injector] },
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadPageo2uwHandler, deps: [CommandService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: GoBacko2uwHandler, deps: [RouterService], multi: true},
    { provide: DGMOMBendReportMfrmControllerService1, useClass: DGMOMBendReportMfrmControllerService1, deps: [ViewModelContext]},
].concat(COMMAND_SERVICES_VIEWMODEL_PROVIDERS).concat(BEF_VIEWMODEL_PROVIDERS);