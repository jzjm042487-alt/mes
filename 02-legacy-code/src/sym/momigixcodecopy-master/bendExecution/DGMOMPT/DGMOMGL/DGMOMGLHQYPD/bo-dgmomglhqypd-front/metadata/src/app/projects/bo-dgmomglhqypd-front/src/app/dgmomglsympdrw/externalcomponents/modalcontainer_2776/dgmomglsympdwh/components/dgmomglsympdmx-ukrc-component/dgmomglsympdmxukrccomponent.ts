
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

import { FocusInvalidService } from '@farris/command-services';

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer2776dgmomglsympdwhDgmomglsympdmxUkrcComponentViewmodel } from '../../viewmodels/dgmomglsympdmxukrccomponentviewmodel';
import { Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDRepository } from '../../models/dgmomglsympdrepository';
import { Modalcontainer2776dgmomglsympdwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer2776dgmomglsympdwhDgmomglsympdmxUkrcComponentViewmodelForm } from '../../viewmodels/form/dgmomglsympdmxukrccomponentviewmodelform';
import { Modalcontainer2776dgmomglsympdwhDgmomglsympdmxUkrcComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomglsympdmxukrccomponentviewmodeluistate';
import { Modalcontainer2776dgmomglsympdwhmomInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPickingHandler } from '../../viewmodels/handlers/mominventorydetailsidmominventorydetailsidmommaterialidmommaterialnamelookuppickinghandler';
import { DGMOMGLSYMPDWHFrmControllerService as DGMOMGLSYMPDWHFrmControllerService1 } from '../../services/dgmomglsympdwh_frm_controller';

@Component({
    selector: 'app-dgmomglsympdmxukrccomponent',
    templateUrl: './dgmomglsympdmxukrccomponent.html',
    styleUrls: ['./dgmomglsympdmxukrccomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLSYMPDWH-uzyb-component_dgmomglsympdwh_dgmomglsympdmx-ukrc-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDRepository },
        Modalcontainer2776dgmomglsympdwhLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLSYMPDWH-uzyb-component_dgmomglsympdwh' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer2776dgmomglsympdwhDgmomglsympdmxUkrcComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer2776dgmomglsympdwhDgmomglsympdmxUkrcComponentViewmodelUIState },
        DGMOMGLSYMPDWHFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer2776dgmomglsympdwhDgmomglsympdmxUkrcComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhmomInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPickingHandler, multi: true },
]
})
export class Modalcontainer2776dgmomglsympdwhDgmomglsympdmxUkrcComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6')
    momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer2776dgmomglsympdwhDgmomglsympdmxUkrcComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer2776dgmomglsympdwhLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private componentManagerService: ComponentManagerService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusInvalidInput(verifyInformations, this.rootElement);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        this.componentManagerService.appendControl('momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6', this.momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6);
    }

    ngOnDestroy(): void {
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

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    momInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameF1b85f18Vqh6LookupPicking = (data) => {
        return this.viewModel.momInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPicking.call(this, data);
    }; 
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    SectiondgmomglsympdmxukrcformsectionMainTitle = this.langService.transform("modalcontainer_2776_dgmomglsympdwh_Section/dgmomglsympdmx-ukrc-form-section/mainTitle", this.lang, "");
    SectiondgmomglsympdmxukrcformsectionSubTitle = this.langService.transform("modalcontainer_2776_dgmomglsympdwh_Section/dgmomglsympdmx-ukrc-form-section/subTitle", this.lang, "");
    LookupEditmomInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNamef1b85f18vqh6DialogTitle = this.langService.transform("modalcontainer_2776_dgmomglsympdwh_LookupEdit/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6/dialogTitle", this.lang, "");
    momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6_PlaceHolder = this.langService.transform("modalcontainer_2776_dgmomglsympdwh_LookupEdit/momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6/placeHolder", this.lang, "");
    momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
}