
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { BasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { DGMOMGLSYMXTSJSBTZRepository } from '../../models/dgmomglsymxtsjsbtzrepository';
import { LangService } from '../../lang/lang-pipe';

import { BasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { BasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChangedHandler } from '../../viewmodels/handlers/momlationsitejobmomlationsitejobmomworkcenternamefieldvaluechangedhandler';
import { basicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1Handler } from '../../viewmodels/handlers/basicformviewmodelmomlationsitejobmomlationsitejobmomworkcenternamefieldvaluechanged1handler';
import { DgYjyheatDeviceFromTFrmControllerService as DgYjyheatDeviceFromTFrmControllerService1 } from '../../services/dgyjyheatdevicefromt_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLSYMXTSJSBTZRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: BasicFormViewmodelForm },
        { provide: UIState, useClass: BasicFormViewmodelUIState },
        DgYjyheatDeviceFromTFrmControllerService1,
        { provide: ViewModel, useClass: BasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: basicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1Handler, multi: true },
        ]
})
export class BasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momBy10_654e9973_fylp')
    momBy10_654e9973_fylp: LookupGridComponent;
            
    @ViewChild('momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4')
    momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4: LookupGridComponent;
            
    @ViewChild('momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla')
    momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: BasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: LangService,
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
        super.ngAfterViewInit();
        this.componentManagerService.appendControl('momBy10_654e9973_fylp', this.momBy10_654e9973_fylp);
        this.componentManagerService.appendControl('momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4', this.momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4);
        this.componentManagerService.appendControl('momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla', this.momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla);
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
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomBy10654e9973fylpDialogTitle = this.langService.transform("LookupEdit/momBy10_654e9973_fylp/dialogTitle", this.lang, "");
    momBy10_654e9973_fylp_PlaceHolder = this.langService.transform("LookupEdit/momBy10_654e9973_fylp/placeHolder", this.lang, "");
    momBy10_654e9973_fylpQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomLationSiteJobMomLationSiteJobMomWorkCenterName535c139c1th4DialogTitle = this.langService.transform("LookupEdit/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/dialogTitle", this.lang, "");
    momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4_PlaceHolder = this.langService.transform("LookupEdit/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/placeHolder", this.lang, "");
    momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomInstallationSitePlaceMomInstallationSitePlaceMomTeamNamedea567719slaDialogTitle = this.langService.transform("LookupEdit/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/dialogTitle", this.lang, "");
    momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla_PlaceHolder = this.langService.transform("LookupEdit/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/placeHolder", this.lang, "");
    momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9slaQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }

    momHeatLength_03b6c777_o2ru_PlaceHolder = this.langService.transform("NumericBox/momHeatLength_03b6c777_o2ru/placeHolder", this.lang, "");
    momHeatLength03b6c777O2ruTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momHeatHeight_5e30170b_jn5f_PlaceHolder = this.langService.transform("NumericBox/momHeatHeight_5e30170b_jn5f/placeHolder", this.lang, "");
    momHeatHeight5e30170bJn5fTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momHeatWidth_4b0c944d_pcl3_PlaceHolder = this.langService.transform("NumericBox/momHeatWidth_4b0c944d_pcl3/placeHolder", this.lang, "");
    momHeatWidth4b0c944dPcl3TextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momMaxiWeighing_8ceb0ab2_xfas_PlaceHolder = this.langService.transform("NumericBox/momMaxiWeighing_8ceb0ab2_xfas/placeHolder", this.lang, "");
    momMaxiWeighing8ceb0ab2XfasTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momEquipmentNumber_b5dcc878_ajv3_PlaceHolder = this.langService.transform("TextBox/momEquipmentNumber_b5dcc878_ajv3/placeHolder", this.lang, "");
    momEquipmentName_92359b1f_hqez_PlaceHolder = this.langService.transform("TextBox/momEquipmentName_92359b1f_hqez/placeHolder", this.lang, "");
    momEquipmentSize_a3453a22_5vln_PlaceHolder = this.langService.transform("TextBox/momEquipmentSize_a3453a22_5vln/placeHolder", this.lang, "");
}